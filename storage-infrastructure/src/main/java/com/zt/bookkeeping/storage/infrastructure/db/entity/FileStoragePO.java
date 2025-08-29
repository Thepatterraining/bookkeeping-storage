package com.zt.bookkeeping.storage.infrastructure.db.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.zt.bookkeeping.storage.common.base.AbstractPO;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.Where;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * 文件存储实体类
 * 对应数据库表file_storage
 */
@TableName(value = "file_storage")
@Where(clause = "is_deleted = 0")
@NoArgsConstructor
@SuperBuilder
@Getter
@Setter
@Accessors(chain = true)
public class FileStoragePO extends AbstractPO {

    /**
     * 关联的系统用户ID
     */
    @Column(name = "user_no", length = 20)
    private String userNo;

    /**
     * 文件hash
     */
    @Column(name = "file_hash", nullable = false, length = 100)
    private String fileHash;

    /**
     * 上传后的文件名称
     */
    @Column(name = "file_name", length = 255)
    private String fileName;

    /**
     * 文件原名称
     */
    @Column(name = "original_file_name", length = 255)
    private String originalFileName;

    /**
     * 文件URL
     */
    @Column(name = "file_url", length = 500)
    private String fileUrl;

    /**
     * 文件类型
     */
    @Column(name = "file_type", length = 30)
    private String fileType;

    /**
     * 文件大小
     */
    @Column(name = "file_size")
    private Long fileSize;

    /**
     * 存储桶名称
     */
    @Column(name = "bucket_name", length = 64)
    private String bucketName;

    /**
     * 存储类型
     */
    @Column(name = "storage_type")
    private Integer storageType;

}
