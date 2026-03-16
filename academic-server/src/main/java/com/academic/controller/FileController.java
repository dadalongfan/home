package com.academic.controller;

import com.academic.common.Result;
import com.academic.utils.MinioUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ResourceLoader;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * 文件上传控制器
 *
 * @author Academic Team
 */
@Slf4j
@RestController
@RequestMapping("/upload")
public class FileController {

    private final MinioUtil minioUtil;
    
    public FileController(ResourceLoader resourceLoader, MinioUtil minioUtil) {
        this.minioUtil = minioUtil;
    }

    /**
     * 上传图片
     *
     * @param file 图片文件
     * @return 文件访问路径
     */
    @PostMapping("/image")
    public Result<Map<String, String>> uploadImage(@RequestParam("file") MultipartFile file) {
        try {
            // 验证文件
            if (file.isEmpty()) {
                return Result.error("文件不能为空");
            }

            // 验证文件类型
            String contentType = file.getContentType();
            if (contentType == null || !contentType.startsWith("image/")) {
                return Result.error("只支持图片文件");
            }

            // 上传文件到MinIO
            String filePath = minioUtil.uploadImage(file);

            // 返回访问路径
            Map<String, String> data = new HashMap<>();
            data.put("url", "/uploads/images/" + filePath.replace("images/", ""));
            data.put("filename", filePath.substring(filePath.lastIndexOf("/") + 1));
            data.put("originalFilename", file.getOriginalFilename());
            data.put("size", String.valueOf(file.getSize()));

            log.info("图片上传成功: {}", filePath);
            return Result.success("上传成功", data);

        } catch (Exception e) {
            log.error("图片上传失败: {}", e.getMessage());
            return Result.error("图片上传失败: " + e.getMessage());
        }
    }

    /**
     * 上传头像
     *
     * @param file 头像文件
     * @return 文件访问路径
     */
    @PostMapping("/avatar")
    public Result<Map<String, String>> uploadAvatar(@RequestParam("file") MultipartFile file) {
        try {
            // 验证文件
            if (file.isEmpty()) {
                return Result.error("文件不能为空");
            }

            // 验证文件类型
            String contentType = file.getContentType();
            if (contentType == null || !contentType.startsWith("image/")) {
                return Result.error("只支持图片文件");
            }

            // 上传文件到MinIO
            String filePath = minioUtil.uploadAvatar(file);

            // 返回访问路径
            Map<String, String> data = new HashMap<>();
            data.put("url", "/uploads/avatars/" + filePath.replace("avatars/", ""));
            data.put("filename", filePath.substring(filePath.lastIndexOf("/") + 1));
            data.put("originalFilename", file.getOriginalFilename());
            data.put("size", String.valueOf(file.getSize()));

            log.info("头像上传成功: {}", filePath);
            return Result.success("上传成功", data);

        } catch (Exception e) {
            log.error("头像上传失败: {}", e.getMessage());
            return Result.error("头像上传失败: " + e.getMessage());
        }
    }

    /**
     * 上传文件（PDF等）
     *
     * @param file 文件
     * @return 文件访问路径
     */
    @PostMapping("/file")
    public Result<Map<String, String>> uploadFile(@RequestParam("file") MultipartFile file) {
        try {
            // 验证文件
            if (file.isEmpty()) {
                return Result.error("文件不能为空");
            }

            // 限制文件大小（10MB）
            long maxSize = 10 * 1024 * 1024;
            if (file.getSize() > maxSize) {
                return Result.error("文件大小不能超过10MB");
            }

            // 上传文件到MinIO
            String filePath = minioUtil.uploadFile(file);

            // 返回访问路径
            Map<String, String> data = new HashMap<>();
            data.put("url", "/uploads/files/" + filePath.replace("files/", ""));
            data.put("filename", filePath.substring(filePath.lastIndexOf("/") + 1));
            data.put("originalFilename", file.getOriginalFilename());
            data.put("size", String.valueOf(file.getSize()));

            log.info("文件上传成功: {}", filePath);
            return Result.success("上传成功", data);

        } catch (Exception e) {
            log.error("文件上传失败: {}", e.getMessage());
            return Result.error("文件上传失败: " + e.getMessage());
        }
    }

    /**
     * 批量上传图片
     *
     * @param files 图片文件数组
     * @return 文件访问路径列表
     */
    @PostMapping("/images/batch")
    public Result<Map<String, Object>> uploadImages(@RequestParam("files") MultipartFile[] files) {
        try {
            Map<String, Object> result = new HashMap<>();
            Map<String, String> successFiles = new HashMap<>();
            Map<String, String> failedFiles = new HashMap<>();

            for (MultipartFile file : files) {
                try {
                    // 验证文件
                    if (file.isEmpty()) {
                        failedFiles.put(file.getOriginalFilename(), "文件为空");
                        continue;
                    }

                    // 验证文件类型
                    String contentType = file.getContentType();
                    if (contentType == null || !contentType.startsWith("image/")) {
                        failedFiles.put(file.getOriginalFilename(), "文件类型不支持");
                        continue;
                    }

                    // 上传文件到MinIO
                    String filePath = minioUtil.uploadImage(file);

                    successFiles.put(file.getOriginalFilename(), "/uploads/images/" + filePath.replace("images/", ""));

                } catch (Exception e) {
                    failedFiles.put(file.getOriginalFilename(), e.getMessage());
                }
            }

            result.put("success", successFiles);
            result.put("failed", failedFiles);
            result.put("total", files.length);
            result.put("successCount", successFiles.size());
            result.put("failedCount", failedFiles.size());

            log.info("批量图片上传完成: 成功{}个, 失败{}个", successFiles.size(), failedFiles.size());
            return Result.success("上传完成", result);

        } catch (Exception e) {
            log.error("批量上传失败: {}", e.getMessage());
            return Result.error("批量上传失败: " + e.getMessage());
        }
    }

    /**
     * 删除文件
     *
     * @param url 文件URL
     * @return 是否成功
     */
    @DeleteMapping("/file")
    public Result<String> deleteFile(@RequestParam("url") String url) {
        try {
            log.info("开始删除文件，URL: {}", url);
            
            // 从URL中提取文件路径
            String filePath = url.replace("/uploads/", "");
            log.info("提取文件路径: {}", filePath);

            // 删除文件
            minioUtil.deleteFile(filePath);

            log.info("文件删除成功: {}", url);
            return Result.success("删除成功");

        } catch (Exception e) {
            log.error("文件删除失败，URL: {}, 错误信息: {}, 堆栈信息: {}", url, e.getMessage(), e);
            return Result.error("文件删除失败: " + e.getMessage());
        }
    }
}
