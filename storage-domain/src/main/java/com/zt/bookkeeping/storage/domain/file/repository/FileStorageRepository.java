package com.zt.bookkeeping.storage.domain.file.repository;

import com.zt.bookkeeping.storage.domain.file.entity.FileStorageAgg;

/**
 * 文件存储仓储接口
 * 定义领域层所需的仓储操作
 */
public interface FileStorageRepository {

    /**
     * 保存文件存储信息
     *
     * @param fileStorageAgg 文件存储对象
     * @return 保存后的文件存储对象
     */
    FileStorageAgg save(FileStorageAgg fileStorageAgg);


}
