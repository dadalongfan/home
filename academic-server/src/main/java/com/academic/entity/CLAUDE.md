[根目录](../../../../../CLAUDE.md) > [src/main/java/com/academic](..) > **entity**

# Entity 模块 - 数据实体模型

> 最后更新：2026-02-08

## 模块职责

Entity 模块定义了系统中所有数据库表对应的实体类，使用 MyBatis-Plus 注解映射数据库表结构。所有实体类继承 `BaseEntity` 基类，自动获得创建时间和更新时间字段。

## 模块结构

```
entity/
├── BaseEntity.java                 # 基础实体类（所有实体的父类）
├── Admin.java                      # 管理员实体
├── Member.java                     # 成员实体
├── MemberRole.java                 # 成员角色实体
├── LeaderInfo.java                 # 负责人信息实体
├── LeaderEducation.java            # 负责人教育经历实体
├── LeaderWorkExperience.java       # 负责人工作经历实体
├── News.java                       # 新闻实体
├── Paper.java                      # 论文实体
├── Project.java                    # 项目实体
├── Patent.java                     # 专利实体
├── Honor.java                      # 荣誉实体
├── Partner.java                    # 合作伙伴实体
├── Recruitment.java                # 招聘信息实体
├── Slideshow.java                  # 轮播图实体
├── GalleryCategory.java            # 图片分类实体
├── GalleryImage.java               # 图片实体
├── Achievement.java                # 成就实体
├── ResearchDirection.java          # 研究方向实体
└── Expertise.java                  # 专业技能实体
```

## 基础实体类

### BaseEntity

**文件路径**: `BaseEntity.java`

**字段**:
```java
@Data
public class BaseEntity implements Serializable {
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;      // 创建时间

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updatedAt;      // 更新时间
}
```

**特性**:
- 自动填充创建时间和更新时间
- 实现 `Serializable` 接口，支持序列化
- 所有业务实体应继承此类

---

## 核心实体详解

### 1. Member - 成员实体

**表名**: `members`

**字段说明**:
| 字段 | 类型 | 描述 | 备注 |
|-----|------|------|------|
| id | Integer | 成员ID | 主键，自增 |
| name | String | 姓名 | - |
| roleId | Integer | 角色ID | 关联 member_roles 表 |
| roleName | String | 角色名称 | 非数据库字段，用于前端展示 |
| avatarUrl | String | 头像URL | - |
| email | String | 邮箱 | - |
| phone | String | 电话 | - |
| grade | Integer | 年级 | - |
| isGraduated | Boolean | 是否毕业 | - |
| honors | String | 荣誉标记 | - |
| bio | String | 个人简介 | - |
| researchDirection | String | 研究方向 | - |
| status | Integer | 状态 | 0:禁用, 1:启用 |

**注解**:
```java
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("members")
public class Member extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Integer id;

    @TableField(exist = false)  // 非数据库字段
    private String roleName;
    // ...
}
```

---

### 2. LeaderInfo - 负责人信息实体

**表名**: `leader_info`

**字段说明**:
| 字段 | 类型 | 描述 |
|-----|------|------|
| id | Integer | 负责人ID |
| name | String | 负责人姓名 |
| title | String | 职称 |
| institution | String | 所属单位 |
| email | String | 联系邮箱 |
| phone | String | 联系电话 |
| introduction | String | 个人简介（富文本） |
| teamIntroduction | String | 团队简介（富文本） |
| avatarUrl | String | 头像URL |
| address | String | 地址 |
| postcode | String | 邮编 |

**关联表**:
- `leader_education` - 教育经历（一对多）
- `leader_work_experience` - 工作经历（一对多）

---

### 3. News - 新闻实体

**表名**: `news`

**字段说明**:
| 字段 | 类型 | 描述 |
|-----|------|------|
| id | Integer | 新闻ID |
| title | String | 标题 |
| content | String | 内容（富文本） |
| category | String | 分类 |
| year | Integer | 年份 |
| isImportant | Boolean | 是否重要新闻 |
| imageUrl | String | 配图URL |
| status | Integer | 状态 |

**索引建议**:
- `category` - 用于分类查询
- `year` - 用于年份筛选
- `is_important` - 用于重要新闻标记

---

### 4. MemberRole - 成员角色实体

**表名**: `member_roles`

**字段说明**:
| 字段 | 类型 | 描述 |
|-----|------|------|
| id | Integer | 角色ID |
| name | String | 角色名称（如：指导教师、研究生） |
| sortOrder | Integer | 排序顺序 |
| isVisible | Boolean | 是否在前台显示 |
| status | Integer | 状态 |

**预设角色**:
- 指导教师
- 专任教师
- 研究生
- 校友

---

### 5. Paper/Project/Patent/Honor - 成果类实体

**共同字段**:
| 字段 | 类型 | 描述 |
|-----|------|------|
| id | Integer | ID |
| title | String | 标题 |
| description | String | 描述 |
| year | Integer | 年份 |
| authors | String | 作者/参与者 |
| imageUrl | String | 配图URL |
| status | Integer | 状态 |

**特性**:
- 支持富文本描述
- 支持图片附件
- 按年份倒序排列

---

### 6. GalleryCategory/GalleryImage - 图片库实体

**GalleryCategory (图片分类)**:
| 字段 | 类型 | 描述 |
|-----|------|------|
| id | Integer | 分类ID |
| name | String | 分类名称 |
| description | String | 描述 |
| sortOrder | Integer | 排序 |
| status | Integer | 状态 |

**GalleryImage (图片)**:
| 字段 | 类型 | 描述 |
|-----|------|------|
| id | Integer | 图片ID |
| categoryId | Integer | 分类ID |
| title | String | 标题 |
| imageUrl | String | 图片URL |
| description | String | 描述 |
| sortOrder | Integer | 排序 |

---

### 7. ResearchDirection - 研究方向实体

**表名**: `research_directions`

**字段说明**:
| 字段 | 类型 | 描述 |
|-----|------|------|
| id | Integer | 方向ID |
| name | String | 研究方向名称 |
| description | String | 描述 |
| sortOrder | Integer | 排序 |

---

### 8. Expertise - 专业技能实体

**表名**: `expertise`

**字段说明**:
| 字段 | 类型 | 描述 |
|-----|------|------|
| id | Integer | 技能ID |
| name | String | 技能名称 |
| level | String | 熟练度（如：精通、熟练、了解） |
| category | String | 分类（如：编程语言、工具、理论） |

---

## 实体类注解说明

### MyBatis-Plus 常用注解

| 注解 | 描述 | 示例 |
|-----|------|------|
| `@TableName` | 指定表名 | `@TableName("members")` |
| `@TableId` | 指定主键 | `@TableId(type = IdType.AUTO)` |
| `@TableField` | 指定字段属性 | `@TableField(exist = false)` |
| `@TableField(fill = ...)` | 自动填充 | `@TableField(fill = FieldFill.INSERT)` |

### Lombok 注解

| 注解 | 描述 |
|-----|------|
| `@Data` | 自动生成 getter/setter、toString、equals、hashCode |
| `@EqualsAndHashCode(callSuper = true)` | 继承父类的 equals 和 hashCode |
| `@Slf4j` | 自动生成日志对象 |

## 实体关系图

```
BaseEntity (基础实体)
    ├── Admin (管理员)
    ├── Member (成员) ──┬──> MemberRole (角色)
    │                   └──> ResearchDirection (研究方向)
    ├── MemberRole (成员角色)
    ├── LeaderInfo (负责人) ──┬──> LeaderEducation (教育经历)
    │                         └──> LeaderWorkExperience (工作经历)
    ├── News (新闻)
    ├── Paper (论文)
    ├── Project (项目)
    ├── Patent (专利)
    ├── Honor (荣誉)
    ├── Partner (合作伙伴)
    ├── Recruitment (招聘信息)
    ├── Slideshow (轮播图)
    ├── GalleryCategory (图片分类) ──> GalleryImage (图片)
    ├── Achievement (成就)
    ├── ResearchDirection (研究方向)
    └── Expertise (专业技能)
```

## 字段类型映射

| Java 类型 | 数据库类型 | 示例 |
|----------|-----------|------|
| Integer | INT | id, status, sortOrder |
| String | VARCHAR | name, title, description |
| Boolean | TINYINT(1) | isGraduated, isVisible |
| LocalDateTime | DATETIME | createdAt, updatedAt |
| Text | TEXT | content, introduction (富文本) |

## 常见问题 (FAQ)

### Q1: 如何添加新实体？

1. 创建实体类继承 `BaseEntity`
2. 添加 `@TableName` 注解指定表名
3. 添加 `@TableId` 注解指定主键
4. 添加 `@Data` 和 `@EqualsAndHashCode(callSuper = true)` 注解
5. 定义字段和类型

### Q2: 如何处理非数据库字段？

使用 `@TableField(exist = false)` 注解：
```java
@TableField(exist = false)
private String roleName;  // 关联查询的虚拟字段
```

### Q3: 如何实现软删除？

在 `application.yml` 中配置：
```yaml
mybatis-plus:
  global-config:
    db-config:
      logic-delete-field: deleted
      logic-delete-value: 1
      logic-not-delete-value: 0
```

### Q4: 如何处理枚举类型？

```java
public enum MemberStatus {
    DISABLED(0), ENABLED(1);

    private final int value;
    // ...
}

// 在实体中使用
private Integer status;  // 存储为整数
```

## 相关文件清单

### 基础实体
- `BaseEntity.java`

### 核心业务实体
- `Admin.java`
- `Member.java`
- `MemberRole.java`
- `LeaderInfo.java`
- `LeaderEducation.java`
- `LeaderWorkExperience.java`
- `News.java`

### 成果类实体
- `Paper.java`
- `Project.java`
- `Patent.java`
- `Honor.java`
- `Achievement.java`

### 其他实体
- `Partner.java`
- `Recruitment.java`
- `Slideshow.java`
- `GalleryCategory.java`
- `GalleryImage.java`
- `ResearchDirection.java`
- `Expertise.java`

## 变更记录 (Changelog)

### 2026-02-08
- 创建 Entity 模块文档
- 整理所有实体类和字段说明
- 添加实体关系图和注解说明
