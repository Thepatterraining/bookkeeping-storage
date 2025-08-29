package com.zt.bookkeeping.storage.domain.file.gateway;

import com.zt.bookkeeping.storage.domain.file.entity.FileObject;
import com.zt.bookkeeping.storage.domain.file.gateway.model.UploadFileBO;

import java.io.InputStream;

/**
 * Desc:
 * ------------------------------------
 * Author:zt@meituan.com
 * Date:2025/8/29
 * Time:15:49
 */
public interface QiniuManager {

    UploadFileBO upload(InputStream inputStream, FileObject fileObject);
}
