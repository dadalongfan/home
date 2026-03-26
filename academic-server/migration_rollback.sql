-- ============================================
-- 回滚脚本 - 将完整 URL 还原为相对路径
-- ============================================
-- 警告：仅在需要回滚时执行！
-- 日期：2026-03-26
-- ============================================

SET @minio_endpoint = 'http://39.100.78.167:9000';
SET @minio_bucket = 'academic';
SET @minio_full_path = CONCAT(@minio_endpoint, '/', @minio_bucket, '/');

-- 回滚显式 URL 字段
UPDATE gallery_images
SET image_url = CONCAT('/uploads/', SUBSTRING(image_url, LENGTH(@minio_full_path) + 1))
WHERE image_url LIKE CONCAT(@minio_endpoint, '/', @minio_bucket, '/%');

UPDATE slideshow
SET image_url = CONCAT('/uploads/', SUBSTRING(image_url, LENGTH(@minio_full_path) + 1))
WHERE image_url LIKE CONCAT(@minio_endpoint, '/', @minio_bucket, '/%');

UPDATE leader_info
SET avatar_url = CONCAT('/uploads/', SUBSTRING(avatar_url, LENGTH(@minio_full_path) + 1))
WHERE avatar_url LIKE CONCAT(@minio_endpoint, '/', @minio_bucket, '/%');

UPDATE members
SET avatar_url = CONCAT('/uploads/', SUBSTRING(avatar_url, LENGTH(@minio_full_path) + 1))
WHERE avatar_url LIKE CONCAT(@minio_endpoint, '/', @minio_bucket, '/%');

UPDATE papers
SET pdf_url = CONCAT('/uploads/', SUBSTRING(pdf_url, LENGTH(@minio_full_path) + 1))
WHERE pdf_url LIKE CONCAT(@minio_endpoint, '/', @minio_bucket, '/%');

UPDATE research_journeys
SET cover_image = CONCAT('/uploads/', SUBSTRING(cover_image, LENGTH(@minio_full_path) + 1))
WHERE cover_image LIKE CONCAT(@minio_endpoint, '/', @minio_bucket, '/%');

UPDATE daily_moments
SET image = CONCAT('/uploads/', SUBSTRING(image, LENGTH(@minio_full_path) + 1))
WHERE image LIKE CONCAT(@minio_endpoint, '/', @minio_bucket, '/%');

UPDATE partners
SET logo_url = CONCAT('/uploads/', SUBSTRING(logo_url, LENGTH(@minio_full_path) + 1))
WHERE logo_url LIKE CONCAT(@minio_endpoint, '/', @minio_bucket, '/%');

-- 回滚富文本字段
UPDATE leader_info
SET introduction = REPLACE(
    introduction,
    CONCAT('src="', @minio_endpoint, '/', @minio_bucket, '/'),
    'src="/uploads/'
);

UPDATE leader_info
SET team_introduction = REPLACE(
    team_introduction,
    CONCAT('src="', @minio_endpoint, '/', @minio_bucket, '/'),
    'src="/uploads/'
);

UPDATE research_journeys
SET content = REPLACE(
    content,
    CONCAT('src="', @minio_endpoint, '/', @minio_bucket, '/'),
    'src="/uploads/'
);

-- 验证回滚结果
SELECT '✅ 回滚完成' as status;
