package com.zt.bookkeeping.storage.infrastructure.repository.impl;

import com.zt.bookkeeping.storage.domain.file.entity.FileStorageAgg;
import com.zt.bookkeeping.storage.domain.file.repository.FileStorageRepository;
import com.zt.bookkeeping.storage.infrastructure.converter.FileStorageConverter;
import com.zt.bookkeeping.storage.infrastructure.db.FileMapper;
import com.zt.bookkeeping.storage.infrastructure.db.entity.FileStoragePO;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Repository;

/**
 * 文件存储仓储实现类
 */
@Repository
public class FileStorageRepositoryImpl implements FileStorageRepository {

    /**
     * JPA文件存储仓储
     */
    @Resource
    private FileMapper fileMapper;

    /**
     * 保存文件存储信息
     *
     * @param fileStorageAgg 文件存储对象
     * @return 保存后的文件存储对象
     */
    @Override
    public FileStorageAgg save(FileStorageAgg fileStorageAgg) {
        FileStoragePO po = FileStorageConverter.toPO(fileStorageAgg);
        fileMapper.insert(po);
        fileStorageAgg.setId(po.getId());
        return fileStorageAgg;
    }

}
