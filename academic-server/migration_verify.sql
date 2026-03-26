-- ============================================
-- 验证脚本 - 执行前后运行对比
-- ============================================
-- 日期：2026-03-26
-- ============================================

SELECT
    'gallery_images' as table_name,
    COUNT(*) as total_count,
    COUNT(CASE WHEN image_url LIKE '/uploads/%' THEN 1 END) as old_path_count,
    COUNT(CASE WHEN image_url LIKE 'http://39.100.78.167:9000/academic/%' THEN 1 END) as new_url_count
FROM gallery_images

UNION ALL

SELECT
    'slideshow' as table_name,
    COUNT(*) as total_count,
    COUNT(CASE WHEN image_url LIKE '/uploads/%' THEN 1 END) as old_path_count,
    COUNT(CASE WHEN image_url LIKE 'http://39.100.78.167:9000/academic/%' THEN 1 END) as new_url_count
FROM slideshow

UNION ALL

SELECT
    'leader_info.avatar_url' as table_name,
    COUNT(*) as total_count,
    COUNT(CASE WHEN avatar_url LIKE '/uploads/%' THEN 1 END) as old_path_count,
    COUNT(CASE WHEN avatar_url LIKE 'http://39.100.78.167:9000/academic/%' THEN 1 END) as new_url_count
FROM leader_info
WHERE avatar_url IS NOT NULL

UNION ALL

SELECT
    'members.avatar_url' as table_name,
    COUNT(*) as total_count,
    COUNT(CASE WHEN avatar_url LIKE '/uploads/%' THEN 1 END) as old_path_count,
    COUNT(CASE WHEN avatar_url LIKE 'http://39.100.78.167:9000/academic/%' THEN 1 END) as new_url_count
FROM members
WHERE avatar_url IS NOT NULL

UNION ALL

SELECT
    'papers.pdf_url' as table_name,
    COUNT(*) as total_count,
    COUNT(CASE WHEN pdf_url LIKE '/uploads/%' THEN 1 END) as old_path_count,
    COUNT(CASE WHEN pdf_url LIKE 'http://39.100.78.167:9000/academic/%' THEN 1 END) as new_url_count
FROM papers
WHERE pdf_url IS NOT NULL

UNION ALL

SELECT
    'research_journeys.cover_image' as table_name,
    COUNT(*) as total_count,
    COUNT(CASE WHEN cover_image LIKE '/uploads/%' THEN 1 END) as old_path_count,
    COUNT(CASE WHEN cover_image LIKE 'http://39.100.78.167:9000/academic/%' THEN 1 END) as new_url_count
FROM research_journeys
WHERE cover_image IS NOT NULL

UNION ALL

SELECT
    'daily_moments.image' as table_name,
    COUNT(*) as total_count,
    COUNT(CASE WHEN image LIKE '/uploads/%' THEN 1 END) as old_path_count,
    COUNT(CASE WHEN image LIKE 'http://39.100.78.167:9000/academic/%' THEN 1 END) as new_url_count
FROM daily_moments
WHERE image IS NOT NULL

UNION ALL

SELECT
    'partners.logo_url' as table_name,
    COUNT(*) as total_count,
    COUNT(CASE WHEN logo_url LIKE '/uploads/%' THEN 1 END) as old_path_count,
    COUNT(CASE WHEN logo_url LIKE 'http://39.100.78.167:9000/academic/%' THEN 1 END) as new_url_count
FROM partners
WHERE logo_url IS NOT NULL;
