[根目录](../../../../../CLAUDE.md) > [src/main/java/com/academic](..) > **service**

# Service 模块 - 业务逻辑层

> 最后更新：2026-02-08

## 模块职责

Service 模块封装系统的核心业务逻辑，提供可复用的业务方法。每个 Service 类对应一个业务领域，负责处理数据验证、业务规则、事务管理和与 Mapper 层的交互。

## 模块结构

```
service/
├── AuthService.java                      # 认证服务
├── AdminService.java                     # 管理员服务
├── MemberService.java                    # 成员服务
├── MemberRoleService.java                # 成员角色服务
├── LeaderInfoService.java                # 负责人信息服务
├── LeaderEducationService.java           # 负责人教育经历服务
├── LeaderWorkExperienceService.java      # 负责人工作经历服务
├── NewsService.java                      # 新闻服务
├── PaperService.java                     # 论文服务
├── ProjectService.java                   # 项目服务
├── PatentService.java                    # 专利服务
├── HonorService.java                     # 荣誉服务
├── PartnerService.java                   # 合作伙伴服务
├── RecruitmentService.java               # 招聘信息服务
├── SlideshowService.java                 # 轮播图服务
├── GalleryCategoryService.java           # 图片分类服务
├── GalleryImageService.java              # 图片服务
├── AchievementService.java               # 成就服务
├── TranslationService.java               # 翻译服务
├── ExpertiseService.java                 # 专业技能服务
└── ResearchDirectionService.java         # 研究方向服务

service/impl/                             # 实现类目录
├── LeaderInfoServiceImpl.java
├── LeaderEducationServiceImpl.java
└── LeaderWorkExperienceServiceImpl.java
```

## 统一规范

### 1. Service 类注解
```java
@Service
public class XxxService {
    @Autowired
    private XxxMapper xxxMapper;
}
```

### 2. 实现类注解
```java
@Service
public class XxxServiceImpl implements XxxService {
    @Autowired
    private XxxMapper xxxMapper;
}
```

### 3. 常用方法模式
```java
// 查询所有
public List<Entity> getAll() { }

// 根据ID查询
public Entity getById(Integer id) { }

// 添加
public boolean add(Entity entity) { }

// 更新
public boolean update(Entity entity) { }

// 删除
public boolean delete(Integer id) { }
```

## 核心 Service 详解

### 1. AuthService - 认证服务

**文件路径**: `AuthService.java`

**依赖**:
- `AdminService` - 管理员数据访问
- `JwtUtil` - JWT 令牌工具

**核心方法**:

| 方法 | 描述 | 返回值 |
|-----|------|-------|
| `login(LoginRequest)` | 管理员登录验证 | `LoginResponse` |
| `validateToken(String)` | 验证 Token 有效性 | `boolean` |
| `getUsernameFromToken(String)` | 从 Token 获取用户名 | `String` |

**登录流程**:
1. 根据用户名查询管理员
2. 验证密码（BCrypt 加密）
3. 生成 JWT Token
4. 返回登录响应

---

### 2. MemberService - 成员服务

**文件路径**: `MemberService.java`

**依赖**:
- `MemberMapper` - 成员数据访问
- `MemberRoleMapper` - 角色数据访问
- `FileDeleteUtil` - 文件删除工具

**核心方法**:

| 方法 | 描述 | 特性 |
|-----|------|------|
| `getAllMembers()` | 获取所有成员 | 自动填充角色名称 |
| `getMembersByRoleId(Integer)` | 按角色获取成员 | - |
| `getMemberById(Integer)` | 获取成员详情 | - |
| `addMember(Member)` | 添加成员 | - |
| `updateMember(Member)` | 更新成员 | 自动删除旧头像 |
| `deleteMember(Integer)` | 删除成员 | 自动删除头像文件 |
| `getSupervisors()` | 获取指导教师 | 按角色筛选 |
| `getFullTimeTeachers()` | 获取专任教师 | 按角色筛选 |
| `getCurrentGraduates()` | 获取在读研究生 | 过滤毕业状态 |
| `getGraduatedStudents()` | 获取毕业生 | - |
| `getMembersByRoleOrder()` | 按角色排序获取 | 复杂排序逻辑 |

**特性**:
- 自动填充成员的 `roleName` 字段
- 更新/删除时自动清理旧头像文件
- 支持按角色、毕业状态筛选
- 支持复杂排序（角色优先 + 年级次之）

---

### 3. LeaderInfoService - 负责人信息服务

**文件路径**: `LeaderInfoService.java`, `LeaderInfoServiceImpl.java`

**核心方法**:
- 继承 MyBatis-Plus 的 `IService<Entity>`
- 支持批量操作、条件查询等

---

### 4. NewsService - 新闻服务

**文件路径**: `NewsService.java`

**核心方法**:

| 方法 | 描述 | 返回值 |
|-----|------|-------|
| `getNewsPage(page, size, category, year)` | 分页查询新闻 | `IPage<News>` |
| `getAllNews()` | 获取所有新闻 | `List<News>` |
| `getNewsById(Integer)` | 获取新闻详情 | `News` |
| `addNews(News)` | 添加新闻 | `boolean` |
| `updateNews(News)` | 更新新闻 | `boolean` |
| `deleteNews(Integer)` | 删除新闻 | `boolean` |
| `getImportantNews()` | 获取重要新闻 | `List<News>` |
| `getNewsYears()` | 获取年份列表 | `List<Integer>` |

**特性**:
- 支持分页查询（前台使用）
- 支持按分类和年份筛选
- 支持重要新闻标记

---

### 5. TranslationService - 翻译服务

**文件路径**: `TranslationService.java`

**依赖**: 腾讯云翻译 SDK

**核心方法**:

| 方法 | 描述 | 参数 |
|-----|------|------|
| `translateText(text, source, target)` | 文本翻译 | 文本, 源语言, 目标语言 |
| `translateTextBatch(texts, source, target)` | 批量文本翻译 | 文本列表, 源语言, 目标语言 |

**支持语言**:
- `zh` - 中文
- `en` - 英文
- `ja` - 日文
- `ko` - 韩文
- 等（取决于腾讯云 API 支持）

---

### 6. 文件处理相关

各 Service 在处理图片/文件时的共同模式：

**上传**:
```java
String filePath = minioUtil.uploadImage(file);
entity.setImageUrl(filePath);
mapper.insert(entity);
```

**更新（删除旧文件）**:
```java
Entity old = mapper.selectById(id);
if (old != null && old.getImageUrl() != null) {
    if (!old.getImageUrl().equals(newImageUrl)) {
        fileDeleteUtil.deleteFileByUrl(old.getImageUrl());
    }
}
```

**删除**:
```java
Entity entity = mapper.selectById(id);
if (entity != null && entity.getImageUrl() != null) {
    fileDeleteUtil.deleteFileByUrl(entity.getImageUrl());
}
mapper.deleteById(id);
```

## 业务规则

### 1. 成员管理规则
- 只返回 `status = 1` 的启用成员
- 删除成员时需要同时删除头像文件
- 更新成员头像时需要先删除旧头像
- 角色名称需要从 `member_roles` 表关联查询

### 2. 新闻管理规则
- 分页查询用于前台展示
- 全量查询用于后台管理
- 重要新闻标记后可单独查询

### 3. 文件管理规则
- 所有文件上传使用 MinIO
- 文件路径按日期组织：`images/2024-01-01/xxx.jpg`
- 删除数据时需要同步删除文件
- 文件删除需要异常处理，失败不影响数据删除

### 4. 负责人信息规则
- 假设只有一个负责人
- 教育经历和工作经历是一对多关系
- 支持富文本内容

## MyBatis-Plus 使用

### 常用方法

```java
// 查询
List<Entity> list();                    // 查询所有
Entity getById(Serializable id);       // 根据 ID 查询
List<Entity> list(Wrapper<Entity>);    // 条件查询

// 新增
boolean save(Entity entity);            // 插入单条
boolean saveBatch(Collection<Entity>); // 批量插入

// 更新
boolean updateById(Entity entity);      // 根据 ID 更新
boolean update(Wrapper<Entity>);       // 条件更新

// 删除
boolean removeById(Serializable id);   // 根据 ID 删除
boolean remove(Wrapper<Entity>);       // 条件删除

// 分页
IPage<Entity> page(IPage<Entity>, Wrapper<Entity>);
```

### 条件构造器

```java
// Lambda 查询（推荐）
LambdaQueryWrapper<Entity> wrapper = new LambdaQueryWrapper<>();
wrapper.eq(Entity::getStatus, 1);           // 等于
wrapper.ne(Entity::getType, "deleted");     // 不等于
wrapper.like(Entity::getName, "keyword");   // 模糊查询
wrapper.in(Entity::getId, ids);             // IN 查询
wrapper.ge(Entity::getCreateTime, start);   // 大于等于
wrapper.orderByAsc(Entity::getSortOrder);   // 升序
wrapper.orderByDesc(Entity::getCreateTime); // 降序

List<Entity> list = mapper.selectList(wrapper);
```

## 事务管理

### 事务注解
```java
@Transactional(rollbackFor = Exception.class)
public void complexOperation() {
    // 多个数据库操作
    // 任何异常都会回滚
}
```

### 使用场景
- 涉及多个表的操作
- 需要保证数据一致性的操作
- 文件删除 + 数据删除

## 常见问题 (FAQ)

### Q1: 如何创建新的 Service？

1. 创建 Service 接口（可选，也可直接创建类）
2. 创建 Service 实现类，添加 `@Service` 注解
3. 注入对应的 Mapper
4. 实现业务方法
5. 在 Controller 中注入使用

### Q2: 如何处理文件上传和删除？

```java
@Autowired
private MinioUtil minioUtil;

@Autowired
private FileDeleteUtil fileDeleteUtil;

// 上传
String filePath = minioUtil.uploadImage(file);

// 删除
fileDeleteUtil.deleteFileByUrl(filePath);
```

### Q3: 如何实现关联查询？

方式一：使用 `@TableField(exist = false)` 虚拟字段
```java
// 在 Service 中手动填充
private void fillRoleName(Member member) {
    MemberRole role = roleMapper.selectById(member.getRoleId());
    member.setRoleName(role.getName());
}
```

方式二：使用 MyBatis-Plus 的 `@TableField` 映射
```java
// 需要自定义 SQL 查询
```

### Q4: 如何实现分页查询？

```java
public IPage<News> getNewsPage(int page, int pageSize, String category, Integer year) {
    Page<News> pageParam = new Page<>(page, pageSize);
    LambdaQueryWrapper<News> wrapper = new LambdaQueryWrapper<>();
    if (category != null) {
        wrapper.eq(News::getCategory, category);
    }
    if (year != null) {
        wrapper.eq(News::getYear, year);
    }
    wrapper.orderByDesc(News::getCreatedAt);
    return mapper.selectPage(pageParam, wrapper);
}
```

## 相关文件清单

### 核心服务
- `AuthService.java`
- `AdminService.java`
- `MemberService.java`
- `MemberRoleService.java`
- `NewsService.java`

### 负责人相关服务
- `LeaderInfoService.java`
- `LeaderEducationService.java`
- `LeaderWorkExperienceService.java`

### 服务实现类
- `service/impl/LeaderInfoServiceImpl.java`
- `service/impl/LeaderEducationServiceImpl.java`
- `service/impl/LeaderWorkExperienceServiceImpl.java`

### 业务服务
- `PaperService.java`
- `ProjectService.java`
- `PatentService.java`
- `HonorService.java`
- `PartnerService.java`
- `RecruitmentService.java`
- `SlideshowService.java`
- `GalleryCategoryService.java`
- `GalleryImageService.java`
- `AchievementService.java`
- `TranslationService.java`
- `ExpertiseService.java`
- `ResearchDirectionService.java`

## 变更记录 (Changelog)

### 2026-02-08
- 创建 Service 模块文档
- 整理核心服务类和方法列表
- 添加业务规则和 MyBatis-Plus 使用说明
