package com.zt.bookkeeping.storage.application.file.service;

import com.zt.bookkeeping.storage.application.file.dto.FileDTO;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * 文件应用服务接口
 */
public interface FileApplicationService {

    /**
     * 上传文件
     *
     * @param file 上传的文件
     * @param uploaderId 上传者ID
     * @return 文件DTO
     */
    FileDTO uploadFile(MultipartFile file, String uploaderId);

}

