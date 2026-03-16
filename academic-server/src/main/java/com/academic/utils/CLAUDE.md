[根目录](../../../../../CLAUDE.md) > [src/main/java/com/academic](..) > **utils**

# Utils 模块 - 工具类

> 最后更新：2026-02-08

## 模块职责

Utils 模块提供系统中的工具类，封装常用功能，如文件上传、文件删除等。

## 模块结构

```
utils/
├── MinioUtil.java          # MinIO 对象存储工具
└── FileDeleteUtil.java     # 文件删除工具
```

## 工具类详解

### 1. MinioUtil - MinIO 对象存储工具

**文件路径**: `MinioUtil.java`

**用途**: 封装 MinIO 文件上传、下载、删除操作

**依赖配置** (`application.yml`):
```yaml
minio:
  endpoint: http://39.100.78.167:9000
  access-key: minioadmin
  secret-key: ${MINIO_SECRET_KEY:LongYuan@666888}
  bucket-name: academic
  connect-timeout: 10000
  write-timeout: 60000
  read-timeout: 10000
```

**核心方法**:

| 方法 | 描述 | 返回值 |
|-----|------|-------|
| `uploadImage(MultipartFile)` | 上传图片 | 文件路径 |
| `uploadFile(MultipartFile)` | 上传文件 | 文件路径 |
| `uploadAvatar(MultipartFile)` | 上传头像 | 文件路径 |
| `uploadFile(MultipartFile, fileType)` | 上传文件到指定类型 | 文件路径 |
| `deleteFile(String)` | 删除文件 | boolean |
| `getFileUrl(String)` | 获取文件预签名 URL | URL |

**使用示例**:
```java
@Autowired
private MinioUtil minioUtil;

// 上传图片
@PostMapping("/upload")
public Result<String> upload(@RequestParam("file") MultipartFile file) {
    try {
        String filePath = minioUtil.uploadImage(file);
        return Result.success(filePath);
    } catch (Exception e) {
        return Result.error("上传失败");
    }
}

// 删除文件
@DeleteMapping("/delete")
public Result<Void> delete(@RequestParam String filePath) {
    try {
        minioUtil.deleteFile(filePath);
        return Result.success("删除成功");
    } catch (Exception e) {
        return Result.error("删除失败");
    }
}

// 获取文件 URL
@GetMapping("/url")
public Result<String> getUrl(@RequestParam String filePath) {
    try {
        String url = minioUtil.getFileUrl(filePath);
        return Result.success(url);
    } catch (Exception e) {
        return Result.error("获取URL失败");
    }
}
```

**文件路径格式**:
```
images/2024-02-08/uuid-filename.jpg
files/2024-02-08/uuid-filename.pdf
avatars/2024-02-08/uuid-filename.jpg
```

**特性**:
- 自动确保 Bucket 存在
- 自动生成唯一文件名（UUID）
- 按日期组织文件目录
- 支持文件类型分类

---

### 2. FileDeleteUtil - 文件删除工具

**文件路径**: `FileDeleteUtil.java`

**用途**: 统一处理文件删除逻辑，支持本地文件和 MinIO 文件

**核心方法**:
```java
@Component
public class FileDeleteUtil {

    @Autowired
    private MinioUtil minioUtil;

    /**
     * 根据文件 URL 删除文件
     * 自动识别是本地文件还是 MinIO 文件
     */
    public void deleteFileByUrl(String fileUrl);
}
```

**使用示例**:
```java
@Autowired
private FileDeleteUtil fileDeleteUtil;

// 删除成员时删除头像
public boolean deleteMember(Integer id) {
    Member member = memberMapper.selectById(id);
    if (member != null && member.getAvatarUrl() != null) {
        fileDeleteUtil.deleteFileByUrl(member.getAvatarUrl());
    }
    return memberMapper.deleteById(id) > 0;
}

// 更新成员时删除旧头像
public boolean updateMember(Member member) {
    Member oldMember = memberMapper.selectById(member.getId());
    if (oldMember != null && oldMember.getAvatarUrl() != null) {
        if (!oldMember.getAvatarUrl().equals(member.getAvatarUrl())) {
            fileDeleteUtil.deleteFileByUrl(oldMember.getAvatarUrl());
        }
    }
    return memberMapper.updateById(member) > 0;
}
```

**特性**:
- 自动识别文件类型（本地/MinIO）
- 安全的异常处理（删除失败不影响业务）
- 支持相对路径和绝对路径

---

## MinIO 配置说明

### MinioClient Bean
```java
@Configuration
public class MinioConfig {

    @Value("${minio.endpoint}")
    private String endpoint;

    @Value("${minio.access-key}")
    private String accessKey;

    @Value("${minio.secret-key}")
    private String secretKey;

    @Bean
    public MinioClient minioClient() {
        return MinioClient.builder()
            .endpoint(endpoint)
            .credentials(accessKey, secretKey)
            .build();
    }
}
```

### Bucket 策略
```json
{
  "Version": "2012-10-17",
  "Statement": [
    {
      "Effect": "Allow",
      "Principal": {"AWS": "*"},
      "Action": ["s3:GetObject"],
      "Resource": ["arn:aws:s3:::academic/*"]
    }
  ]
}
```

---

## 文件上传最佳实践

### 1. 文件验证
```java
@PostMapping("/upload")
public Result<String> upload(@RequestParam("file") MultipartFile file) {
    // 验证文件
    if (file.isEmpty()) {
        return Result.error("文件不能为空");
    }

    // 验证文件大小
    if (file.getSize() > 10 * 1024 * 1024) {
        return Result.error("文件大小不能超过 10MB");
    }

    // 验证文件类型
    String contentType = file.getContentType();
    if (!contentType.startsWith("image/")) {
        return Result.error("只能上传图片文件");
    }

    try {
        String filePath = minioUtil.uploadImage(file);
        return Result.success(filePath);
    } catch (Exception e) {
        return Result.error("上传失败");
    }
}
```

### 2. 文件类型限制
```java
// application.yml
spring:
  servlet:
    multipart:
      enabled: true
      max-file-size: 10MB
      max-request-size: 50MB
```

### 3. 文件命名规则
- UUID + 原始扩展名
- 按日期组织目录
- 示例：`images/2024-02-08/a1b2c3d4-e5f6-7890-abcd-ef1234567890.jpg`

### 4. 文件删除时机
- 删除数据记录时同步删除文件
- 更新文件时先删除旧文件
- 使用事务确保一致性

---

## 常见问题 (FAQ)

### Q1: MinIO 连接失败怎么办？

检查项：
1. MinIO 服务是否运行
2. 端点地址是否正确
3. 访问密钥是否正确
4. 网络连接是否畅通
5. 防火墙规则是否允许

### Q2: 如何切换到本地文件存储？

替换 `MinioUtil` 实现：
```java
@Component
public class LocalFileUtil {

    @Value("${file.upload.path}")
    private String uploadPath;

    public String uploadFile(MultipartFile file) throws IOException {
        String fileName = UUID.randomUUID() +getExtension(file.getOriginalFilename());
        String filePath = uploadPath + fileName;
        file.transferTo(new File(filePath));
        return "/uploads/" + fileName;
    }
}
```

### Q3: 如何实现文件预览？

方式一：使用预签名 URL
```java
String url = minioUtil.getFileUrl(filePath);
// URL 有效期 1 天
```

方式二：通过文件流返回
```java
@GetMapping("/preview")
public void preview(@RequestParam String filePath, HttpServletResponse response) {
    InputStream stream = minioClient.getObject(...);
    StreamUtils.copy(stream, response.getOutputStream());
}
```

### Q4: 如何处理大文件上传？

使用分片上传：
```java
// 前端分片
// 后端合并
public String mergeChunks(String fileId, List<MultipartFile> chunks) {
    // 合并逻辑
}
```

---

## 相关文件清单

- `utils/MinioUtil.java`
- `utils/FileDeleteUtil.java`
- `config/MinioConfig.java`

---

## 变更记录 (Changelog)

### 2026-02-08
- 创建 Utils 模块文档
- 添加 MinioUtil 和 FileDeleteUtil 使用说明
- 补充文件上传最佳实践和常见问题
