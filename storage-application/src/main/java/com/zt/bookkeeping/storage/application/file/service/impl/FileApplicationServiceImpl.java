package com.zt.bookkeeping.storage.application.file.service.impl;

import com.zt.bookkeeping.storage.application.file.dto.FileDTO;
import com.zt.bookkeeping.storage.domain.file.entity.FileObject;
import com.zt.bookkeeping.storage.application.file.service.FileApplicationService;
import com.zt.bookkeeping.storage.domain.file.entity.FileStorageAgg;
import com.zt.bookkeeping.storage.domain.file.service.FileStorageDomainService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * 文件应用服务实现
 */
@Service
public class FileApplicationServiceImpl implements FileApplicationService {

    @Resource
    private FileStorageDomainService fileStorageDomainService;

    @Override
    public FileDTO uploadFile(MultipartFile file, String uploaderId) {
        try {
            String originalFilename = file.getOriginalFilename();
            String contentType = file.getContentType();
            long fileSize = file.getSize();

            FileStorageAgg fileStorageAgg = fileStorageDomainService.uploadFile(
                    file.getInputStream(),
                    originalFilename,
                    contentType,
                    fileSize,
                    uploaderId
            );

            return convertToDTO(fileStorageAgg);
        } catch (IOException e) {
            throw new RuntimeException("文件上传失败", e);
        }
    }

    /**
     * 将领域对象转换为DTO
     *
     * @param fileStorageAgg 文件领域对象
     * @return 文件DTO
     */
    private FileDTO convertToDTO(FileStorageAgg fileStorageAgg) {
        FileDTO fileDTO = new FileDTO();
        fileDTO.setId(fileStorageAgg.getFileHash());
        fileDTO.setFileName(fileStorageAgg.getFileName());
        fileDTO.setOriginalFileName(fileStorageAgg.getOriginalFileName());
        fileDTO.setFileUrl(fileStorageAgg.getFileUrl() + "?token=" + fileStorageAgg.getToken());
        fileDTO.setFileType(fileStorageAgg.getFileType());
        fileDTO.setFileSize(fileStorageAgg.getFileSize());
        fileDTO.setUploadTime(fileStorageAgg.getCreateTime());
        fileDTO.setUploaderId(fileStorageAgg.getCreateUser());
        return fileDTO;
    }
}

