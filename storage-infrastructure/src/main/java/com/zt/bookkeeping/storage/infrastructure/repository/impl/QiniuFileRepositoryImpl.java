package com.zt.bookkeeping.storage.infrastructure.repository.impl;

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
import com.zt.bookkeeping.storage.domain.file.repository.FileRepository;
import com.zt.bookkeeping.storage.infrastructure.config.QiniuConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * 七牛云文件存储仓库实现
 */
@Repository
@Slf4j
public class QiniuFileRepositoryImpl implements FileRepository {

    private final QiniuConfig qiniuConfig;
    private final UploadManager uploadManager;
    private final BucketManager bucketManager;
    private final String token;

    public QiniuFileRepositoryImpl(QiniuConfig qiniuConfig) {
        this.qiniuConfig = qiniuConfig;

        // 构建七牛云配置
        Configuration cfg = new Configuration(Region.autoRegion());
        Auth auth = Auth.create(qiniuConfig.getAccessKey(), qiniuConfig.getSecretKey());
        this.token = auth.uploadToken(qiniuConfig.getBucket());
        this.uploadManager = new UploadManager(cfg);
        this.bucketManager = new BucketManager(auth, cfg);
    }

    @Override
    public FileObject upload(InputStream inputStream, FileObject fileObject) {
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
                String fileUrl = qiniuConfig.getDomain() + "/" + fileObject.getFileName();
                fileObject.setFileUrl(fileUrl);
                fileObject.setId(UUID.randomUUID().toString());
                fileObject.setBucketName(qiniuConfig.getBucket());
                fileObject.setStorageType("QINIU");
                return fileObject;
            } else {
                throw new RuntimeException("文件上传到七牛云失败: " + response.error);
            }
        } catch (QiniuException e) {
            log.error("文件上传到七牛云异常", e);
            throw new RuntimeException("文件上传到七牛云异常", e);
        }
    }

    @Override
    public Optional<FileObject> findById(String id) {
        // 实际项目中应该从数据库中查询文件信息
        // 这里简化处理，返回空
        return Optional.empty();
    }

    @Override
    public List<FileObject> findByUploaderId(String uploaderId) {
        // 实际项目中应该从数据库中查询文件信息
        // 这里简化处理，返回空列表
        return new ArrayList<>();
    }

    @Override
    public boolean delete(String id) {
        // 实际项目中应该先从数据库中查询文件信息，然后删除七牛云上的文件
        // 这里简化处理，返回false
        return false;
    }
}

