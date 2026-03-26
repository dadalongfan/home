# 数据库图片 URL 迁移说明

## 📋 概述

本次迁移将数据库中的图片 URL 从相对路径（`/uploads/...`）更新为完整的 MinIO URL（`http://39.100.78.167:9000/academic/...`）。

## 📁 文件清单

| 文件 | 说明 |
|-----|------|
| `migration_verify.sql` | **验证脚本** - 执行前后运行此脚本查看数据状态 |
| `migration_step1_explicit_urls.sql` | **步骤1** - 更新显式 URL 字段（8个表/字段） |
| `migration_step2_rich_text.sql` | **步骤2** - 更新富文本字段中的图片链接 |
| `migration_rollback.sql` | **回滚脚本** - 出错时还原数据 |

## 📊 覆盖的数据字段

### 显式 URL 字段 (8个)

| 表名 | 字段名 | 说明 |
|-----|--------|------|
| `gallery_images` | `image_url` | 图片库图片 URL |
| `slideshow` | `image_url` | 轮播图 URL |
| `leader_info` | `avatar_url` | 负责人头像 URL |
| `members` | `avatar_url` | 成员头像 URL |
| `papers` | `pdf_url` | 论文 PDF URL |
| `research_journeys` | `cover_image` | 研究征途封面图 URL |
| `daily_moments` | `image` | 研途趣事图片 URL |
| `partners` | `logo_url` | 合作伙伴 Logo URL |

### 富文本字段 (3个)

| 表名 | 字段名 | 说明 |
|-----|--------|------|
| `leader_info` | `introduction` | 负责人简介（富文本） |
| `leader_info` | `team_introduction` | 团队简介（富文本） |
| `research_journeys` | `content` | 研究征途内容（富文本） |

## 🔄 执行步骤

### 1. 备份数据库（必须！）

```bash
# Windows (PowerShell)
$date = Get-Date -Format "yyyyMMdd_HHmmss"
mysqldump -u root -p academic > academic_backup_$date.sql

# 或只备份相关表
mysqldump -u root -p academic gallery_images slideshow leader_info members papers research_journeys daily_moments partners > academic_tables_backup_$date.sql
```

### 2. 执行验证脚本（查看当前状态）

```bash
mysql -u root -p academic < migration_verify.sql
```

### 3. 执行步骤1：显式 URL 字段

```bash
mysql -u root -p academic < migration_step1_explicit_urls.sql
```

### 4. 再次执行验证脚本（检查步骤1结果）

```bash
mysql -u root -p academic < migration_verify.sql
```

### 5. 执行步骤2：富文本字段

```bash
mysql -u root -p academic < migration_step2_rich_text.sql
```

### 6. 最终验证

```bash
mysql -u root -p academic < migration_verify.sql
```

## ⚠️ 注意事项

1. **必须先备份数据库**
2. **分步执行** - 每步执行后都要验证
3. **确认 MinIO 已配置为公开访问**
4. **建议在测试环境先执行**

## 🔙 回滚方法

如果出现问题，执行回滚脚本：

```bash
mysql -u root -p academic < migration_rollback.sql
```

然后恢复数据库备份：

```bash
mysql -u root -p academic < academic_backup_xxx.sql
```

## 📊 预期结果

执行完成后，验证脚本应该显示：
- `old_path_count` = 0
- `new_url_count` = 总记录数
