-- ============================================
-- 数据库修改脚本：添加成员详情页功能
-- 执行方式：在MySQL中执行此脚本
-- ============================================

USE academic;

-- --------------------------------------------
-- 1. 在 member_roles 表中添加是否可点击详情页的字段
-- --------------------------------------------
ALTER TABLE `member_roles`
ADD COLUMN `is_clickable` tinyint(1) NULL DEFAULT 0 COMMENT '是否可点击进入详情页（0:否 1:是）' AFTER `is_visible`;

-- --------------------------------------------
-- 2. 在 members 表中添加详细介绍字段（富文本）
-- --------------------------------------------
ALTER TABLE `members`
ADD COLUMN `detail_content` mediumtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '详细介绍（富文本HTML）' AFTER `research_direction`;

-- --------------------------------------------
-- 3. 在 members 表中添加入学年份、专业、毕业去向字段
-- --------------------------------------------
ALTER TABLE `members`
ADD COLUMN `enrollment_year` int NULL COMMENT '入学年份' AFTER `grade`,
ADD COLUMN `major` varchar(100) NULL COMMENT '专业' AFTER `enrollment_year`,
ADD COLUMN `destination` varchar(255) NULL COMMENT '毕业去向' AFTER `major`;

-- --------------------------------------------
-- 4. 删除 members 表中的 grade 字段
-- --------------------------------------------
ALTER TABLE `members`
DROP COLUMN `grade`;

-- --------------------------------------------
-- 5. 可选：设置某些角色默认可点击（例如：指导教师、专任教师）
-- --------------------------------------------
-- UPDATE `member_roles` SET `is_clickable` = 1 WHERE `name` IN ('指导教师', '专任教师', '教员');

-- --------------------------------------------
-- 5. 创建合作领域数据表
-- --------------------------------------------
CREATE TABLE IF NOT EXISTS `collaboration_areas` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `title` varchar(200) NOT NULL COMMENT '领域标题',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci COMMENT '领域描述',
  `icon` varchar(50) DEFAULT NULL COMMENT '图标（emoji或图标类名）',
  `sort_order` int DEFAULT '0' COMMENT '排序顺序',
  `is_visible` tinyint(1) DEFAULT '1' COMMENT '是否显示（0:隐藏 1:显示）',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_sort_order` (`sort_order`),
  KEY `idx_is_visible` (`is_visible`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='合作领域表';

-- --------------------------------------------
-- 6. 插入当前静态数据到合作领域表
-- --------------------------------------------
INSERT INTO `collaboration_areas` (`title`, `description`, `icon`, `sort_order`, `is_visible`) VALUES
('钴基费托合成', '开发高性能钴基催化剂及新型反应器技术，实现从实验室研究到工业化应用的技术跨越。', '🏭', 1, 1),
('分离工程与精馏技术', '针对复杂混合物分离难题，开发新型精馏技术与分离工艺。', '🔬', 2, 1),
('化工过程模拟与优化', '建立完善的化工过程模拟与优化平台，实现化工过程的智能化设计与优化。', '⚙️', 3, 1),
('催化反应工程', '在AIChE Journal、化工进展等期刊发表高水平论文，获授权发明专利。', '🔧', 4, 1);

-- --------------------------------------------
-- 7. 创建合作介绍数据表
-- --------------------------------------------
CREATE TABLE IF NOT EXISTS `partner_intro` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci COMMENT '合作介绍内容',
  `is_visible` tinyint(1) DEFAULT '1' COMMENT '是否显示（0:隐藏 1:显示）',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_is_visible` (`is_visible`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='合作介绍表';

-- --------------------------------------------
-- 8. 插入当前静态数据到合作介绍表
-- --------------------------------------------
INSERT INTO `partner_intro` (`content`, `is_visible`) VALUES
('与国内外知名高校、科研院所及企业建立了长期稳定的合作关系，共同开展前沿科学研究与技术开发。', 1);

-- --------------------------------------------
-- 验证修改结果
-- --------------------------------------------
DESCRIBE `member_roles`;
DESCRIBE `members`;
DESCRIBE `collaboration_areas`;
DESCRIBE `partner_intro`;
SELECT * FROM `collaboration_areas`;
SELECT * FROM `partner_intro`;
