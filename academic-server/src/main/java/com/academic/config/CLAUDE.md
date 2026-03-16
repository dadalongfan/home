[根目录](../../../../../CLAUDE.md) > [src/main/java/com/academic](..) > **config**

# Config 模块 - 系统配置

> 最后更新：2026-02-08

## 模块职责

Config 模块负责系统级的配置管理，包括跨域配置、MinIO 对象存储配置、静态资源配置和 MyBatis-Plus 元数据自动填充。

## 模块结构

```
config/
├── CorsConfig.java              # 跨域配置
├── MinioConfig.java             # MinIO 客户端配置
├── StaticResourceConfig.java    # 静态资源配置
└── MyMetaObjectHandler.java     # MyBatis-Plus 字段自动填充
```

## 配置类详解

### 1. CorsConfig - 跨域配置

**文件路径**: `CorsConfig.java`

**功能**:
- 配置 CORS (Cross-Origin Resource Sharing) 跨域访问
- 允许前端应用跨域调用 API

**配置项**:
- `addAllowedOriginPattern("*")` - 允许所有域名（开发环境）
- `addAllowedHeader("*")` - 允许所有请求头
- `addAllowedMethod("*")` - 允许所有 HTTP 方法
- `setAllowCredentials(true)` - 允许携带凭证
- `addExposedHeader("Authorization")` - 暴露 Authorization 响应头

**生产环境建议**:
- 修改 `addAllowedOriginPattern` 为具体的前端域名
- 限制允许的 HTTP 方法和请求头

---

### 2. MinioConfig - MinIO 客户端配置

**文件路径**: `MinioConfig.java`

**功能**:
- 创建 MinIO 客户端 Bean
- 配置对象存储连接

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

**使用方式**:
```java
@Autowired
private MinioClient minioClient;
```

---

### 3. StaticResourceConfig - 静态资源配置

**文件路径**: `StaticResourceConfig.java`

**功能**:
- 配置静态资源访问路径
- 映射本地文件系统到 HTTP 资源

**配置项**:
- 将 `/uploads/**` 路径映射到本地文件系统
- 支持直接通过 HTTP 访问上传的文件

**使用示例**:
- 访问: `http://localhost:8896/api/uploads/images/2024-01-01/xxx.jpg`
- 对应文件: `./uploads/images/2024-01-01/xxx.jpg`

---

### 4. MyMetaObjectHandler - 字段自动填充

**文件路径**: `MyMetaObjectHandler.java`

**功能**:
- 自动填充 `createdAt` (创建时间)
- 自动填充 `updatedAt` (更新时间)

**工作原理**:
- 实现 MyBatis-Plus 的 `MetaObjectHandler` 接口
- 在插入数据时自动设置 `createdAt`
- 在插入和更新时自动设置 `updatedAt`

**使用条件**:
- 实体类需要继承 `BaseEntity`
- 字段需要标注 `@TableField(fill = FieldFill.INSERT)` 或 `@TableField(fill = FieldFill.INSERT_UPDATE)`

**示例**:
```java
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("news")
public class News extends BaseEntity {
    // 继承 createdAt 和 updatedAt 字段
    // 插入时会自动填充这两个字段
}
```

## 配置文件位置

主配置文件: `src/main/resources/application.yml`

关键配置项:
- `server.port` - 服务端口 (8896)
- `spring.datasource.*` - 数据库连接
- `mybatis-plus.*` - MyBatis-Plus 配置
- `jwt.*` - JWT 令牌配置
- `minio.*` - MinIO 配置
- `tencent.cloud.*` - 腾讯云 API 配置

## 常见问题 (FAQ)

### Q1: 如何修改跨域配置以限制访问域名？

修改 `CorsConfig.java` 中的 `addAllowedOriginPattern`:
```java
// 仅允许特定域名
config.addAllowedOrigin("https://example.com");
config.addAllowedOrigin("https://admin.example.com");
```

### Q2: MinIO 连接失败怎么办？

检查:
1. MinIO 服务是否正常运行
2. `application.yml` 中的 endpoint 配置是否正确
3. 访问密钥是否正确
4. 网络连接是否畅通

### Q3: 如何更改静态资源路径？

修改 `StaticResourceConfig.java` 中的 `addResourceLocations`:
```java
registry.addResourceHandler("/files/**")
        .addResourceLocations("file:/path/to/files/");
```

### Q4: 自动填充字段不生效？

确认:
1. 实体类继承了 `BaseEntity`
2. 字段标注了正确的 `@TableField(fill = ...)` 注解
3. `MyMetaObjectHandler` 已注册为 Spring Bean

## 相关文件清单

- `src/main/java/com/academic/config/CorsConfig.java`
- `src/main/java/com/academic/config/MinioConfig.java`
- `src/main/java/com/academic/config/StaticResourceConfig.java`
- `src/main/java/com/academic/config/MyMetaObjectHandler.java`
- `src/main/resources/application.yml`

## 变更记录 (Changelog)

### 2026-02-08
- 创建 Config 模块文档
- 添加配置类详细说明
- 补充常见问题解答
