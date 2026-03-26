package com.academic.utils;

import io.minio.*;
import io.minio.errors.*;
import io.minio.http.Method;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/**
 * MinIO工具类
 *
 * @author Academic Team
 */
@Slf4j
@Component
public class MinioUtil {

    private final MinioClient minioClient;

    @Value("${minio.bucket-name}")
    private String bucketName;

    @Value("${minio.endpoint}")
    private String endpoint;

    public MinioUtil(MinioClient minioClient) {
        this.minioClient = minioClient;
    }

    /**
     * 确保桶存在
     */
    private void ensureBucketExists() throws Exception {
        boolean exists = minioClient.bucketExists(BucketExistsArgs.builder().bucket(bucketName).build());
        if (!exists) {
            minioClient.makeBucket(MakeBucketArgs.builder().bucket(bucketName).build());
            log.info("创建MinIO桶成功: {}", bucketName);
        }
    }

    /**
     * 生成唯一文件名
     */
    private String generateUniqueFileName(MultipartFile file) {
        String originalFilename = file.getOriginalFilename();
        String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
        return UUID.randomUUID().toString() + extension;
    }

    /**
     * 生成文件路径
     */
    private String generateFilePath(String fileType) {
        String dateDir = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        return fileType + "/" + dateDir + "/";
    }

    /**
     * 上传文件到MinIO
     */
    public String uploadFile(MultipartFile file, String fileType) throws Exception {
        ensureBucketExists();

        // 生成唯一文件名
        String fileName = generateUniqueFileName(file);
        // 生成文件路径
        String filePath = generateFilePath(fileType);
        // 完整的文件路径
        String fullPath = filePath + fileName;

        try (InputStream inputStream = file.getInputStream()) {
            // 上传文件到MinIO
            minioClient.putObject(
                    PutObjectArgs.builder()
                            .bucket(bucketName)
                            .object(fullPath)
                            .stream(inputStream, file.getSize(), -1)
                            .contentType(file.getContentType())
                            .build()
            );
        }

        log.info("文件上传到MinIO成功: {}, 路径: {}", fileName, fullPath);
        return fullPath;
    }

    /**
     * 上传图片
     */
    public String uploadImage(MultipartFile file) throws Exception {
        return uploadFile(file, "images");
    }

    /**
     * 上传文件
     */
    public String uploadFile(MultipartFile file) throws Exception {
        return uploadFile(file, "files");
    }

    /**
     * 上传头像
     */
    public String uploadAvatar(MultipartFile file) throws Exception {
        return uploadFile(file, "avatars");
    }

    /**
     * 删除MinIO中的文件
     */
    public boolean deleteFile(String filePath) throws Exception {
        // 从URL中提取文件路径
        if (filePath.startsWith("/uploads/")) {
            filePath = filePath.replace("/uploads/", "");
        }

        // 将URL中的/替换为系统文件分隔符，确保路径匹配
        filePath = filePath.replace("/", "/");

        // 删除文件
        minioClient.removeObject(
                RemoveObjectArgs.builder()
                        .bucket(bucketName)
                        .object(filePath)
                        .build()
        );

        log.info("文件从MinIO删除成功: {}", filePath);
        return true;
    }

    /**
     * 获取文件URL（预签名URL，有效期1天）
     */
    public String getFileUrl(String filePath) throws Exception {
        // 从URL中提取文件路径
        if (filePath.startsWith("/uploads/")) {
            filePath = filePath.replace("/uploads/", "");
        }

        // 生成预签名URL，有效期1天
        String url = minioClient.getPresignedObjectUrl(
                GetPresignedObjectUrlArgs.builder()
                        .method(Method.GET)
                        .bucket(bucketName)
                        .object(filePath)
                        .expiry(1, TimeUnit.DAYS)
                        .build()
        );

        log.info("获取MinIO文件URL成功: {}", url);
        return url;
    }

    /**
     * 获取文件公开访问URL（永久有效，不使用预签名）
     * 用于MinIO Bucket设置为公开访问时
     *
     * @param filePath 文件路径，如 "images/2026-03-25/xxx.jpg"
     * @return 完整的HTTP访问URL
     */
    public String getPublicFileUrl(String filePath) {
        // 从URL中提取文件路径
        if (filePath.startsWith("/uploads/")) {
            filePath = filePath.replace("/uploads/", "");
        }

        // 直接拼接永久URL：http://endpoint/bucket-name/file-path
        String publicUrl = endpoint + "/" + bucketName + "/" + filePath;

        log.info("生成MinIO公开URL: {}", publicUrl);
        return publicUrl;
    }

    /**
     * 获取Bucket名称
     *
     * @return bucket名称
     */
    public String getBucketName() {
        return bucketName;
    }
}