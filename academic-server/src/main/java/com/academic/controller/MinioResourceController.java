package com.academic.controller;

import com.academic.utils.MinioUtil;
import io.minio.GetObjectArgs;
import io.minio.MinioClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
import java.io.InputStream;
import java.net.URLConnection;
import java.util.regex.Pattern;

/**
 * MinIO资源控制器
 * 处理/uploads/**请求，从MinIO获取文件并返回给客户端
 *
 * @author Academic Team
 */
@Slf4j
@RestController
public class MinioResourceController {

    @Autowired
    private MinioClient minioClient;

    @Autowired
    private MinioUtil minioUtil;

    /**
     * 从请求路径中提取文件路径
     */
    private String extractFilePath(HttpServletRequest request) {
        String requestURI = request.getRequestURI();
        log.info("原始请求URI: {}", requestURI);
        
        // 移除上下文路径 /api
        String pathWithoutContext = requestURI.replaceFirst(Pattern.quote("/api"), "");
        log.info("移除上下文路径后的路径: {}", pathWithoutContext);
        
        // 提取/uploads/后面的路径
        String filePath = pathWithoutContext.replaceFirst(Pattern.quote("/uploads/"), "");
        log.info("提取/uploads/后的路径: {}", filePath);
        
        // 确保路径格式正确，使用/作为分隔符
        String normalizedPath = filePath.replace("\\", "/");
        log.info("规范化后的路径: {}", normalizedPath);
        
        return normalizedPath;
    }

    /**
     * 获取文件的Content-Type
     */
    private String getContentType(String filePath) {
        return URLConnection.guessContentTypeFromName(filePath);
    }

    /**
     * 处理/uploads/**请求
     */
    @GetMapping("/uploads/**")
    public ResponseEntity<InputStreamResource> serveFile(HttpServletRequest request) {
        try {
            // 从请求路径中提取文件路径
            String filePath = extractFilePath(request);
            log.info("请求MinIO文件: {}", filePath);

            // 从MinIO获取文件
            InputStream inputStream = minioClient.getObject(
                    GetObjectArgs.builder()
                            .bucket("academic")
                            .object(filePath)
                            .build()
            );

            // 创建InputStreamResource
            InputStreamResource resource = new InputStreamResource(inputStream);

            // 返回文件给客户端
            return ResponseEntity.ok()
                    .contentType(org.springframework.http.MediaType.parseMediaType(getContentType(filePath)))
                    .body(resource);

        } catch (Exception e) {
            log.error("获取MinIO文件失败: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
}