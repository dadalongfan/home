# Academic Server - 学术主页管理系统后端

> 最后更新：2026-02-08

## 项目愿景

Academic Server 是一个基于 Spring Boot 3.2 的学术主页管理系统后端服务，为学术团队提供完整的网站内容管理功能。系统采用 RESTful API 设计，支持新闻管理、成员管理、负责人信息、研究成果、图片库等功能，并提供 MinIO 对象存储和腾讯云翻译服务集成。

## 架构总览

### 技术栈
- **框架**: Spring Boot 3.2.0
- **ORM**: MyBatis-Plus 3.5.7
- **数据库**: MySQL 8.0+
- **认证**: JWT (jjwt 0.12.3)
- **对象存储**: MinIO 8.5.6
- **翻译服务**: 腾讯云翻译 API
- **JDK**: Java 17+

### 分层架构
```
Controller Layer (控制器层)
    ↓
Service Layer (业务逻辑层)
    ↓
Mapper Layer (数据访问层 - MyBatis-Plus)
    ↓
Database (MySQL数据库)
```

## 模块结构图

```mermaid
graph TD
    A["academic-server (根)"] --> B["src/main/java/com/academic"];
    B --> C["config - 配置模块"];
    B --> D["controller - API控制器"];
    B --> E["service - 业务服务"];
    B --> F["mapper - 数据访问"];
    B --> G["entity - 实体模型"];
    B --> H["dto - 数据传输对象"];
    B --> I["common - 通用组件"];
    B --> J["utils - 工具类"];

    click C "#src/main/java/com/academic/config" "查看配置模块"
    click D "#src/main/java/com/academic/controller" "查看控制器模块"
    click E "#src/main/java/com/academic/service" "查看服务模块"
    click F "#src/main/java/com/academic/mapper" "查看数据访问模块"
    click G "#src/main/java/com/academic/entity" "查看实体模块"
```

## 模块索引

| 模块路径 | 职责描述 | 关键文件 |
|---------|---------|---------|
| [config](src/main/java/com/academic/config/) | 系统配置类 | CorsConfig, MinioConfig, StaticResourceConfig, MyMetaObjectHandler |
| [controller](src/main/java/com/academic/controller/) | REST API 控制器 | AuthController, NewsController, MemberController, LeaderController |
| [service](src/main/java/com/academic/service/) | 业务逻辑服务 | AuthService, MemberService, NewsService, TranslationService |
| [mapper](src/main/java/com/academic/mapper/) | 数据访问接口 | MemberMapper, NewsMapper, LeaderInfoMapper |
| [entity](src/main/java/com/academic/entity/) | 数据库实体模型 | Member, News, LeaderInfo, BaseEntity |
| [dto](src/main/java/com/academic/dto/) | 数据传输对象 | LoginRequest, LoginResponse |
| [common](src/main/java/com/academic/common/) | 通用组件 | Result, JwtUtil |
| [utils](src/main/java/com/academic/utils/) | 工具类 | MinioUtil, FileDeleteUtil |

## 核心业务模块

### 1. 认证与授权模块
- **路径**: `controller/AuthController`, `service/AuthService`
- **功能**: 管理员登录、JWT 令牌生成与验证
- **API**: `/api/auth/login`, `/api/auth/validate`, `/api/auth/current-user`

### 2. 成员管理模块
- **路径**: `controller/MemberController`, `service/MemberService`
- **功能**: 团队成员的增删改查、按角色查询、毕业状态管理
- **API**: `/api/members/*`
- **特性**: 支持成员角色分类、指导教师/研究生筛选

### 3. 新闻管理模块
- **路径**: `controller/NewsController`, `service/NewsService`
- **功能**: 新闻发布、分类查询、年份筛选、重要新闻标记
- **API**: `/api/news/*`
- **特性**: 分页查询、前台/后台分离接口

### 4. 负责人信息模块
- **路径**: `controller/LeaderController`, `service/LeaderInfoService`
- **功能**: 负责人基本信息、教育经历、工作经历管理
- **API**: `/api/leader/*`
- **特性**: 支持富文本简介、团队描述、头像管理

### 5. 文件存储模块
- **路径**: `controller/FileController`, `utils/MinioUtil`
- **功能**: 文件上传、图片管理、MinIO 对象存储集成
- **API**: `/api/files/upload`, `/api/files/delete`
- **特性**: 自动文件清理、日期目录组织

### 6. 翻译服务模块
- **路径**: `controller/TranslationController`, `service/TranslationService`
- **功能**: 中英文互译、HTML 内容翻译、批量翻译
- **API**: `/api/translate/*`
- **集成**: 腾讯云翻译 API

### 7. 其他业务模块
- **论文管理** (`controller/PaperController`)
- **项目管理** (`controller/ProjectController`)
- **专利管理** (`controller/PatentController`)
- **荣誉管理** (`controller/HonorController`)
- **合作伙伴** (`controller/PartnerController`)
- **招聘信息** (`controller/RecruitmentController`)
- **轮播图** (`controller/SlideshowController`)
- **图片库** (`controller/GalleryCategoryController`, `controller/GalleryImageController`)
- **研究方向** (`controller/ResearchDirectionController`)
- **专业技能** (`controller/ExpertiseController`)
- **成员角色** (`controller/MemberRoleController`)

## 运行与开发

### 环境要求
- JDK 17+
- Maven 3.6+
- MySQL 8.0+
- MinIO Server (可选)

### 配置文件
- **主配置**: `src/main/resources/application.yml`
- **端口**: 8896
- **上下文路径**: `/api`

### 快速启动
```bash
# 1. 配置数据库
mysql -u root -p < database.sql

# 2. 修改配置文件
# 编辑 src/main/resources/application.yml
# 配置数据库连接、MinIO、腾讯云翻译 API

# 3. 编译运行
mvn clean install
mvn spring-boot:run

# 4. 访问服务
# API 地址: http://localhost:8896/api
# 默认账号: admin / admin123
```

### 开发模式
```bash
# 使用 Spring Boot DevTools 实现热重载
mvn spring-boot:run -Dspring-boot.run.fork=false
```

## 测试策略

### 测试文件位置
- **测试目录**: `src/test/java/com/academic/`
- **现有测试**: `PasswordGenerator.java` (密码生成工具)

### 测试覆盖
- ⚠️ **当前测试覆盖率较低**
- 建议补充单元测试：Service 层业务逻辑测试
- 建议补充集成测试：Controller 层 API 测试
- 建议添加数据库迁移测试

## 编码规范

### Java 代码规范
1. **注释规范**：所有类必须包含 `@author` 和 `@Date` 注释
   ```java
   /**
    * 成员服务层
    *
    * @author ZhaoFeifan
    * @Date 2026/02/08
    */
   ```

2. **命名规范**：
   - 类名：大驼峰 (PascalCase)
   - 方法名：小驼峰 (camelCase)
   - 常量：全大写下划线分隔 (UPPER_SNAKE_CASE)

3. **分层原则**：
   - Controller：处理 HTTP 请求/响应，不包含业务逻辑
   - Service：封装业务逻辑，可复用
   - Mapper：仅处理数据访问

4. **异常处理**：
   - 使用 try-catch 捕获异常
   - 返回统一的 `Result` 对象
   - 记录错误日志

### API 设计规范
1. **RESTful 风格**
   - GET: 查询资源
   - POST: 创建资源
   - PUT: 更新资源
   - DELETE: 删除资源

2. **统一响应格式**
   ```json
   {
     "code": 200,
     "message": "操作成功",
     "data": {},
     "timestamp": 1234567890
   }
   ```

3. **路由命名**
   - 使用复数形式：`/api/members`
   - 层级关系：`/api/members/{id}/papers`

## AI 使用指引

### 适合 AI 辅助的任务
1. ✅ **代码审查**：检查代码规范、潜在 Bug
2. ✅ **文档生成**：生成 API 文档、数据库字典
3. ✅ **测试编写**：生成单元测试、集成测试代码
4. ✅ **重构建议**：代码优化、性能改进建议
5. ✅ **问题排查**：错误日志分析、异常诊断

### 项目上下文要点
- 项目使用 **MyBatis-Plus** 简化数据访问
- 实体类继承 `BaseEntity` 自动管理 `createdAt` 和 `updatedAt`
- 所有接口返回统一的 `Result<T>` 格式
- MinIO 文件路径需要配合 `FileDeleteUtil` 清理
- 成员模块需要关联 `MemberRole` 表获取角色名称

### 常见开发任务
1. **新增实体**
   - 创建 `Entity` 类继承 `BaseEntity`
   - 创建 `Mapper` 接口继承 `BaseMapper`
   - 创建 `Service` 类封装业务逻辑
   - 创建 `Controller` 暴露 API

2. **新增 API 接口**
   - 在对应的 Controller 中添加方法
   - 使用 `@GetMapping`/`@PostMapping` 等注解
   - 返回 `Result<T>` 类型
   - 添加异常处理和日志记录

3. **文件上传处理**
   - 使用 `MinioUtil` 上传文件
   - 保存文件路径到数据库
   - 删除时调用 `FileDeleteUtil` 清理

## 数据库设计

### 核心表结构
- `admin` - 管理员表
- `members` - 成员表
- `member_roles` - 成员角色表
- `leader_info` - 负责人信息表
- `leader_education` - 负责人教育经历表
- `leader_work_experience` - 负责人工作经历表
- `news` - 新闻表
- `papers` - 论文表
- `projects` - 项目表
- `patents` - 专利表
- `honors` - 荣誉表
- `partners` - 合作伙伴表
- `recruitment` - 招聘信息表
- `slideshows` - 轮播图表
- `gallery_categories` - 图片分类表
- `gallery_images` - 图片表
- `research_directions` - 研究方向表
- `expertise` - 专业技能表

### 字符集配置
- 数据库字符集：utf8mb4
- 排序规则：utf8mb4_unicode_ci
- 支持 Emoji 和特殊字符存储

## 部署说明

### 生产环境配置
1. 修改 `application.yml` 中的数据库连接
2. 配置 MinIO 服务端点
3. 设置 JWT 密钥（生产环境务必更换）
4. 配置腾讯云翻译 API 密钥

### 构建部署
```bash
# 打包
mvn clean package -DskipTests

# 运行
java -jar target/academic-server-1.0.0.jar

# 或使用后台运行
nohup java -jar target/academic-server-1.0.0.jar > server.log 2>&1 &
```

## 变更记录 (Changelog)

### 2026-02-08
- 初始化项目文档体系
- 完成 CLAUDE.md 根文档创建
- 生成模块结构图和架构总览

### 近期功能更新
- ✅ 添加成员毕业状态管理
- ✅ 实现负责人信息管理（基本信息、教育经历、工作经历）
- ✅ 集成腾讯云翻译服务
- ✅ 优化文件删除逻辑
- ✅ 添加研究方向和专业技能管理
- ✅ 实现成员角色动态配置

---

**维护者**: Academic Team
**文档版本**: 1.0.0
**最后更新**: 2026-02-08 17:12:45
