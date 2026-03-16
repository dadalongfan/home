[根目录](../../../../../CLAUDE.md) > [src/main/java/com/academic](..) > **controller**

# Controller 模块 - API 控制器

> 最后更新：2026-02-08

## 模块职责

Controller 模块负责处理 HTTP 请求和响应，提供 RESTful API 接口。每个控制器对应一个业务领域，负责接收请求参数、调用 Service 层处理业务逻辑，并返回统一的响应格式。

## 模块结构

```
controller/
├── AuthController.java              # 认证控制器（登录、令牌验证）
├── NewsController.java              # 新闻控制器
├── MemberController.java            # 成员控制器
├── LeaderController.java            # 负责人信息控制器
├── PaperController.java             # 论文控制器
├── ProjectController.java           # 项目控制器
├── PatentController.java            # 专利控制器
├── HonorController.java             # 荣誉控制器
├── PartnerController.java           # 合作伙伴控制器
├── RecruitmentController.java       # 招聘信息控制器
├── SlideshowController.java         # 轮播图控制器
├── GalleryCategoryController.java   # 图片分类控制器
├── GalleryImageController.java      # 图片控制器
├── FileController.java              # 文件上传控制器
├── MinioResourceController.java     # MinIO 资源控制器
├── TranslationController.java       # 翻译服务控制器
├── ExpertiseController.java         # 专业技能控制器
├── MemberRoleController.java        # 成员角色控制器
└── ResearchDirectionController.java # 研究方向控制器
```

## 统一规范

### 1. 注解规范
```java
@Slf4j                          // Lombok 日志
@RestController                 // RESTful 控制器
@RequestMapping("/xxx")          // 路由前缀
public class XxxController {
    @Autowired
    private XxxService xxxService;
}
```

### 2. 响应格式
所有接口返回统一的 `Result<T>` 格式：
```java
// 成功
Result.success(data)
Result.success("消息", data)

// 失败
Result.error("错误消息")
Result.error(401, "未授权")
```

### 3. 异常处理
```java
try {
    // 业务逻辑
    return Result.success(data);
} catch (Exception e) {
    log.error("操作失败: {}", e.getMessage());
    return Result.error("操作失败");
}
```

## 核心 API 列表

### 认证模块 (AuthController)

**路由前缀**: `/api/auth`

| 方法 | 路径 | 描述 | 请求类型 |
|-----|------|------|---------|
| POST | `/login` | 管理员登录 | LoginRequest |
| GET | `/validate` | 验证 Token | Header: Authorization |
| GET | `/current-user` | 获取当前用户 | Header: Authorization |

**登录响应示例**:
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

---

### 成员模块 (MemberController)

**路由前缀**: `/api/members`

| 方法 | 路径 | 描述 |
|-----|------|------|
| GET | `/list` | 获取所有成员 |
| GET | `/role/{roleId}` | 按角色ID获取成员 |
| GET | `/list/by-role` | 按角色排序获取成员 |
| GET | `/{id}` | 获取成员详情 |
| POST | `/` | 添加成员 |
| PUT | `/{id}` | 更新成员 |
| DELETE | `/{id}` | 删除成员 |
| GET | `/supervisors` | 获取指导教师 |
| GET | `/teachers` | 获取专任教师 |
| GET | `/graduates/current` | 获取在读研究生 |
| GET | `/graduates/completed` | 获取毕业生 |

---

### 新闻模块 (NewsController)

**路由前缀**: `/api/news`

| 方法 | 路径 | 描述 | 参数 |
|-----|------|------|------|
| GET | `/page` | 分页查询新闻 | page, pageSize, category, year |
| GET | `/list` | 获取所有新闻（后台） | - |
| GET | `/{id}` | 获取新闻详情 | - |
| POST | `/` | 添加新闻 | News 对象 |
| PUT | `/{id}` | 更新新闻 | News 对象 |
| DELETE | `/{id}` | 删除新闻 | - |
| GET | `/important` | 获取重要新闻 | - |
| GET | `/years` | 获取新闻年份列表 | - |

**分页查询示例**:
```
GET /api/news/page?page=1&pageSize=10&category=学术动态&year=2024
```

---

### 负责人信息模块 (LeaderController)

**路由前缀**: `/api/leader`

| 方法 | 路径 | 描述 |
|-----|------|------|
| GET | `/info` | 获取负责人基本信息 |
| GET | `/education` | 获取教育经历 |
| GET | `/work-experience` | 获取工作经历 |
| GET | `/full-info` | 获取完整信息 |
| PUT | `/` | 更新负责人信息 |
| POST | `/education` | 保存/更新教育经历 |
| POST | `/work-experience` | 保存/更新工作经历 |
| DELETE | `/education/{id}` | 删除教育经历 |
| DELETE | `/work-experience/{id}` | 删除工作经历 |

---

### 文件上传模块 (FileController)

**路由前缀**: `/api/files`

| 方法 | 路径 | 描述 |
|-----|------|------|
| POST | `/upload` | 上传文件 |
| DELETE | `/delete` | 删除文件 |

**上传配置**:
- 最大文件大小: 10MB
- 最大请求大小: 50MB
- 支持类型: 图片、文档等

---

### 翻译服务模块 (TranslationController)

**路由前缀**: `/api/translate`

| 方法 | 路径 | 描述 | 参数 |
|-----|------|------|------|
| GET | `/text` | 文本翻译 | text, source, target |
| POST | `/html` | HTML 翻译 | html, source, target |
| POST | `/batch` | 批量文本翻译 | texts[], source, target |

**翻译示例**:
```
GET /api/translate/text?text=你好&source=zh&target=en
```

---

### 其他业务模块

**论文管理** (`/api/papers`):
- CRUD 操作

**项目管理** (`/api/projects`):
- CRUD 操作

**专利管理** (`/api/patents`):
- CRUD 操作

**荣誉管理** (`/api/honors`):
- CRUD 操作

**合作伙伴** (`/api/partners`):
- CRUD 操作

**招聘信息** (`/api/recruitment`):
- CRUD 操作

**轮播图** (`/api/slideshows`):
- CRUD 操作

**图片库** (`/api/gallery-categories`, `/api/gallery-images`):
- 分类和图片管理

**研究方向** (`/api/research-directions`):
- CRUD 操作

**专业技能** (`/api/expertise`):
- CRUD 操作

**成员角色** (`/api/member-roles`):
- CRUD 操作

## 接口认证

部分接口需要 JWT 认证，在请求头中添加：
```
Authorization: Bearer <token>
```

## 请求示例

### 使用 cURL
```bash
# 登录
curl -X POST http://localhost:8896/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"admin123"}'

# 获取成员列表（需要认证）
curl -X GET http://localhost:8896/api/members/list \
  -H "Authorization: Bearer <token>"

# 上传文件
curl -X POST http://localhost:8896/api/files/upload \
  -H "Authorization: Bearer <token>" \
  -F "file=@image.jpg"
```

### 使用 JavaScript (fetch)
```javascript
// 登录
const login = async () => {
  const response = await fetch('http://localhost:8896/api/auth/login', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ username: 'admin', password: 'admin123' })
  });
  const data = await response.json();
  return data.data.token;
};

// 获取成员列表
const getMembers = async (token) => {
  const response = await fetch('http://localhost:8896/api/members/list', {
    headers: { 'Authorization': `Bearer ${token}` }
  });
  return await response.json();
};
```

## 错误码说明

| 错误码 | 描述 |
|-------|------|
| 200 | 成功 |
| 401 | 未授权/Token 无效 |
| 500 | 服务器内部错误 |

## 常见问题 (FAQ)

### Q1: 如何添加新的控制器？

1. 创建新的 Controller 类，添加 `@RestController` 注解
2. 定义 `@RequestMapping` 路由前缀
3. 注入对应的 Service
4. 实现 CRUD 接口方法
5. 返回统一的 `Result<T>` 格式

### Q2: 如何实现文件上传？

```java
@PostMapping("/upload")
public Result<String> upload(@RequestParam("file") MultipartFile file) {
    try {
        String filePath = minioUtil.uploadFile(file);
        return Result.success(filePath);
    } catch (Exception e) {
        return Result.error("上传失败");
    }
}
```

### Q3: 如何实现分页查询？

```java
@GetMapping("/page")
public Result<IPage<Entity>> getPage(
    @RequestParam(defaultValue = "1") int page,
    @RequestParam(defaultValue = "10") int pageSize) {
    IPage<Entity> pageResult = service.getPage(page, pageSize);
    return Result.success(pageResult);
}
```

## 相关文件清单

### 核心控制器
- `AuthController.java`
- `MemberController.java`
- `NewsController.java`
- `LeaderController.java`

### 业务控制器
- `PaperController.java`
- `ProjectController.java`
- `PatentController.java`
- `HonorController.java`
- `PartnerController.java`
- `RecruitmentController.java`
- `SlideshowController.java`
- `GalleryCategoryController.java`
- `GalleryImageController.java`
- `ExpertiseController.java`
- `MemberRoleController.java`
- `ResearchDirectionController.java`

### 支撑控制器
- `FileController.java`
- `MinioResourceController.java`
- `TranslationController.java`

## 变更记录 (Changelog)

### 2026-02-08
- 创建 Controller 模块文档
- 整理所有控制器列表和 API 接口
- 添加请求示例和错误码说明
