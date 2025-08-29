package com.zt.bookkeeping.storage.domain.file.gateway.model;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * Desc:
 * ------------------------------------
 * Author:zt@meituan.com
 * Date:2025/8/29
 * Time:15:51
 */
@Data
public class UploadFileBO {
    private String token;
    private String fileHash;
    private String fileName;
    private String originalFileName;
    private String fileUrl;
    private String fileType;
    private Long fileSize;
    private LocalDateTime uploadTime;
    private String uploaderId;
    private String bucketName;
    private String storageType;
}
