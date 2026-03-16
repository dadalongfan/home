[根目录](../../../../../CLAUDE.md) > [src/main/java/com/academic](..) > **dto**

# DTO 模块 - 数据传输对象

> 最后更新：2026-02-08

## 模块职责

DTO (Data Transfer Object) 模块定义了系统接口层的数据传输对象，用于封装请求参数和响应数据。DTO 不直接映射数据库表，而是根据业务需求设计。

## 模块结构

```
dto/
├── LoginRequest.java          # 登录请求 DTO
└── LoginResponse.java         # 登录响应 DTO
```

## DTO 详解

### 1. LoginRequest - 登录请求

**文件路径**: `LoginRequest.java`

**用途**: 管理员登录请求参数

**字段说明**:
```java
@Data
public class LoginRequest {
    @NotBlank(message = "用户名不能为空")
    private String username;

    @NotBlank(message = "密码不能为空")
    private String password;
}
```

**验证注解**:
- `@NotBlank` - 非空验证（用于 String）

**使用示例**:
```java
@PostMapping("/login")
public Result<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
    // request.username 和 request.password 已经验证
    LoginResponse response = authService.login(request);
    return Result.success(response);
}
```

---

### 2. LoginResponse - 登录响应

**文件路径**: `LoginResponse.java`

**用途**: 管理员登录成功后的响应数据

**字段说明**:
```java
@Data
@Builder
public class LoginResponse {
    private String token;         // JWT 令牌
    private String username;      // 用户名
    private String tokenType;     // 令牌类型（Bearer）
    private Long expiresIn;       // 过期时间（毫秒）
}
```

**使用注解**:
- `@Data` - Lombok 生成 getter/setter
- `@Builder` - Lombok 支持构建者模式

**响应示例**:
```json
{
  "code": 200,
  "message": "登录成功",
  "data": {
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
    "username": "admin",
    "tokenType": "Bearer",
    "expiresIn": 86400000
  }
}
```

**使用示例**:
```java
// Service 层构建响应
return LoginResponse.builder()
    .token(jwtUtil.generateToken(username))
    .username(username)
    .tokenType("Bearer")
    .expiresIn(jwtExpiration)
    .build();
```

---

## DTO 设计原则

### 1. 请求 DTO (Request)
- 使用 `@Valid` 注解触发验证
- 使用 JSR-303 验证注解
- 只包含必要的字段
- 提供清晰的错误消息

**常用验证注解**:
```java
@NotNull(message = "不能为 null")
@NotBlank(message = "不能为空")
@NotEmpty(message = "不能为空")
@Min(value = 0, message = "最小值为 0")
@Max(value = 100, message = "最大值为 100")
@Size(min = 1, max = 50, message = "长度在 1-50 之间")
@Email(message = "邮箱格式不正确")
@Pattern(regexp = "^[a-zA-Z0-9]+$", message = "只能包含字母和数字")
@Past(message = "必须是过去的日期")
@Future(message = "必须是未来的日期")
```

### 2. 响应 DTO (Response)
- 使用 `@Builder` 支持构建者模式
- 只返回必要的数据
- 避免暴露敏感信息
- 可以包含计算字段

---

## 扩展 DTO 示例

### 分页请求 DTO
```java
@Data
public class PageRequest {
    @Min(value = 1, message = "页码最小为 1")
    private Integer page = 1;

    @Min(value = 1, message = "每页大小最小为 1")
    @Max(value = 100, message = "每页大小最大为 100")
    private Integer pageSize = 10;
}
```

### 成员请求 DTO
```java
@Data
public class MemberRequest {
    private Integer id;

    @NotBlank(message = "姓名不能为空")
    private String name;

    @NotNull(message = "角色ID不能为空")
    private Integer roleId;

    @Email(message = "邮箱格式不正确")
    private String email;

    private String phone;
    private Integer grade;
    private Boolean isGraduated;
    private String bio;
    private String researchDirection;
}
```

### 成员响应 DTO
```java
@Data
@Builder
public class MemberResponse {
    private Integer id;
    private String name;
    private String roleName;
    private String avatarUrl;
    private String email;
    private String phone;
    private Integer grade;
    private Boolean isGraduated;
    private String researchDirection;
    private LocalDateTime createdAt;
}
```

---

## DTO vs Entity

### DTO (Data Transfer Object)
- 用于接口层的数据传输
- 根据业务需求设计
- 可以包含验证注解
- 不映射数据库表

### Entity (实体)
- 用于数据持久化
- 映射数据库表结构
- 包含数据库相关注解
- 继承 BaseEntity

**转换示例**:
```java
// Entity -> DTO
MemberResponse response = MemberResponse.builder()
    .id(member.getId())
    .name(member.getName())
    .roleName(member.getRoleName())
    .build();

// DTO -> Entity
Member member = new Member();
member.setName(request.getName());
member.setRoleId(request.getRoleId());
memberMapper.insert(member);
```

---

## 常见问题 (FAQ)

### Q1: 何时需要创建 DTO？

- 接口参数与实体字段不一致时
- 需要添加验证规则时
- 需要隐藏敏感字段时
- 需要组合多个实体数据时

### Q2: DTO 和 Entity 能否通用？

不推荐。DTO 和 Entity 的职责不同：
- Entity 用于数据持久化
- DTO 用于数据传输

混合使用会导致：
- 安全问题（暴露敏感字段）
- 验证问题（验证注解冲突）
- 维护困难（职责不清）

### Q3: 如何优雅地转换 DTO 和 Entity？

方式一：手动转换（简单场景）
```java
MemberResponse toResponse(Member member) {
    return MemberResponse.builder()
        .id(member.getId())
        .name(member.getName())
        .build();
}
```

方式二：使用工具类（如 MapStruct、BeanUtils）
```java
// 使用 Spring BeanUtils
MemberResponse response = new MemberResponse();
BeanUtils.copyProperties(member, response);
```

方式三：在 Service 层封装
```java
public MemberResponse getMemberById(Integer id) {
    Member member = memberMapper.selectById(id);
    return convertToResponse(member);
}
```

## 相关文件清单

- `dto/LoginRequest.java`
- `dto/LoginResponse.java`

## 变更记录 (Changelog)

### 2026-02-08
- 创建 DTO 模块文档
- 添加现有 DTO 说明
- 补充 DTO 设计原则和示例
