package com.zt.bookkeeping.storage.infrastructure.gateway;

import com.alibaba.fastjson.JSONObject;
import com.qiniu.common.QiniuException;
import com.qiniu.http.Response;
import com.qiniu.storage.BucketManager;
import com.qiniu.storage.Configuration;
import com.qiniu.storage.Region;
import com.qiniu.storage.UploadManager;
import com.qiniu.storage.model.DefaultPutRet;
import com.qiniu.util.Auth;
import com.zt.bookkeeping.storage.domain.file.entity.FileObject;
import com.zt.bookkeeping.storage.domain.file.gateway.QiniuManager;
import com.zt.bookkeeping.storage.domain.file.gateway.model.UploadFileBO;
import com.zt.bookkeeping.storage.infrastructure.config.QiniuConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.time.LocalDateTime;

/**
 * Desc:
 * ------------------------------------
 * Author:zt@meituan.com
 * Date:2025/8/29
 * Time:15:49
 */
@Component
@Slf4j
public class QiniuManagerImpl implements QiniuManager {

    private final QiniuConfig qiniuConfig;
    private final UploadManager uploadManager;
    private final BucketManager bucketManager;
    private final String token;

    public QiniuManagerImpl(QiniuConfig qiniuConfig) {
        this.qiniuConfig = qiniuConfig;

        // 构建七牛云配置
        Configuration cfg = new Configuration(Region.autoRegion());
        Auth auth = Auth.create(qiniuConfig.getAccessKey(), qiniuConfig.getSecretKey());
        this.token = auth.uploadToken(qiniuConfig.getBucket());
        this.uploadManager = new UploadManager(cfg);
        this.bucketManager = new BucketManager(auth, cfg);
    }

    public UploadFileBO upload(InputStream inputStream, FileObject fileObject) {
        try {
            log.info("开始上传文件到七牛云");
            //            String[] bs = bucketManager.buckets();
            // 上传文件到七牛云
            Response response = uploadManager.put(inputStream, fileObject.getFileName(), token, null, null);
            if (response.isOK()) {
                log.info("文件上传到七牛云成功:{}", response.bodyString());
                //解析上传成功的结果
                DefaultPutRet putRet = JSONObject.parseObject(response.bodyString(), DefaultPutRet.class);
                // 设置文件URL
                String fileUrl = qiniuConfig.getDomain() + fileObject.getFileName();
                UploadFileBO uploadFileBO = new UploadFileBO();
                uploadFileBO.setFileHash(putRet.hash);
                uploadFileBO.setFileUrl(fileUrl);
                uploadFileBO.setBucketName(qiniuConfig.getBucket());
                uploadFileBO.setStorageType("QINIU");
                uploadFileBO.setUploaderId(fileObject.getUploaderId());
                uploadFileBO.setUploadTime(LocalDateTime.now());
                uploadFileBO.setOriginalFileName(fileObject.getOriginalFileName());
                uploadFileBO.setFileName(fileObject.getFileName());
                uploadFileBO.setFileType(fileObject.getFileType());
                uploadFileBO.setFileSize(fileObject.getFileSize());
                uploadFileBO.setToken(token);
                return uploadFileBO;
            } else {
                throw new RuntimeException("文件上传到七牛云失败: " + response.error);
            }
        } catch (QiniuException e) {
            log.error("文件上传到七牛云异常", e);
            throw new RuntimeException("文件上传到七牛云异常", e);
        }
    }
}
