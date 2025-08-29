package com.zt.bookkeeping.storage.starter.controller;

import com.zt.bookkeeping.storage.application.file.dto.FileDTO;
import com.zt.bookkeeping.storage.application.file.service.FileApplicationService;
import com.zt.bookkeeping.storage.common.enums.ResultCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import com.zt.bookkeeping.storage.common.res.Result;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 文件上传控制器
 */
@RestController
@RequestMapping("/api/files")
public class FileController {

    private final FileApplicationService fileApplicationService;

    public FileController(FileApplicationService fileApplicationService) {
        this.fileApplicationService = fileApplicationService;
    }

    /**
     * 上传文件
     *
     * @param file 文件
     * @param uploaderId 上传者ID
     * @return 上传结果
     */
    @PostMapping("/upload")
    public Result<FileDTO> uploadFile(
            @RequestParam("file") MultipartFile file,
            @RequestParam(value = "uploaderId", required = false, defaultValue = "anonymous") String uploaderId) {

        if (file.isEmpty()) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", "请选择要上传的文件");
            return Result.result(ResultCode.BAD_REQUEST);
        }

        try {
            FileDTO fileDTO = fileApplicationService.uploadFile(file, uploaderId);
            return Result.success(fileDTO);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("success", false);
            response.put("message", "文件上传失败: " + e.getMessage());
            return Result.error();
        }
    }


}

