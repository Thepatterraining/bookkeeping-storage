package com.zt.bookkeeping.storage.domain.file.entity;

import lombok.Data;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

/**
 * 文件存储领域模型
 */
@Data
@Accessors(chain = true)
public class FileStorageAgg {

    /**
     * 主键ID
     */
    private Long id;

    /**
     * 关联的系统用户ID
     */
    private String userNo;

    /**
     * 文件hash
     */
    private String fileHash;

    /**
     * 上传后的文件名称
     */
    private String fileName;

    /**
     * 文件原名称
     */
    private String originalFileName;

    /**
     * 文件URL
     */
    private String fileUrl;

    /**
     * 文件类型
     */
    private String fileType;

    /**
     * 文件大小
     */
    private Long fileSize;

    /**
     * 存储桶名称
     */
    private String bucketName;

    /**
     * 存储类型
     */
    private Integer storageType;

    /**
     * 创建人
     */
    private String createUser;

    /**
     * 更新人
     */
    private String updateUser;

    /**
     * 是否删除
     */
    private Boolean isDeleted;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

    private String token;

    public void create() {

    }
}
