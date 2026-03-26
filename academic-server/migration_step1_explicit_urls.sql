-- ============================================
-- 图片 URL 迁移脚本 - 显式 URL 字段
-- ============================================
-- 功能：将 /uploads/ 路径替换为完整 MinIO URL
-- 执行前请备份！
-- 日期：2026-03-26
-- ============================================

-- 设置 MinIO 服务器地址
SET @minio_endpoint = 'http://39.100.78.167:9000';
SET @minio_bucket = 'academic';

-- 1. 更新 gallery_images 表
UPDATE gallery_images
SET image_url = CONCAT(
    @minio_endpoint,
    '/',
    @minio_bucket,
    '/',
    REPLACE(image_url, '/uploads/', '')
)
WHERE image_url IS NOT NULL
  AND image_url LIKE '/uploads/%'
  AND image_url NOT LIKE 'http%';

-- 验证结果
SELECT
    'gallery_images' as table_name,
    COUNT(*) as updated_count,
    COUNT(CASE WHEN image_url LIKE 'http%' THEN 1 END) as verified_count
FROM gallery_images
WHERE image_url IS NOT NULL;

-- ============================================

-- 2. 更新 slideshow 表
UPDATE slideshow
SET image_url = CONCAT(
    @minio_endpoint,
    '/',
    @minio_bucket,
    '/',
    REPLACE(image_url, '/uploads/', '')
)
WHERE image_url IS NOT NULL
  AND image_url LIKE '/uploads/%'
  AND image_url NOT LIKE 'http%';

-- 验证结果
SELECT
    'slideshow' as table_name,
    COUNT(*) as updated_count,
    COUNT(CASE WHEN image_url LIKE 'http%' THEN 1 END) as verified_count
FROM slideshow
WHERE image_url IS NOT NULL;

-- ============================================

-- 3. 更新 leader_info 表 - avatar_url
UPDATE leader_info
SET avatar_url = CONCAT(
    @minio_endpoint,
    '/',
    @minio_bucket,
    '/',
    REPLACE(avatar_url, '/uploads/', '')
)
WHERE avatar_url IS NOT NULL
  AND avatar_url LIKE '/uploads/%'
  AND avatar_url NOT LIKE 'http%';

-- 验证结果
SELECT
    'leader_info.avatar_url' as table_name,
    COUNT(*) as updated_count,
    COUNT(CASE WHEN avatar_url LIKE 'http%' THEN 1 END) as verified_count
FROM leader_info
WHERE avatar_url IS NOT NULL;

-- ============================================

-- 4. 更新 members 表 - avatar_url
UPDATE members
SET avatar_url = CONCAT(
    @minio_endpoint,
    '/',
    @minio_bucket,
    '/',
    REPLACE(avatar_url, '/uploads/', '')
)
WHERE avatar_url IS NOT NULL
  AND avatar_url LIKE '/uploads/%'
  AND avatar_url NOT LIKE 'http%';

-- 验证结果
SELECT
    'members.avatar_url' as table_name,
    COUNT(*) as updated_count,
    COUNT(CASE WHEN avatar_url LIKE 'http%' THEN 1 END) as verified_count
FROM members
WHERE avatar_url IS NOT NULL;

-- ============================================

-- 5. 更新 papers 表 - pdf_url
UPDATE papers
SET pdf_url = CONCAT(
    @minio_endpoint,
    '/',
    @minio_bucket,
    '/',
    REPLACE(pdf_url, '/uploads/', '')
)
WHERE pdf_url IS NOT NULL
  AND pdf_url LIKE '/uploads/%'
  AND pdf_url NOT LIKE 'http%';

-- 验证结果
SELECT
    'papers.pdf_url' as table_name,
    COUNT(*) as updated_count,
    COUNT(CASE WHEN pdf_url LIKE 'http%' THEN 1 END) as verified_count
FROM papers
WHERE pdf_url IS NOT NULL;

-- ============================================

-- 6. 更新 research_journeys 表 - cover_image
UPDATE research_journeys
SET cover_image = CONCAT(
    @minio_endpoint,
    '/',
    @minio_bucket,
    '/',
    REPLACE(cover_image, '/uploads/', '')
)
WHERE cover_image IS NOT NULL
  AND cover_image LIKE '/uploads/%'
  AND cover_image NOT LIKE 'http%';

-- 验证结果
SELECT
    'research_journeys.cover_image' as table_name,
    COUNT(*) as updated_count,
    COUNT(CASE WHEN cover_image LIKE 'http%' THEN 1 END) as verified_count
FROM research_journeys
WHERE cover_image IS NOT NULL;

-- ============================================

-- 7. 更新 daily_moments 表 - image
UPDATE daily_moments
SET image = CONCAT(
    @minio_endpoint,
    '/',
    @minio_bucket,
    '/',
    REPLACE(image, '/uploads/', '')
)
WHERE image IS NOT NULL
  AND image LIKE '/uploads/%'
  AND image NOT LIKE 'http%';

-- 验证结果
SELECT
    'daily_moments.image' as table_name,
    COUNT(*) as updated_count,
    COUNT(CASE WHEN image LIKE 'http%' THEN 1 END) as verified_count
FROM daily_moments
WHERE image IS NOT NULL;

-- ============================================

-- 8. 更新 partners 表 - logo_url
UPDATE partners
SET logo_url = CONCAT(
    @minio_endpoint,
    '/',
    @minio_bucket,
    '/',
    REPLACE(logo_url, '/uploads/', '')
)
WHERE logo_url IS NOT NULL
  AND logo_url LIKE '/uploads/%'
  AND logo_url NOT LIKE 'http%';

-- 验证结果
SELECT
    'partners.logo_url' as table_name,
    COUNT(*) as updated_count,
    COUNT(CASE WHEN logo_url LIKE 'http%' THEN 1 END) as verified_count
FROM partners
WHERE logo_url IS NOT NULL;

-- ============================================

-- 总体验证
SELECT '✅ 显式 URL 字段更新完成（共8个表/字段）' as status;
