package com.zt.bookkeeping.storage.domain.file.service.impl;

import com.zt.bookkeeping.storage.domain.file.entity.FileObject;
import com.zt.bookkeeping.storage.domain.file.entity.FileStorageAgg;
import com.zt.bookkeeping.storage.domain.file.gateway.QiniuManager;
import com.zt.bookkeeping.storage.domain.file.gateway.model.UploadFileBO;
import com.zt.bookkeeping.storage.domain.file.repository.FileRepository;
import com.zt.bookkeeping.storage.domain.file.repository.FileStorageRepository;
import com.zt.bookkeeping.storage.domain.file.service.FileStorageDomainService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * 文件存储领域服务实现
 */
@Service
public class FileStorageDomainServiceImpl implements FileStorageDomainService {

    @Resource
    private QiniuManager qiniuManager;

    @Resource
    private FileStorageRepository fileStorageRepository;

    @Override
    public FileStorageAgg uploadFile(InputStream inputStream, String originalFileName, String fileType, Long fileSize, String uploaderId) {
        // 生成唯一文件名
        String fileName = generateUniqueFileName(originalFileName);

        // 创建文件对象
        FileObject fileObject = new FileObject(fileName, originalFileName, fileType, fileSize, uploaderId);

        // 调用仓库上传文件
        UploadFileBO uploadBO = qiniuManager.upload(inputStream, fileObject);

        // 填充文件对象信息
        FileStorageAgg fileStorageAgg = new FileStorageAgg();
        fileStorageAgg.setFileHash(uploadBO.getFileHash());
        fileStorageAgg.setUserNo(uploadBO.getUploaderId());
        fileStorageAgg.setBucketName(uploadBO.getBucketName());
        fileStorageAgg.setStorageType(1);
        fileStorageAgg.setCreateTime(uploadBO.getUploadTime());
        fileStorageAgg.setUpdateTime(uploadBO.getUploadTime());
        fileStorageAgg.setCreateUser(uploadBO.getUploaderId());
        fileStorageAgg.setFileUrl(uploadBO.getFileUrl());
        fileStorageAgg.setFileSize(uploadBO.getFileSize());
        fileStorageAgg.setFileType(uploadBO.getFileType());
        fileStorageAgg.setOriginalFileName(uploadBO.getOriginalFileName());
        fileStorageAgg.setFileName(uploadBO.getFileName());
        fileStorageAgg.setToken(uploadBO.getToken());
        fileStorageAgg.create();
        //  保存文件对象到数据库中
        fileStorageRepository.save(fileStorageAgg);

        return fileStorageAgg;
    }

    /**
     * 生成唯一文件名
     *
     * @param originalFileName 原始文件名
     * @return 唯一文件名
     */
    private String generateUniqueFileName(String originalFileName) {
        String extension = "";
        if (originalFileName.contains(".")) {
            extension = originalFileName.substring(originalFileName.lastIndexOf("."));
        }
        return UUID.randomUUID().toString().replace("-", "") + extension;
    }
}

