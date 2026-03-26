-- ============================================
-- 图片 URL 迁移脚本 - 富文本字段
-- ============================================
-- 功能：替换富文本 HTML 中的 /uploads/ 图片路径
-- 警告：此脚本使用字符串替换，请谨慎执行！
-- 日期：2026-03-26
-- ============================================

-- 设置 MinIO 服务器地址
SET @minio_base_url = 'http://39.100.78.167:9000/academic/';
SET @old_pattern = '/uploads/';

-- 1. 更新 leader_info 表 - introduction
UPDATE leader_info
SET introduction = REPLACE(
    introduction,
    'src="/uploads/',
    CONCAT('src="', @minio_base_url)
)
WHERE introduction IS NOT NULL
  AND introduction LIKE '%src="/uploads/%';

-- 验证结果
SELECT
    'leader_info.introduction' as field_name,
    COUNT(*) as updated_count,
    SUM(CASE WHEN introduction LIKE '%src="http://39.100.78.167:9000/academic/%' THEN 1 ELSE 0 END) as verified_count
FROM leader_info
WHERE introduction IS NOT NULL
  AND introduction LIKE '%src=%';

-- ============================================

-- 2. 更新 leader_info 表 - team_introduction
UPDATE leader_info
SET team_introduction = REPLACE(
    team_introduction,
    'src="/uploads/',
    CONCAT('src="', @minio_base_url)
)
WHERE team_introduction IS NOT NULL
  AND team_introduction LIKE '%src="/uploads/%';

-- 验证结果
SELECT
    'leader_info.team_introduction' as field_name,
    COUNT(*) as updated_count,
    SUM(CASE WHEN team_introduction LIKE '%src="http://39.100.78.167:9000/academic/%' THEN 1 ELSE 0 END) as verified_count
FROM leader_info
WHERE team_introduction IS NOT NULL
  AND team_introduction LIKE '%src=%';

-- ============================================

-- 3. 更新 research_journeys 表 - content
UPDATE research_journeys
SET content = REPLACE(
    content,
    'src="/uploads/',
    CONCAT('src="', @minio_base_url)
)
WHERE content IS NOT NULL
  AND content LIKE '%src="/uploads/%';

-- 验证结果
SELECT
    'research_journeys.content' as field_name,
    COUNT(*) as updated_count,
    SUM(CASE WHEN content LIKE '%src="http://39.100.78.167:9000/academic/%' THEN 1 ELSE 0 END) as verified_count
FROM research_journeys
WHERE content IS NOT NULL
  AND content LIKE '%src=%';

-- ============================================

-- 总体验证
SELECT '✅ 富文本字段更新完成' as status;
