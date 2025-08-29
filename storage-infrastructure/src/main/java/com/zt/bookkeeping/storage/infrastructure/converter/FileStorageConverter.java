package com.zt.bookkeeping.storage.infrastructure.converter;

import com.zt.bookkeeping.storage.domain.file.entity.FileStorageAgg;
import com.zt.bookkeeping.storage.infrastructure.db.entity.FileStoragePO;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 文件存储对象转换器
 * 负责PO与领域模型之间的转换
 */
public class FileStorageConverter {

    /**
     * 将PO转换为领域模型
     *
     * @param po 持久化对象
     * @return 领域模型
     */
    public FileStorageAgg toDomain(FileStoragePO po) {
        if (po == null) {
            return null;
        }

        return new FileStorageAgg()
                .setId(po.getId())
                .setUserNo(po.getUserNo())
                .setFileHash(po.getFileHash())
                .setFileName(po.getFileName())
                .setOriginalFileName(po.getOriginalFileName())
                .setFileUrl(po.getFileUrl())
                .setFileType(po.getFileType())
                .setFileSize(po.getFileSize())
                .setBucketName(po.getBucketName())
                .setStorageType(po.getStorageType())
                .setCreateUser(po.getCreateUser())
                .setUpdateUser(po.getUpdateUser())
                .setIsDeleted(po.getIsDeleted())
                .setCreateTime(po.getCreateTime())
                .setUpdateTime(po.getUpdateTime());
    }

    /**
     * 将领域模型转换为PO
     *
     * @param domain 领域模型
     * @return 持久化对象
     */
    public static FileStoragePO toPO(FileStorageAgg domain) {
        if (domain == null) {
            return null;
        }

        return FileStoragePO.builder()
                .userNo(domain.getUserNo())
                .fileHash(domain.getFileHash())
                .fileName(domain.getFileName())
                .originalFileName(domain.getOriginalFileName())
                .fileUrl(domain.getFileUrl())
                .fileType(domain.getFileType())
                .fileSize(domain.getFileSize())
                .bucketName(domain.getBucketName())
                .storageType(domain.getStorageType())
                .createUser(domain.getCreateUser())
                .updateUser(domain.getUpdateUser())
                .isDeleted(domain.getIsDeleted())
                .createTime(domain.getCreateTime())
                .updateTime(domain.getUpdateTime())
                .build();
    }


}
