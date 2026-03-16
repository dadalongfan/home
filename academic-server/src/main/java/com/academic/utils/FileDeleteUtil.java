package com.academic.utils;

import com.academic.utils.MinioUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * 文件删除工具类
 * 用于删除本地文件系统中的文件
 *
 * @author Academic Team
 */
@Slf4j
@Component
public class FileDeleteUtil {

    private final MinioUtil minioUtil;
    
    public FileDeleteUtil(MinioUtil minioUtil) {
        this.minioUtil = minioUtil;
    }

    /**
     * 根据文件URL删除本地文件
     *
     * @param url 文件URL（格式：/uploads/images/2026-01-26/xxx.jpg）
     * @return 是否成功删除
     */
    public boolean deleteFileByUrl(String url) {
        if (url == null || url.isEmpty()) {
            log.warn("文件URL为空，无法删除");
            return false;
        }

        try {
            // 从URL中提取文件路径
            String filePath = url.replace("/uploads/", "");

            // 删除文件
            minioUtil.deleteFile(filePath);
            
            log.info("文件删除成功: {}", url);
            return true;
        } catch (Exception e) {
            log.error("文件删除失败: {}", e.getMessage());
            return false;
        }
    }
}