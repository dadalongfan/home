[根目录](../../../../../CLAUDE.md) > [src/main/java/com/academic](..) > **mapper**

# Mapper 模块 - 数据访问层

> 最后更新：2026-02-08

## 模块职责

Mapper 模块负责数据库的 CRUD 操作，使用 MyBatis-Plus 简化数据访问。每个 Mapper 接口对应一个数据库表，继承 `BaseMapper<Entity>` 获得基础的增删改查方法。

## 模块结构

```
mapper/
├── AdminMapper.java                    # 管理员 Mapper
├── MemberMapper.java                   # 成员 Mapper
├── MemberRoleMapper.java               # 成员角色 Mapper
├── LeaderInfoMapper.java               # 负责人信息 Mapper
├── LeaderEducationMapper.java          # 负责人教育经历 Mapper
├── LeaderWorkExperienceMapper.java     # 负责人工作经历 Mapper
├── NewsMapper.java                     # 新闻 Mapper
├── PaperMapper.java                    # 论文 Mapper
├── ProjectMapper.java                  # 项目 Mapper
├── PatentMapper.java                   # 专利 Mapper
├── HonorMapper.java                    # 荣誉 Mapper
├── PartnerMapper.java                  # 合作伙伴 Mapper
├── RecruitmentMapper.java              # 招聘信息 Mapper
├── SlideshowMapper.java                # 轮播图 Mapper
├── GalleryCategoryMapper.java          # 图片分类 Mapper
├── GalleryImageMapper.java             # 图片 Mapper
├── AchievementMapper.java              # 成就 Mapper
├── ExpertiseMapper.java                # 专业技能 Mapper
├── MemberRoleMapper.java               # 成员角色 Mapper
└── ResearchDirectionMapper.java        # 研究方向 Mapper
```

## 统一规范

### 1. Mapper 接口定义
```java
@Mapper
public interface XxxMapper extends BaseMapper<Xxx> {
    // 继承 BaseMapper 后自动获得 CRUD 方法
    // 可以在此定义自定义查询方法
}
```

### 2. 注解说明
- `@Mapper` - 标记为 MyBatis Mapper 接口
- `@MapperScan("com.academic.mapper")` - 在主类中扫描 Mapper

## MyBatis-Plus BaseMapper 方法

### 查询方法
```java
// 根据 ID 查询
Entity selectById(Serializable id);

// 根据 ID 批量查询
List<Entity> selectBatchIds(Collection<? extends Serializable> idList);

// 查询所有
List<Entity> selectList(Wrapper<Entity> queryWrapper);

// 查询总数
Long selectCount(Wrapper<Entity> queryWrapper);

// 根据 Map 条件查询
List<Entity> selectByMap(Map<String, Object> map);

// 查询单个
Entity selectOne(Wrapper<Entity> queryWrapper);
```

### 插入方法
```java
// 插入单条
int insert(Entity entity);

// 插入批量（需要 IService）
boolean saveBatch(Collection<Entity> entityList);
```

### 更新方法
```java
// 根据 ID 更新
int updateById(Entity entity);

// 根据条件更新
int update(Entity entity, Wrapper<Entity> updateWrapper);

// 批量更新（需要 IService）
boolean updateBatchById(Collection<Entity> entityList);
```

### 删除方法
```java
// 根据 ID 删除
int deleteById(Serializable id);

// 根据 ID 批量删除
int deleteBatchIds(Collection<? extends Serializable> idList);

// 根据条件删除
int delete(Wrapper<Entity> queryWrapper);

// 根据 Map 删除
int deleteByMap(Map<String, Object> map);
```

## 核心 Mapper 详解

### 1. MemberMapper

**文件路径**: `MemberMapper.java`

**定义**:
```java
@Mapper
public interface MemberMapper extends BaseMapper<Member> {
    // 继承所有基础 CRUD 方法
}
```

**可用方法**:
- `selectList()` - 查询所有成员
- `selectById()` - 根据 ID 查询成员
- `selectList(wrapper)` - 条件查询成员
- `insert()` - 添加成员
- `updateById()` - 更新成员
- `deleteById()` - 删除成员

**使用示例**:
```java
@Autowired
private MemberMapper memberMapper;

// 查询所有启用成员
LambdaQueryWrapper<Member> wrapper = new LambdaQueryWrapper<>();
wrapper.eq(Member::getStatus, 1);
List<Member> members = memberMapper.selectList(wrapper);

// 根据 ID 查询
Member member = memberMapper.selectById(1);

// 添加成员
memberMapper.insert(member);

// 更新成员
memberMapper.updateById(member);

// 删除成员
memberMapper.deleteById(1);
```

---

### 2. NewsMapper

**文件路径**: `NewsMapper.java`

**定义**:
```java
@Mapper
public interface NewsMapper extends BaseMapper<News> {
}
```

**分页查询**:
```java
@Autowired
private NewsMapper newsMapper;

// 分页查询
Page<News> page = new Page<>(1, 10);
LambdaQueryWrapper<News> wrapper = new LambdaQueryWrapper<>();
wrapper.eq(News::getCategory, "学术动态");
wrapper.orderByDesc(News::getCreatedAt);
IPage<News> result = newsMapper.selectPage(page, wrapper);
```

---

### 3. LeaderInfoMapper / LeaderEducationMapper / LeaderWorkExperienceMapper

**文件路径**:
- `LeaderInfoMapper.java`
- `LeaderEducationMapper.java`
- `LeaderWorkExperienceMapper.java`

**关联关系**:
- `leader_info` 是主表
- `leader_education` 和 `leader_work_experience` 是从表
- 通过 `leader_id` 关联

**查询示例**:
```java
// 查询负责人信息
List<LeaderInfo> leaders = leaderInfoMapper.selectList(null);
LeaderInfo leader = leaders.isEmpty() ? null : leaders.get(0);

// 查询教育经历
LambdaQueryWrapper<LeaderEducation> wrapper = new LambdaQueryWrapper<>();
wrapper.eq(LeaderEducation::getLeaderId, leader.getId());
List<LeaderEducation> education = leaderEducationMapper.selectList(wrapper);
```

---

## 自定义 SQL 查询

### 方式一：使用注解
```java
@Mapper
public interface MemberMapper extends BaseMapper<Member> {

    @Select("SELECT * FROM members WHERE status = 1 ORDER BY grade ASC")
    List<Member> selectActiveMembers();

    @Select("SELECT * FROM members WHERE role_id = #{roleId}")
    List<Member> selectByRoleId(@Param("roleId") Integer roleId);
}
```

### 方式二：使用 XML 映射文件
```xml
<!-- resources/mapper/MemberMapper.xml -->
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE mapper PUBLIC "-//mybatis.org//DTD Mapper 3.0//EN"
    "http://mybatis.org/dtd/mybatis-3-mapper.dtd">
<mapper namespace="com.academic.mapper.MemberMapper">

    <select id="selectActiveMembers" resultType="com.academic.entity.Member">
        SELECT * FROM members WHERE status = 1 ORDER BY grade ASC
    </select>

</mapper>
```

### 配置 XML 映射文件位置
```yaml
# application.yml
mybatis-plus:
  mapper-locations: classpath:mapper/*.xml
```

## 条件构造器使用

### LambdaQueryWrapper（推荐）
```java
LambdaQueryWrapper<Member> wrapper = new LambdaQueryWrapper<>();

// 等于
wrapper.eq(Member::getStatus, 1);

// 不等于
wrapper.ne(Member::getType, "deleted");

// 模糊查询
wrapper.like(Member::getName, "张");

// 左模糊
wrapper.likeLeft(Member::getEmail, "@qq.com");

// 右模糊
wrapper.likeRight(Member::getName, "李");

// IN 查询
wrapper.in(Member::getId, Arrays.asList(1, 2, 3));

> = Greater or Equal
wrapper.ge(Member::getGrade, 2020);

// <= Less or Equal
wrapper.le(Member::getGrade, 2024);

// BETWEEN
wrapper.between(Member::getCreatedAt, start, end);

// IS NULL
wrapper.isNull(Member::getPhone);

// IS NOT NULL
wrapper.isNotNull(Member::getEmail);

// 排序
wrapper.orderByAsc(Member::getGrade);
wrapper.orderByDesc(Member::getCreatedAt);

// 组合条件
wrapper.eq(Member::getStatus, 1)
       .like(Member::getName, keyword)
       .ge(Member::getGrade, 2020)
       .orderByDesc(Member::getCreatedAt);
```

### QueryWrapper
```java
QueryWrapper<Member> wrapper = new QueryWrapper<>();
wrapper.eq("status", 1);
wrapper.like("name", "张");
wrapper.orderByAsc("grade");
List<Member> members = memberMapper.selectList(wrapper);
```

## 批量操作

```java
// 批量插入
List<Member> members = Arrays.asList(member1, member2, member3);
for (Member member : members) {
    memberMapper.insert(member);
}

// 批量删除
memberMapper.deleteBatchIds(Arrays.asList(1, 2, 3));

// 批量更新
for (Member member : members) {
    memberMapper.updateById(member);
}
```

## 常见问题 (FAQ)

### Q1: 何时需要自定义 SQL？

- 复杂的多表关联查询
- 需要使用数据库特定函数
- 性能优化需要精细控制 SQL

### Q2: 如何处理一对多关系？

方式一：分别查询
```java
// 先查询主表
LeaderInfo leader = leaderInfoMapper.selectById(1);

// 再查询从表
LambdaQueryWrapper<LeaderEducation> wrapper = new LambdaQueryWrapper<>();
wrapper.eq(LeaderEducation::getLeaderId, leader.getId());
List<LeaderEducation> education = leaderEducationMapper.selectList(wrapper);
```

方式二：使用 MyBatis-Plus 的 `@TableField` 关联（需要配置）

### Q3: 如何实现分页？

```java
// 创建分页对象
Page<Member> page = new Page<>(current, size);

// 创建查询条件
LambdaQueryWrapper<Member> wrapper = new LambdaQueryWrapper<>();
wrapper.eq(Member::getStatus, 1);

// 执行分页查询
IPage<Member> result = memberMapper.selectPage(page, wrapper);

// 获取结果
List<Member> records = result.getRecords();
long total = result.getTotal();
```

## 相关文件清单

### 核心 Mapper
- `AdminMapper.java`
- `MemberMapper.java`
- `MemberRoleMapper.java`
- `LeaderInfoMapper.java`
- `LeaderEducationMapper.java`
- `LeaderWorkExperienceMapper.java`
- `NewsMapper.java`

### 业务 Mapper
- `PaperMapper.java`
- `ProjectMapper.java`
- `PatentMapper.java`
- `HonorMapper.java`
- `PartnerMapper.java`
- `RecruitmentMapper.java`
- `SlideshowMapper.java`
- `GalleryCategoryMapper.java`
- `GalleryImageMapper.java`
- `AchievementMapper.java`
- `ExpertiseMapper.java`
- `ResearchDirectionMapper.java`

## 变更记录 (Changelog)

### 2026-02-08
- 创建 Mapper 模块文档
- 整理所有 Mapper 接口列表
- 添加 MyBatis-Plus 使用说明和示例
