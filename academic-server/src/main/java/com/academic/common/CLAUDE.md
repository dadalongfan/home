[根目录](../../../../../CLAUDE.md) > [src/main/java/com/academic](..) > **common**

# Common 模块 - 通用组件

> 最后更新：2026-02-08

## 模块职责

Common 模块提供系统中通用的组件和工具类，包括统一响应格式、JWT 令牌工具等。

## 模块结构

```
common/
├── Result.java         # 统一响应结果类
└── JwtUtil.java        # JWT 令牌工具类
```

## 组件详解

### 1. Result - 统一响应结果

**文件路径**: `Result.java`

**用途**: 封装所有 API 接口的响应格式

**字段说明**:
```java
@Data
public class Result<T> implements Serializable {
    private Integer code;        // 状态码
    private String message;      // 返回消息
    private T data;             // 返回数据
    private Long timestamp;     // 时间戳
}
```

**响应示例**:
```json
{
  "code": 200,
  "message": "操作成功",
  "data": { /* 实际数据 */ },
  "timestamp": 1234567890
}
```

**静态方法**:
```java
// 成功（无数据）
Result.success()

// 成功（带数据）
Result.success(data)

// 成功（自定义消息）
Result.success("消息", data)

// 失败（默认500）
Result.error("错误消息")

// 失败（自定义状态码）
Result.error(401, "未授权")
```

**使用示例**:
```java
// Controller 中使用
@GetMapping("/list")
public Result<List<Member>> getList() {
    try {
        List<Member> list = memberService.getAllMembers();
        return Result.success(list);
    } catch (Exception e) {
        return Result.error("获取失败");
    }
}

// Service 中使用（不推荐，应抛异常）
public Result<Member> getMember(Integer id) {
    Member member = memberMapper.selectById(id);
    if (member == null) {
        return Result.error("成员不存在");
    }
    return Result.success(member);
}
```

---

### 2. JwtUtil - JWT 令牌工具

**文件路径**: `JwtUtil.java`

**用途**: 生成和验证 JWT 令牌

**依赖配置** (`application.yml`):
```yaml
jwt:
  secret: academic-homepage-secret-key-2024-very-long-and-secure
  expiration: 86400000  # 24小时
```

**核心方法**:
```java
@Component
public class JwtUtil {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private Long expiration;

    // 生成令牌
    public String generateToken(String username);

    // 验证令牌
    public boolean validateToken(String token);

    // 从令牌获取用户名
    public String getUsernameFromToken(String token);

    // 检查令牌是否过期
    private Boolean isTokenExpired(String token);
}
```

**JWT 结构**:
```
Header.Payload.Signature

Header: {"alg":"HS256","typ":"JWT"}
Payload: {"sub":"username","iat":1234567890,"exp":1234567890}
Signature: HMACSHA256(secret, base64UrlEncode(header) + "." + base64UrlEncode(payload))
```

**使用示例**:
```java
@Autowired
private JwtUtil jwtUtil;

// 生成令牌
String token = jwtUtil.generateToken("admin");

// 验证令牌
boolean isValid = jwtUtil.validateToken(token);

// 获取用户名
String username = jwtUtil.getUsernameFromToken(token);
```

**令牌格式**:
```
Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
```

---

## 状态码规范

| 状态码 | 描述 | 使用场景 |
|-------|------|---------|
| 200 | 成功 | 操作成功 |
| 400 | 请求错误 | 参数验证失败 |
| 401 | 未授权 | Token 无效或过期 |
| 403 | 禁止访问 | 权限不足 |
| 404 | 资源不存在 | 查询的资源不存在 |
| 500 | 服务器错误 | 系统内部错误 |

**使用示例**:
```java
// 200 - 成功
return Result.success(data);

// 400 - 参数错误
return Result.error(400, "参数验证失败");

// 401 - 未授权
return Result.unauthorized("Token 无效");

// 500 - 服务器错误
return Result.error("系统错误");
```

---

## 使用最佳实践

### 1. Controller 层
```java
@RestController
public class XxxController {

    @PostMapping("/xxx")
    public Result<Xxx> createXxx(@RequestBody XxxRequest request) {
        try {
            Xxx data = xxxService.create(request);
            return Result.success("创建成功", data);
        } catch (ValidationException e) {
            return Result.error(400, e.getMessage());
        } catch (Exception e) {
            log.error("创建失败", e);
            return Result.error("创建失败");
        }
    }
}
```

### 2. JWT 认证流程
```java
// 1. 用户登录
String token = jwtUtil.generateToken(username);
return Result.success(LoginResponse.builder()
    .token(token)
    .tokenType("Bearer")
    .expiresIn(expiration)
    .build());

// 2. 客户端保存 Token
localStorage.setItem('token', token);

// 3. 后续请求携带 Token
fetch('/api/xxx', {
    headers: {
        'Authorization': 'Bearer ' + token
    }
});

// 4. 服务端验证 Token
String token = request.getHeader("Authorization").replace("Bearer ", ");
if (!jwtUtil.validateToken(token)) {
    return Result.unauthorized("Token 无效");
}
String username = jwtUtil.getUsernameFromToken(token);
```

### 3. 统一异常处理（可选）
```java
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public Result<Void> handleException(Exception e) {
        log.error("系统错误", e);
        return Result.error("系统错误，请稍后重试");
    }

    @ExceptionHandler(ValidationException.class)
    public Result<Void> handleValidationException(ValidationException e) {
        return Result.error(400, e.getMessage());
    }
}
```

---

## 常见问题 (FAQ)

### Q1: 如何自定义状态码？

使用 `Result.error(code, message)` 方法：
```java
return Result.error(1001, "自定义错误");
```

### Q2: JWT 过期时间如何设置？

在 `application.yml` 中配置（单位：毫秒）：
```yaml
jwt:
  expiration: 86400000  # 24小时
  # 或 7天: 604800000
  # 或 30天: 2592000000
```

### Q3: 如何实现 Token 刷新？

方式一：在 Token 过期前自动刷新
```java
// 检查 Token 即将过期（如剩余1小时）
if (isTokenExpiringSoon(token)) {
    String newToken = jwtUtil.generateToken(username);
    return Result.success("Token 已刷新", newToken);
}
```

方式二：提供刷新 Token 接口
```java
@PostMapping("/refresh")
public Result<String> refreshToken(@RequestHeader("Authorization") String token) {
    String username = jwtUtil.getUsernameFromToken(token);
    String newToken = jwtUtil.generateToken(username);
    return Result.success(newToken);
}
```

### Q4: 如何实现 Token 黑名单？

使用 Redis 存储已注销的 Token：
```java
// 注销时
redisTemplate.opsForValue().set("blacklist:" + token, "1", expiration, TimeUnit.MILLISECONDS);

// 验证时检查
if (redisTemplate.hasKey("blacklist:" + token)) {
    return false;  // Token 已在黑名单中
}
```

---

## 安全建议

### 1. JWT 密钥
- 生产环境使用足够长的随机密钥（至少 256 位）
- 定期更换密钥
- 不要在代码中硬编码密钥

### 2. Token 有效期
- 根据业务需求设置合理的有效期
- 敏感操作使用较短的过期时间
- 考虑实现刷新 Token 机制

### 3. HTTPS
- 生产环境必须使用 HTTPS
- 防止 Token 被窃取

### 4. Token 存储
- 前端使用 httpOnly Cookie 存储（防止 XSS）
- 或使用 localStorage（需要防范 XSS）

---

## 相关文件清单

- `common/Result.java`
- `common/JwtUtil.java`

---

## 变更记录 (Changelog)

### 2026-02-08
- 创建 Common 模块文档
- 添加 Result 和 JwtUtil 使用说明
- 补充状态码规范和最佳实践
