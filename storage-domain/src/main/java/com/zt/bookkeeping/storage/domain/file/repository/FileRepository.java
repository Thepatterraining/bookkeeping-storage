package com.zt.bookkeeping.storage.domain.file.repository;

import com.zt.bookkeeping.storage.domain.file.entity.FileObject;

import java.io.InputStream;
import java.util.List;
import java.util.Optional;

/**
 * 文件存储仓库接口
 */
public interface FileRepository {

    /**
     * 上传文件
     *
     * @param inputStream 文件输入流
     * @param fileObject 文件对象
     * @return 上传后的文件对象
     */
    FileObject upload(InputStream inputStream, FileObject fileObject);

    /**
     * 根据ID获取文件
     *
     * @param id 文件ID
     * @return 文件对象
     */
    Optional<FileObject> findById(String id);

    /**
     * 根据上传者ID获取文件列表
     *
     * @param uploaderId 上传者ID
     * @return 文件对象列表
     */
    List<FileObject> findByUploaderId(String uploaderId);

    /**
     * 删除文件
     *
     * @param id 文件ID
     * @return 是否删除成功
     */
    boolean delete(String id);
}

