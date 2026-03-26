package com.academic.utils;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.net.URL;

/**
 * 文件删除工具类
 * 支持删除MinIO中的文件
 *
 * @author ZhaoFeifan
 * @Date 2026/03/25
 */
@Slf4j
@Component
public class FileDeleteUtil {

    private final MinioUtil minioUtil;

    public FileDeleteUtil(MinioUtil minioUtil) {
        this.minioUtil = minioUtil;
    }

    /**
     * 根据文件URL删除MinIO文件
     * 支持完整URL (http://...) 和相对路径 (/uploads/...)
     *
     * @param url 文件URL
     * @return 是否成功删除
     */
    public boolean deleteFileByUrl(String url) {
        if (url == null || url.isEmpty()) {
            log.warn("文件URL为空，无法删除");
            return false;
        }

        try {
            String filePath = url;

            // 处理完整URL：http://endpoint/bucket/path
            if (url.startsWith("http://") || url.startsWith("https://")) {
                try {
                    // 提取路径部分：/bucket/path
                    String path = new URL(url).getPath();
                    // 去掉 /bucketName/ 前缀，例如 /academic/ -> 空字符串
                    String bucketName = minioUtil.getBucketName();
                    if (path.startsWith("/" + bucketName + "/")) {
                        filePath = path.substring(("/" + bucketName + "/").length());
                    } else if (path.startsWith("/" + bucketName)) {
                        filePath = path.substring(("/" + bucketName).length());
                    } else {
                        filePath = path.substring(1); // 去掉开头的 /
                    }
                    log.info("从完整URL提取文件路径: {} -> {}", url, filePath);
                } catch (Exception e) {
                    log.error("解析完整URL失败: {}, 错误: {}", url, e.getMessage());
                    return false;
                }
            }
            // 处理相对路径：/uploads/path
            else if (url.startsWith("/uploads/")) {
                filePath = url.replace("/uploads/", "");
            }
            // 处理其他相对路径（去掉开头的 /）
            else if (url.startsWith("/")) {
                filePath = url.substring(1);
            }

            // 删除MinIO中的文件
            minioUtil.deleteFile(filePath);

            log.info("文件删除成功: {}", url);
            return true;

        } catch (Exception e) {
            log.error("文件删除失败: {}, 错误: {}", url, e.getMessage());
            return false;
        }
    }
}