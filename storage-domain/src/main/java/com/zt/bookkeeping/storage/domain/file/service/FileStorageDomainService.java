package com.zt.bookkeeping.storage.domain.file.service;

import com.zt.bookkeeping.storage.domain.file.entity.FileObject;
import com.zt.bookkeeping.storage.domain.file.entity.FileStorageAgg;

import java.io.InputStream;
import java.util.List;
import java.util.Optional;

/**
 * 文件存储领域服务接口
 */
public interface FileStorageDomainService {

    /**
     * 上传文件
     *
     * @param inputStream 文件输入流
     * @param originalFileName 原始文件名
     * @param fileType 文件类型
     * @param fileSize 文件大小
     * @param uploaderId 上传者ID
     * @return 上传后的文件对象
     */
    FileStorageAgg uploadFile(InputStream inputStream, String originalFileName, String fileType, Long fileSize, String uploaderId);


}

