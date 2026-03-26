/*
 Navicat Premium Dump SQL

 Source Server         : zff
 Source Server Type    : MySQL
 Source Server Version : 80407 (8.4.7)
 Source Host           : 39.100.78.167:3306
 Source Schema         : academic

 Target Server Type    : MySQL
 Target Server Version : 80407 (8.4.7)
 File Encoding         : 65001

 Date: 26/03/2026 10:44:57
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for achievements
-- ----------------------------
DROP TABLE IF EXISTS `achievements`;
CREATE TABLE `achievements`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '成就ID',
  `title` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '成就标题',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '成就描述',
  `icon` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '?' COMMENT '图标（emoji）',
  `tags` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '标签（逗号分隔，如：中试验证,万吨级示范,产业化应用）',
  `sort_order` int NULL DEFAULT 0 COMMENT '排序顺序',
  `status` tinyint NULL DEFAULT 1 COMMENT '状态（0:禁用 1:启用）',
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '阶段成就表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of achievements
-- ----------------------------
INSERT INTO `achievements` VALUES (1, '钴基费托合成催化剂与反应器技术突破', '在钴基费托合成领域取得重大突破，开发了系列高性能钴基催化剂及新型反应器技术。相关成果已成功应用于中试装置及万吨级工程示范，实现了从实验室研究到工业化应用的技术跨越。该技术路线为煤制油产业的发展提供了重要支撑，具有良好的工业应用前景。', '🎯', '中试验证,万吨级示范,产业化应用', 1, 1, '2026-01-19 11:28:50', '2026-01-19 11:28:50');
INSERT INTO `achievements` VALUES (2, '分离工程与精馏技术创新', '针对复杂混合物分离难题，开发了系列新型精馏技术与分离工艺。在萃取精馏、分壁精馏塔设计等方面取得重要进展，提出了多项创新性工艺流程。相关技术在丙酮精制、碳酸二甲酯生产等工业过程中得到应用，为化工分离领域提供了高效解决方案。', '🔬', '工艺创新,节能降耗,工业应用', 2, 1, '2026-01-19 11:28:50', '2026-01-19 11:28:50');
INSERT INTO `achievements` VALUES (3, '化工过程模拟与优化平台建设', '建立了完善的化工过程模拟与优化平台，将计算机模拟与实验研究紧密结合。通过流程模拟、反应器设计优化、操作参数调控等手段，实现了化工过程的智能化设计与优化。该平台成功应用于多个工业项目的工艺开发与优化，显著提升了研发效率和工艺水平。', '⚙️', '数字化设计,智能优化,平台建设', 3, 1, '2026-01-19 11:28:50', '2026-01-19 11:28:50');
INSERT INTO `achievements` VALUES (4, '测试', '测试,测试,测试', '🔥', '测试', 0, 1, '2026-01-19 15:42:41', '2026-01-19 15:42:41');

-- ----------------------------
-- Table structure for admin
-- ----------------------------
DROP TABLE IF EXISTS `admin`;
CREATE TABLE `admin`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '管理员ID',
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '用户名',
  `password` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '密码（BCrypt加密）',
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `username`(`username` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '管理员表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of admin
-- ----------------------------
INSERT INTO `admin` VALUES (1, 'admin', '$2a$10$0hE/RUiez.bXmw1sGlFGOON.v3PO1DO8sMdoOvmazOKQFx/UyfyIm', '2026-01-19 11:28:50', '2026-01-19 11:28:50');

-- ----------------------------
-- Table structure for annual_events
-- ----------------------------
DROP TABLE IF EXISTS `annual_events`;
CREATE TABLE `annual_events`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '事件ID',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '事件内容（富文本）',
  `year` int NULL DEFAULT NULL COMMENT '所属年份（用于快速筛选和分组）',
  `status` tinyint NULL DEFAULT 1 COMMENT '状态（0:下架 1:上架）',
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_year`(`year` ASC) USING BTREE,
  INDEX `idx_status`(`status` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '年度大事件表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of annual_events
-- ----------------------------
INSERT INTO `annual_events` VALUES (1, '<p style=\"text-align: left;\">近日，美国University of Kentucky的WenPing MA教授和德国著名出版社Wiley-VCH邀请研究小组夏铭教授撰写绿色费托合成反应器一章。为此，夏铭牵头并联合中国科学院山西煤炭化学研究所李志凯研究员、Åbo Akademi University的ChengTian CUI教授共同编撰《Reactor Development: Optimizing Processes for Sustainable Fischer-Tropsch Synthesis》。</p><p style=\"text-align: left;\">该专著已历时一年多时间撰写、修改、内审与外审，评审专家高度肯定了章节内容，最近已近定稿。该专著章节的编著，标志着研究小组在费托合成领域尤其是催化反应工程与反应器方向的工作已受到国际同行的关注与认可，也为研究小组进一步深耕相关方向奠定坚实基础。</p>', 2026, 1, '2026-02-08 21:45:12', '2026-02-08 21:45:12');

-- ----------------------------
-- Table structure for daily_moments
-- ----------------------------
DROP TABLE IF EXISTS `daily_moments`;
CREATE TABLE `daily_moments`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '趣事ID',
  `title` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '标题',
  `image` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '图片URL',
  `status` tinyint NULL DEFAULT 1 COMMENT '状态（0:下架 1:上架）',
  `sort_order` int NULL DEFAULT 0 COMMENT '排序权重（数值越大越靠前）',
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_status`(`status` ASC) USING BTREE,
  INDEX `idx_sort_order`(`sort_order` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '研途趣事表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of daily_moments
-- ----------------------------
INSERT INTO `daily_moments` VALUES (4, 'Academic Tree', '/uploads/images/2026-03-23/5c264513-115b-451b-9b61-64322b93cc22.JPG', 1, 3, '2026-02-08 23:46:00', '2026-02-08 23:46:00');

-- ----------------------------
-- Table structure for expertise
-- ----------------------------
DROP TABLE IF EXISTS `expertise`;
CREATE TABLE `expertise`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '专业能力ID',
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '专业能力名称',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '专业能力描述',
  `sort_order` int NULL DEFAULT 0 COMMENT '排序顺序（越小越靠前）',
  `status` tinyint NULL DEFAULT 1 COMMENT '状态（0:隐藏 1:显示）',
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '专业能力表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of expertise
-- ----------------------------
INSERT INTO `expertise` VALUES (1, '节能精馏过程开发与中试验证能力', '承担完成：\n1、节能特殊精馏分离高纯碳酸二甲酯精馏模拟与实验、中试工艺包编制；\n2、高附加值芳香醛分离与精馏模拟与实验验证（中试前期）', 1, 1, '2026-02-06 16:03:34', '2026-02-06 16:03:34');
INSERT INTO `expertise` VALUES (2, '化工过程模拟、工艺比选与中试放大能力', '主导或参加：\n1、乙酸加氢制乙醇单管中试试验与20万吨乙醇合成工艺模拟、比选与开发\n2、脂交换合成碳酸二甲酯及节能特殊精馏制高纯酯模试试验、工艺模拟与放大比选\n3、……', 3, 1, '2026-03-23 09:58:07', '2026-03-23 09:58:07');
INSERT INTO `expertise` VALUES (3, '低碳高效反应器开发与模型化能力', '主导或参加：\n1、中国首套万吨级钴基固定床费托合成装置的开车、运行与优化以及标定（2014-2019）；\n2、单器5万吨/年钴基固定床费托合成反应器工艺设计、内审、外审与鉴定。', 2, 1, '2026-02-06 16:03:34', '2026-02-06 16:03:34');

-- ----------------------------
-- Table structure for gallery_categories
-- ----------------------------
DROP TABLE IF EXISTS `gallery_categories`;
CREATE TABLE `gallery_categories`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '分类ID',
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '分类名称',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '分类描述',
  `sort_order` int NULL DEFAULT 0 COMMENT '排序顺序',
  `status` tinyint NULL DEFAULT 1 COMMENT '状态（0:禁用 1:启用）',
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '相册分类表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of gallery_categories
-- ----------------------------
INSERT INTO `gallery_categories` VALUES (1, '学术会议', '参加国内外学术会议的照片', 3, 1, '2026-01-18 17:43:20', '2026-01-18 17:43:20');
INSERT INTO `gallery_categories` VALUES (2, '团队活动', '课题组日常活动照片', 2, 1, '2026-01-18 17:43:20', '2026-01-18 17:43:20');
INSERT INTO `gallery_categories` VALUES (3, '获奖荣誉', '团队获奖照片', 4, 1, '2026-01-18 17:43:20', '2026-01-18 17:43:20');
INSERT INTO `gallery_categories` VALUES (4, '毕业留念', '研究生毕业照片', 1, 1, '2026-01-18 17:43:20', '2026-01-18 17:43:20');

-- ----------------------------
-- Table structure for gallery_images
-- ----------------------------
DROP TABLE IF EXISTS `gallery_images`;
CREATE TABLE `gallery_images`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '图片ID',
  `category_id` int NULL DEFAULT NULL COMMENT '分类ID',
  `image_url` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '图片URL',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '图片描述',
  `upload_date` date NULL DEFAULT NULL COMMENT '上传日期',
  `status` tinyint NULL DEFAULT 1 COMMENT '状态（0:禁用 1:启用）',
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_gallery_category`(`category_id` ASC) USING BTREE,
  CONSTRAINT `gallery_images_ibfk_1` FOREIGN KEY (`category_id`) REFERENCES `gallery_categories` (`id`) ON DELETE SET NULL ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 27 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '相册图片表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of gallery_images
-- ----------------------------
INSERT INTO `gallery_images` VALUES (19, 4, '/uploads/images/2026-03-23/3a362eb3-0528-4ccc-b037-9f66738337d3.jpg', '2025年毕业', NULL, 1, '2026-02-02 18:13:48', '2026-02-02 18:13:48');
INSERT INTO `gallery_images` VALUES (21, 4, '/uploads/images/2026-03-23/ea2e2c8e-946d-46e9-bfd7-ba69e17733ec.jpg', '2025年毕业', '2025-06-30', 1, '2026-02-06 17:42:54', '2026-02-06 17:42:54');
INSERT INTO `gallery_images` VALUES (25, 4, '/uploads/images/2026-03-23/c052d773-5114-4ff4-a675-8704e4dd6a32.jpg', '2025年毕业', NULL, 1, '2026-02-02 18:13:48', '2026-02-02 18:13:48');
INSERT INTO `gallery_images` VALUES (26, 4, '/uploads/images/2026-03-23/fc74e22e-98ed-4942-973a-56663aeb03a6.jpg', '2025年毕业', NULL, 1, '2026-02-02 18:13:48', '2026-02-02 18:13:48');

-- ----------------------------
-- Table structure for honors
-- ----------------------------
DROP TABLE IF EXISTS `honors`;
CREATE TABLE `honors`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '奖励ID',
  `title` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '奖励名称',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '奖励描述',
  `award_date` date NULL DEFAULT NULL COMMENT '获奖日期',
  `award_level` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '奖励级别（国家级/省部级/校级）',
  `status` tinyint NULL DEFAULT 1 COMMENT '状态（0:禁用 1:启用）',
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '代表奖励表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of honors
-- ----------------------------
INSERT INTO `honors` VALUES (1, '\"中国颗粒学会－海岸鸿蒙\"优秀报告奖', '\n\n\n测试，测试，', NULL, '省部级', 1, '2026-01-19 16:00:03', '2026-01-19 16:00:03');

-- ----------------------------
-- Table structure for leader_education
-- ----------------------------
DROP TABLE IF EXISTS `leader_education`;
CREATE TABLE `leader_education`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '教育经历ID',
  `leader_id` int NOT NULL COMMENT '负责人ID',
  `degree` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '学位（学士、硕士、博士等）',
  `major` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '专业',
  `institution` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '学校/机构',
  `start_date` date NULL DEFAULT NULL COMMENT '开始日期',
  `end_date` date NULL DEFAULT NULL COMMENT '结束日期',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '描述',
  `sort_order` int NULL DEFAULT 0 COMMENT '排序顺序',
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `leader_id`(`leader_id` ASC) USING BTREE,
  CONSTRAINT `leader_education_ibfk_1` FOREIGN KEY (`leader_id`) REFERENCES `leader_info` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '负责人教育经历表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of leader_education
-- ----------------------------
INSERT INTO `leader_education` VALUES (1, 1, '工学学士', '化学工程与技术', '郑州大学', '2005-09-01', '2009-06-30', '制药工程，毕业论文课题：药物萘普生生产过程中有效成分回收', 0, '2026-01-19 21:21:06', '2026-01-19 21:21:06');
INSERT INTO `leader_education` VALUES (2, 1, '工学博士', '化学工程', '天津大学', '2009-09-01', '2019-06-30', '用于共沸物分离的节能隔壁塔设计与控制研究', 1, '2026-01-19 21:21:06', '2026-01-19 21:21:06');

-- ----------------------------
-- Table structure for leader_info
-- ----------------------------
DROP TABLE IF EXISTS `leader_info`;
CREATE TABLE `leader_info`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '负责人ID',
  `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '负责人姓名',
  `title` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '负责人职称',
  `institution` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '所属单位',
  `email` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '联系邮箱',
  `phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '联系电话',
  `address` varchar(300) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '地址',
  `postcode` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '邮编',
  `introduction` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '个人简介（富文本）',
  `team_introduction` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '团队简介（富文本）',
  `avatar_url` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '头像URL',
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '负责人信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of leader_info
-- ----------------------------
INSERT INTO `leader_info` VALUES (1, '夏铭', '副教授、硕士生导师', '南京工业大学化工学院、材料化学工程全国重点实验室', 'mxia@njtech.edu.cn', '18914497251', '江苏省南京市江北新区浦珠南路30号', '211816', '<p style=\"text-indent: 2em; text-align: start;\"><span style=\"color: rgb(0, 0, 0); font-size: 14px; font-family: 微软雅黑;\">夏铭，男，汉族，1987年6月出生，籍贯陕西汉中，现任南京工业大学化工学院副教授、硕士生导师，并为材料化学工程全国重点实验室成员。</span></p><p style=\"text-indent: 2em; text-align: start;\"><span style=\"color: rgb(0, 0, 0); font-size: 14px; font-family: 微软雅黑;\">2009年9月至2014年6月，在天津大学化学工程专业硕博连读，获工学博士学位。</span></p><p style=\"text-indent: 2em; text-align: start;\"><span style=\"color: rgb(0, 0, 0); font-size: 14px; font-family: 微软雅黑;\">2014年7月至2022年4月，任职于中国科学院山西煤炭化学研究所，历任助理研究员、副研究员，在煤间接液化-钴基费托合成工业化等领域主持催化反应工程与计算机模拟方向。</span></p><p style=\"text-indent: 2em; text-align: start;\"><span style=\"color: rgb(0, 0, 0); font-size: 14px; font-family: 微软雅黑;\">2022年调入南京工业大学化工学院，任副研究员、硕士生导师，主要研究方向为介质过程强化，涉及低碳反应工程与催化、节能分离工程、5-HMF合成与分离耦合研究与放大以及计算机模拟等。</span></p><p style=\"text-indent: 2em; text-align: start;\"><span style=\"color: rgb(0, 0, 0); font-size: 14px; font-family: 微软雅黑;\">迄今，在化学工程顶刊AIChE Journal等发表论文60余篇，总被引近2000次，获授权发明专利10余项，主持国家自然科学基金等科研项目近10项，参与中科院科技先导专项等10余项。主导多项合成或分离技术完成中试或工业示范运行，取得预期结果。</span></p><p style=\"text-indent: 2em; text-align: start;\"><span style=\"color: rgb(0, 0, 0); font-size: 14px; font-family: 微软雅黑;\"><strong>阶段进展：</strong></span><span style=\"color: rgb(0, 0, 0); font-size: 14px; font-family: 微软雅黑;\">以“顶天立地”思想为指导，瞄准“立地”项目的关键环节，发展了计算机辅助的催化反应工程与工艺研究方法，并应用于钴基费托合成工程放大，组织或参加中国首套万吨级钴基固定床费托合成制化学品装置的开车、运行与优化；并行开展了反应动力学、单颗粒与反应器传递强化研究，获得了与实验符合度高的动力学模型，定量描述了颗粒内传递对反应的影响，发展了多级孔颗粒传递强化策略，联合赛鼎公司缓解了钴基费托工业反应器传热受限问题，提升了结构式固定床反应器工艺，编制了10万吨/年钴基费托工艺包。同时，作为课题负责人主持开展甲烷氧化偶联合成乙烯模试工艺开发（模试中），主持完成CO2与环氧乙烷经EC合成碳酸二甲酯（DMC）和乙二醇（EG）产品项目的催化精馏及产品精制工段的工艺开发（中试前期）；作为核心骨干完成乙酸裂解合成丙酮联产异丙醇项目/乙酸加氢合成乙醇项目的中试试验及工艺包开发（年产5万吨丙酮/20万吨乙醇），完成生物质合成长链α－烯烃中试工艺包开发（中试前期）。</span></p><p style=\"text-indent: 2em; text-align: start;\"><span style=\"color: rgb(0, 0, 0); font-size: 14px; font-family: 微软雅黑;\"><strong>学术进展：</strong></span><span style=\"font-size: 14px; font-family: 微软雅黑;\">针对工业化项目的关键技术难题与工程科学问题，在化学工程领域顶刊</span><span style=\"font-size: 14px; font-family: 微软雅黑;\"><em><strong>AIChE J（化工权威, 1篇）</strong></em></span><span style=\"font-size: 14px; font-family: 微软雅黑;\">、</span><span style=\"font-size: 14px; font-family: 微软雅黑;\"><em><strong>I&amp;ECR（化工TOP，8篇）</strong></em></span><span style=\"font-size: 14px; font-family: 微软雅黑;\">、</span><span style=\"font-size: 14px; font-family: 微软雅黑;\"><em><strong>Chem Eng J（1篇）、Sep Purif Technol（3篇）和</strong></em></span><span style=\"font-size: 14px; font-family: 微软雅黑;\"><em>化工学报</em></span><span style=\"font-size: 14px; font-family: 微软雅黑;\">等发表研究论文/综述60余篇，累计被引用近2000次，其中，在反应工程方向的研究（钴基费托复合集总反应动力学模型、多级孔颗粒内传递强化等研究）被美国约翰霍普金斯大学Paulette Clancy、荷兰乌特勒支大学P. E. de Jongh、比利时根特大学Mark Saeys、意大利都灵理工大学Andrea Lanzini和中国科学院大化所丁云杰等知名学者直接正面引用，在分离工程方向的研究（隔壁萃取/共沸/反应精馏塔、非常规变压精馏的设计与控制）被挪威科技大学Skogestad S（挪威技术科学院院士），荷兰代尔夫特大学Kiss AA，台湾大学Chien IL、天津大学袁希钢及刘春江和中国石油大学（北京）刘植昌等著名学者反复正面引用。 &nbsp; &nbsp; &nbsp;在知识产权和对外交流方面，围绕钴基费托合成、甲醇/醋酸转化、甲烷催化转化等新技术反应器及工艺系统申请中国专利20项，其中10余项获授权；受邀在AIChE Annual Meeting、中国化学会年会、中国（青年）催化学术会议和中国颗粒学会年会等权威会议做邀请（口头）报告近10次。</span></p>', '<p style=\"text-indent: 2em;\"><span style=\"color: rgb(225, 60, 57); font-size: 14px; font-family: 微软雅黑;\">测试段落：</span></p><p style=\"text-indent: 2em;\"><span style=\"font-size: 14px; font-family: 微软雅黑;\">介质过程强化团队是一支深耕介质调控与工业过程增效领域的多学科创新科研团队，构建了“学术带头人引领、中青年骨干支撑、青年人才储备”的合理梯队。核心成员汇聚化工、材料、机械工程、控制科学与工程等领域资深研究员、高级工程师及青年骨干，多数成员拥有博士学位及10年以上产学研合作项目经验，兼具扎实的理论功底、前沿的科研视野与丰富的工程化落地能力，部分成员曾获行业专项奖励，为团队技术创新提供坚实支撑。</span></p><p style=\"text-indent: 2em;\"><span style=\"font-size: 14px; font-family: 微软雅黑;\">团队以“突破传统工艺瓶颈，赋能产业低碳高效发展”为核心使命，聚焦三大核心研究方向深耕细作：一是新型功能介质研发与定制化应用，涵盖离子液体、超临界流体、纳米催化介质及生物基绿色介质体系，可适配不同行业工艺需求；二是过程强化技术创新，主攻强化传热传质、反应-分离耦合集成、智能化工艺优化等关键技术，破解传统工艺效率低、能耗高的痛点；三是高效装备集成与产业化，开发适配新型工艺的模块化、智能化成套设备，打通技术从实验室到生产线的转化通道。</span></p><p style=\"text-indent: 2em;\"><span style=\"font-size: 14px; font-family: 微软雅黑;\">依托高校重点实验室、校企联合研发中心等优质平台，团队先后承担多项省部级重点项目、企业委托研发项目，攻克数十项行业共性与个性化技术难题，累计申请发明专利40余项，授权20余项，发表SCI/EI高水平学术论文60余篇。技术成果已成功落地应用于化工、新能源、生物医药、环保治理等多个领域，助力合作企业完成工艺升级改造，平均实现生产效率提升20%以上、能耗与污染物排放降低15%-25%，在提质增效的同时助力企业达成绿色生产目标，创造了显著的经济与社会效益。</span></p><p style=\"text-indent: 2em;\"><span style=\"font-size: 14px; font-family: 微软雅黑;\">未来，团队将持续深化产学研协同创新，聚焦行业需求迭代技术方案，同步加强青年人才培养与跨领域合作，推动更多前沿科研成果转化为实用技术，为我国工业高质量发展、“双碳”目标落地及产业转型升级提供核心技术支撑与全链条服务。</span></p><p style=\"text-indent: 2em;\"><br></p>', '/uploads/images/2026-03-23/3c5b5811-dca4-4187-b8c9-6aeb9534d275.jpg', '2026-01-19 21:21:06', '2026-03-25 10:30:12');

-- ----------------------------
-- Table structure for leader_work_experience
-- ----------------------------
DROP TABLE IF EXISTS `leader_work_experience`;
CREATE TABLE `leader_work_experience`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '工作经历ID',
  `leader_id` int NOT NULL COMMENT '负责人ID',
  `position` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '职位',
  `company` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '公司/机构',
  `start_date` date NULL DEFAULT NULL COMMENT '开始日期',
  `end_date` date NULL DEFAULT NULL COMMENT '结束日期',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '描述',
  `sort_order` int NULL DEFAULT 0 COMMENT '排序顺序',
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `leader_id`(`leader_id` ASC) USING BTREE,
  CONSTRAINT `leader_work_experience_ibfk_1` FOREIGN KEY (`leader_id`) REFERENCES `leader_info` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '负责人工作经历表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of leader_work_experience
-- ----------------------------
INSERT INTO `leader_work_experience` VALUES (1, 1, '副教授、硕士生导师', '南京工业大学化工学院', '2022-05-13', NULL, '任现职，在精细化学品、资源循环与三废治理领域从事介质过程强化的科研与教学工作', 0, '2026-01-19 21:21:06', '2026-01-19 21:21:06');
INSERT INTO `leader_work_experience` VALUES (2, 1, '化学理学博士后', '中国科学院山西煤炭化学研究所-泸天化（集团）有限公司', '2018-05-01', '2021-08-31', '化学博士后', 3, '2026-01-19 21:21:06', '2026-01-19 21:21:06');
INSERT INTO `leader_work_experience` VALUES (3, 1, '历任助理研究员、副研究员', '中国科学院山西煤炭化学研究所', '2014-07-01', '2022-04-30', '负责催化反应工程与计算机模拟方向', 2, '2026-01-25 23:35:50', '2026-01-25 23:35:50');

-- ----------------------------
-- Table structure for member_roles
-- ----------------------------
DROP TABLE IF EXISTS `member_roles`;
CREATE TABLE `member_roles`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '角色ID',
  `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '角色名称',
  `sort_order` int NULL DEFAULT 0 COMMENT '排序顺序（越小越靠前）',
  `is_visible` tinyint(1) NULL DEFAULT 1 COMMENT '是否显示',
  `status` tinyint NULL DEFAULT 1 COMMENT '状态（0:禁用 1:启用）',
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '成员角色表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of member_roles
-- ----------------------------
INSERT INTO `member_roles` VALUES (5, '教员', 1, 1, 1, '2026-02-06 14:32:00', '2026-03-23 10:11:49');
INSERT INTO `member_roles` VALUES (6, '学生', 2, 1, 1, '2026-02-06 14:32:07', '2026-02-06 14:32:07');
INSERT INTO `member_roles` VALUES (7, '毕业生', 3, 1, 1, '2026-02-06 14:32:15', '2026-02-06 14:32:15');
INSERT INTO `member_roles` VALUES (8, '团队风采', 4, 1, 1, '2026-02-06 14:32:23', '2026-02-06 14:32:23');

-- ----------------------------
-- Table structure for members
-- ----------------------------
DROP TABLE IF EXISTS `members`;
CREATE TABLE `members`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '成员ID',
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '姓名',
  `role_id` bigint NULL DEFAULT NULL COMMENT '角色',
  `avatar_url` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '头像URL',
  `email` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '邮箱',
  `phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '电话',
  `grade` int NULL DEFAULT NULL COMMENT '年级（研究生用）',
  `is_graduated` tinyint(1) NULL DEFAULT 0 COMMENT '是否毕业',
  `honors` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '荣誉标记',
  `bio` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '个人简介',
  `research_direction` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '研究方向',
  `status` tinyint NULL DEFAULT 1 COMMENT '状态（0:禁用 1:启用）',
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 17 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '成员表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of members
-- ----------------------------
INSERT INTO `members` VALUES (9, '游晨曦', 7, '/uploads/avatars/2026-02-06/f8a1cde2-337f-4234-81f4-0d769585a0ab.jpg', '', '测试2', 2022, 1, '国家奖学金（2024）', '', '节能分离过程', 1, '2026-02-06 14:33:20', '2026-02-06 14:33:20');
INSERT INTO `members` VALUES (10, '夏铭', 5, '/uploads/avatars/2026-03-23/aa7fc85f-a102-4e02-a27d-ef86135324ce.jpg', 'mxia@njtech.edu.cn', '', NULL, 0, '', '', '低碳反应工程、节能分离过程、介质过程强化', 1, '2026-02-06 14:48:43', '2026-02-06 14:48:43');
INSERT INTO `members` VALUES (11, '张阳光', 6, '/uploads/avatars/2026-02-06/9adfff04-d049-487f-a4bc-1b3458aa8be4.jpg', '', '', 2024, 0, '', '', '节能分离过程', 1, '2026-02-06 14:48:57', '2026-02-06 14:48:57');
INSERT INTO `members` VALUES (13, '王顺', 6, '/uploads/avatars/2026-02-06/b7d0937d-be60-4eee-a634-be8f95d98e50.jpg', '', '', 2024, 0, '', '', '土壤污染物高效净化', 1, '2026-02-06 14:49:59', '2026-02-06 14:49:59');
INSERT INTO `members` VALUES (14, '石慧', 5, '', 'shihui@njtech.edu.cn', '', NULL, 0, '江苏省“双创博士”', '', '理论催化、量子化学', 1, '2026-03-23 09:06:25', '2026-03-23 09:06:25');
INSERT INTO `members` VALUES (15, '高锟俣', 6, '', '', '', 2025, 0, '', '', '绿色环境催化', 1, '2026-03-23 21:49:50', '2026-03-23 21:49:50');
INSERT INTO `members` VALUES (16, '储金科', 6, '', '', '', 2025, 0, '', '', '化工系统工程', 1, '2026-03-23 21:49:50', '2026-03-23 21:49:50');

-- ----------------------------
-- Table structure for news
-- ----------------------------
DROP TABLE IF EXISTS `news`;
CREATE TABLE `news`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '新闻ID',
  `title` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '新闻标题',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '新闻内容（富文本）',
  `category` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '分类（团队建设/学术交流/科研成果等）',
  `is_important` tinyint(1) NULL DEFAULT 0 COMMENT '是否重要新闻',
  `publish_date` date NULL DEFAULT NULL COMMENT '发布日期',
  `status` tinyint NULL DEFAULT 1 COMMENT '状态（0:下架 1:上架）',
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 8 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '新闻表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of news
-- ----------------------------
INSERT INTO `news` VALUES (1, '我校3位教授荣获第十九届江苏省青年科技奖', '<p> &nbsp; &nbsp; &nbsp; &nbsp;1月13日，江苏省科协第十一次代表大会在宁召开，会上公布了第十九届江苏省青年科技奖获奖人员名单并予以表彰。我校朱晨杰、刘公平、陈永华三位教授（按姓氏笔画排序）成功入选，入选总数居全省并列第三、省属高校第一。其中，刘公平教授同时获“江苏省十大青年科技之星”称号并上台领奖。</p><p> &nbsp; &nbsp; &nbsp; &nbsp;据悉，本届共有60人入选江苏省青年科技奖，其中专设了10名“江苏省十大青年科技之星”、5名“江苏省青年女科学家”。江苏省青年科技奖每五年评选一次，获奖者均为江苏省青年科技工作者的优秀代表，在基础研究、工程技术、科技普及、成果转化、科技管理等方面取得显著成绩，为推进江苏省高质量发展和现代化建设做出了积极贡献。</p><p> &nbsp; &nbsp; &nbsp; &nbsp;此次获奖，既是对获奖者科研贡献与学术影响的充分肯定，也为学校科技创新与人才培养增添了新的荣誉。学校坚持为党育人、为国育才，将继续坚持“四个面向”营造潜心科研、勇攀高峰的创新氛围，支持广大青年科技工作者在服务国家战略和江苏高质量发展中作出新的贡献。</p>', '团队建设', 0, '2026-01-19', 1, '2026-01-19 15:20:06', '2026-01-19 15:20:06');
INSERT INTO `news` VALUES (2, '江苏省科协第十一次代表大会在宁召开', '<p> &nbsp; &nbsp; &nbsp; &nbsp;1月13日，江苏省科协第十一次代表大会在宁召开，会上公布了第十九届江苏省青年科技奖获奖人员名单并予以表彰。我校朱晨杰、刘公平、陈永华三位教授（按姓氏笔画排序）成功入选，入选总数居全省并列第三、省属高校第一。其中，刘公平教授同时获“江苏省十大青年科技之星”称号并上台领奖。</p><p> &nbsp; &nbsp; &nbsp; &nbsp;据悉，本届共有60人入选江苏省青年科技奖，其中专设了10名“江苏省十大青年科技之星”、5名“江苏省青年女科学家”。江苏省青年科技奖每五年评选一次，获奖者均为江苏省青年科技工作者的优秀代表，在基础研究、工程技术、科技普及、成果转化、科技管理等方面取得显著成绩，为推进江苏省高质量发展和现代化建设做出了积极贡献。</p><p> &nbsp; &nbsp; &nbsp; &nbsp;此次获奖，既是对获奖者科研贡献与学术影响的充分肯定，也为学校科技创新与人才培养增添了新的荣誉。学校坚持为党育人、为国育才，将继续坚持“四个面向”营造潜心科研、勇攀高峰的创新氛围，支持广大青年科技工作者在服务国家战略和江苏高质量发展中作出新的贡献。</p>', '学术交流', 0, '2026-02-08', 1, '2026-01-19 15:20:06', '2026-01-19 15:20:06');
INSERT INTO `news` VALUES (3, '化工研学社报道团队在碳酸二甲酯节能高纯分离方面的科研成果', '<li style=\"text-align: left;\"></li>', '科研成果', 0, '2026-02-10', 1, '2026-01-19 15:20:06', '2026-01-19 15:20:06');
INSERT INTO `news` VALUES (7, '团队与“碳强度夹点”著名化工系统工程专家Foo院士进行深入交流', '<p><br></p>', '学术交流', 0, '2025-12-10', 1, '2026-02-09 11:25:53', '2026-02-09 11:25:53');

-- ----------------------------
-- Table structure for papers
-- ----------------------------
DROP TABLE IF EXISTS `papers`;
CREATE TABLE `papers`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '论文ID',
  `title` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '论文标题',
  `authors` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '作者列表',
  `journal` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '期刊名称',
  `year` int NULL DEFAULT NULL COMMENT '发表年份',
  `volume` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '卷号',
  `issue` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '期号',
  `pages` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '页码',
  `doi` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT 'DOI',
  `pdf_url` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT 'PDF文件URL',
  `type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'journal' COMMENT '类型（journal:期刊论文 conference:会议论文）',
  `status` tinyint NULL DEFAULT 1 COMMENT '状态（0:禁用 1:启用）',
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '代表论文表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of papers
-- ----------------------------
INSERT INTO `papers` VALUES (3, '钴基费托合成复合集总宏观动力学模型及工业单管模拟', '夏铭*(通讯作者); 黄帅; 石慧; 牛丛丛; 李德宝; 乔旭', '化工学报', 2025, '', '', '', '', '/uploads/files/2026-03-23/ea2dc5e1-75da-4913-807b-c30e8226a3c2.pdf', 'journal', 1, '2026-01-28 15:12:35', '2026-01-28 15:12:35');

-- ----------------------------
-- Table structure for partners
-- ----------------------------
DROP TABLE IF EXISTS `partners`;
CREATE TABLE `partners`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '合作伙伴ID',
  `name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '合作单位名称',
  `logo_url` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT 'Logo URL',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '合作描述',
  `website` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '官网链接',
  `cooperation_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '合作类型',
  `status` tinyint NULL DEFAULT 1 COMMENT '状态（0:禁用 1:启用）',
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '合作伙伴表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of partners
-- ----------------------------
INSERT INTO `partners` VALUES (1, '山东能源集团有限公司', '/uploads/avatars/2026-03-23/2ae6a41e-f698-4703-bd55-4f3bbf7148c8.png', '', '', '企业', 1, '2026-01-19 15:13:19', '2026-01-19 15:13:19');

-- ----------------------------
-- Table structure for patents
-- ----------------------------
DROP TABLE IF EXISTS `patents`;
CREATE TABLE `patents`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '专利ID',
  `title` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '专利名称',
  `patent_number` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '专利号',
  `inventors` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '发明人',
  `patent_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '专利类型（发明/实用新型/外观设计）',
  `authorization_date` date NULL DEFAULT NULL COMMENT '授权日期',
  `application_date` date NULL DEFAULT NULL COMMENT '申请日期',
  `status` tinyint NULL DEFAULT 1 COMMENT '状态（0:禁用 1:启用）',
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `patent_number`(`patent_number` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '代表专利表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of patents
-- ----------------------------
INSERT INTO `patents` VALUES (1, '一种生产高纯碳酸二甲酯的催化萃取精馏的装置及方法', 'CN113480430A', '李德宝, 夏铭, 贾丽涛, 侯博, 高用祥, 陈从标, 郭荷芹', '', '2026-01-06', NULL, 1, '2026-01-19 15:59:14', '2026-01-19 15:59:14');

-- ----------------------------
-- Table structure for projects
-- ----------------------------
DROP TABLE IF EXISTS `projects`;
CREATE TABLE `projects`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '项目ID',
  `name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '项目名称',
  `type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '项目类型（国家级/省部级/部委级/横向）',
  `funding` decimal(12, 2) NULL DEFAULT NULL COMMENT '项目经费（万元）',
  `start_date` date NULL DEFAULT NULL COMMENT '开始日期',
  `end_date` date NULL DEFAULT NULL COMMENT '结束日期',
  `role` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '承担角色（主持/参与）',
  `project_number` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '项目编号',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '项目描述',
  `status` tinyint NULL DEFAULT 1 COMMENT '状态（0:禁用 1:启用）',
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 13 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '科研项目表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of projects
-- ----------------------------
INSERT INTO `projects` VALUES (1, '国家重点研发计划项目', '国家级', 580.00, '2020-01-01', '2024-12-31', '主持', '2020YFA0908900', '面向新一代煤制油工艺的钴基催化剂创制及反应器放大研究', 1, '2026-01-19 11:28:50', '2026-01-19 11:28:50');
INSERT INTO `projects` VALUES (2, '国家自然科学基金面上项目', '国家级', 65.00, '2021-01-01', '2024-12-31', '主持', '22078012', '费托合成钴基催化剂的晶面调控与性能强化研究', 1, '2026-01-19 11:28:50', '2026-01-19 11:28:50');
INSERT INTO `projects` VALUES (3, '中科院先导专项课题', '省部级', 320.00, '2019-06-01', '2023-12-31', '主持', 'XDA21020300', '煤间接液化关键催化剂及工艺优化', 1, '2026-01-19 11:28:50', '2026-01-19 11:28:50');
INSERT INTO `projects` VALUES (4, '山西省科技重大专项', '省部级', 150.00, '2020-03-01', '2023-12-31', '主持', '202005D121008', '钴基费托合成催化剂工业化制备技术研究', 1, '2026-01-19 11:28:50', '2026-01-19 11:28:50');
INSERT INTO `projects` VALUES (6, '国家自然科学基金青年基金', '国家级', 30.00, '2022-01-01', '2024-12-31', '主持', '22108014', '新型费托合成催化剂的设计与性能研究', 1, '2026-01-19 11:28:50', '2026-01-19 11:28:50');
INSERT INTO `projects` VALUES (11, '企业横向合作项目', '横向', 120.00, '2021-09-01', '2023-08-31', '主持', 'H20210905', '与山东能源集团合作的煤制油工艺优化项目', 1, '2026-01-19 11:28:58', '2026-01-19 11:28:58');

-- ----------------------------
-- Table structure for recruitment
-- ----------------------------
DROP TABLE IF EXISTS `recruitment`;
CREATE TABLE `recruitment`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '招聘信息ID',
  `category` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '信息类别（招生专业/课题组优势/招生要求/申请流程）',
  `title` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '标题',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '内容（富文本）',
  `sort_order` int NULL DEFAULT 0 COMMENT '排序顺序',
  `status` tinyint NULL DEFAULT 1 COMMENT '状态（0:禁用 1:启用）',
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 20 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '招聘信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of recruitment
-- ----------------------------
INSERT INTO `recruitment` VALUES (1, '招生专业', '材料与化工，专业硕士', '材料与化工专业硕士学位，主要为反应工程-反应器、动力学与催化，化工系统工程，节能分离工程，环境催化/精细化学品合成相关催化剂制备等方向的专业应用研究，学制3年。', 1, 1, '2026-01-19 13:30:40', '2026-01-19 13:30:40');
INSERT INTO `recruitment` VALUES (2, '招生专业', '化学工程与技术，学术硕士', '化学工程与技术学术硕士学位，主要为催化与反应过程，节能分离过程等方向的应用基础研究，学制3年。', 2, 1, '2026-01-19 13:30:40', '2026-01-19 13:30:40');
INSERT INTO `recruitment` VALUES (3, '课题组优势', '国家级科研平台', '课题组依托材料化学工程国家重点实验室，拥有先进的实验设备和研究条件，包括高通量筛选平台、原位表征装置等。', 4, 1, '2026-01-19 13:30:40', '2026-01-19 13:30:40');
INSERT INTO `recruitment` VALUES (4, '课题组优势', '丰硕的科研成果', '在化学工程领域顶刊AIChE Journal、Chemical Engineering Journal等发表论文60余篇，授权发明专利10余项，多项成果在中试及工业装置或工艺包中得到应用，并获得多项省部级奖励。', 2, 1, '2026-01-19 13:30:40', '2026-01-19 13:30:40');
INSERT INTO `recruitment` VALUES (5, '课题组优势', '丰富的项目资源', '主持国家自然科学基金及企业委托项目近10项，参与中科院科技先导专项等10余项，科研经费充足，研究方向聚焦“四个面向”，为学生提供良好的研究条件。', 3, 1, '2026-01-19 13:30:40', '2026-01-19 13:30:40');
INSERT INTO `recruitment` VALUES (6, '课题组优势', '优秀的导师团队', '指导研究生荣获国家奖学金、优秀毕业研究生，指导本科生获全国大学生化工设计竞赛国家级特等奖等荣誉；研究生所做工作发表论文署名一作，导师为通讯作者，近3年研究生每人发表1篇SCI论文（二区），多名学生提前达到毕业要求；毕业生多数去高盈利上市公司或细分头部企业工作。', 1, 1, '2026-01-19 13:30:40', '2026-01-19 13:30:40');
INSERT INTO `recruitment` VALUES (7, '招生要求', '专业背景要求', '1、专业背景：化学工程与工艺、材料化学、应用化学、催化化学等相关专业背景，具有扎实的化工基础知识；\n2、科研能力：具备良好的科研素养和创新精神，有较强的实验动手能力和数据分析能力，能够独立开展科研工作。\n3、个人素养：工作踏实认真，有较强的团队合作意识，能够承受科研压力，具有良好的沟通表达能力。', 1, 1, '2026-01-19 13:30:40', '2026-01-19 13:30:40');
INSERT INTO `recruitment` VALUES (9, '招生要求', '英语能力要求', '英语四级及以上，具备良好的英文文献阅读和写作能力，能够用英语进行学术交流。', 3, 1, '2026-01-19 13:30:40', '2026-01-19 13:30:40');
INSERT INTO `recruitment` VALUES (11, '申请流程', '提交申请', '请将个人简历、成绩单、获奖证书等材料发送至指定邮箱，邮件标题请注明\"研究生申请-姓名-专业方向\"。\n联系人：夏老师\nEmail：mxia@njtech.edu.cn; sciengart@163.com\n', 1, 1, '2026-01-19 13:30:40', '2026-01-19 13:30:40');
INSERT INTO `recruitment` VALUES (12, '申请流程', '面试考核', '通过初筛后，我们将安排面试考核，内容包括专业知识测试、科研思路汇报和导师面谈交流。', 2, 1, '2026-01-19 13:30:40', '2026-01-19 13:30:40');
INSERT INTO `recruitment` VALUES (13, '申请流程', '确定意向', '双向选择达成共识后，我们将发放正式的录取通知书，确认入学事宜。', 3, 1, '2026-01-19 13:30:40', '2026-01-19 13:30:40');
INSERT INTO `recruitment` VALUES (14, '申请流程', '加入团队', '正式成为课题组成员，参与科研项目研究，享受相应的科研补助和学术支持。', 4, 1, '2026-01-19 13:30:40', '2026-01-19 13:30:40');

-- ----------------------------
-- Table structure for research_directions
-- ----------------------------
DROP TABLE IF EXISTS `research_directions`;
CREATE TABLE `research_directions`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '研究方向ID',
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '研究方向名称',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '研究方向描述',
  `sort_order` int NULL DEFAULT 0 COMMENT '排序顺序（越小越靠前）',
  `status` tinyint NULL DEFAULT 1 COMMENT '状态（0:隐藏 1:显示）',
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '研究方向表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of research_directions
-- ----------------------------
INSERT INTO `research_directions` VALUES (1, '节能化工过程', '1、精馏过程模拟及应用；\n2、烃/羧酸/醇/醛/酮/酯/水等共沸体系的高纯分离；\n3、同分异构体的精密分离。\n', 1, 1, '2026-02-06 15:54:28', '2026-02-06 15:54:28');
INSERT INTO `research_directions` VALUES (2, '低碳反应工程', '包含反应器、动力学与催化：\n1、反应器开发与模型化；\n2、催化反应动力学建模；\n3、催化剂单颗粒内传递强化。', 2, 1, '2026-02-06 15:54:28', '2026-02-06 15:54:28');

-- ----------------------------
-- Table structure for research_journeys
-- ----------------------------
DROP TABLE IF EXISTS `research_journeys`;
CREATE TABLE `research_journeys`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '征途ID',
  `title` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '标题',
  `cover_image` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '封面图片URL',
  `summary` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '摘要（列表页显示）',
  `content` mediumtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '内容（富文本HTML）',
  `status` tinyint NULL DEFAULT 1 COMMENT '状态（0:下架 1:上架）',
  `sort_order` int NULL DEFAULT 0 COMMENT '排序权重（数值越大越靠前）',
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_status`(`status` ASC) USING BTREE,
  INDEX `idx_sort_order`(`sort_order` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '研究征途表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of research_journeys
-- ----------------------------
INSERT INTO `research_journeys` VALUES (2, 'Academic Tree', '/uploads/images/2026-03-23/d72bb6fc-95b7-474d-adfa-5b49e0054f6e.JPG', '研究小组学术树', '<ol><li style=\"text-align: start;\"><span style=\"color: rgb(0, 0, 0); font-size: 12px; font-family: 仿宋;\">全球高校与学术组织联合发布</span><span style=\"color: rgb(0, 0, 0); font-size: 12px; font-family: 仿宋;\"><strong>AI 大模型科研伦理框架</strong></span><span style=\"color: rgb(0, 0, 0); font-size: 12px; font-family: 仿宋;\">，明确数据合规、成果透明、责任界定规则，规范 AI 在论文写作、实验模拟中的应用边界，推动智能科研有序</span></li><li style=\"text-align: start;\"><span style=\"color: rgb(0, 0, 0); font-size: 12px; font-family: 仿宋;\">多国团队联合验证</span><span style=\"color: rgb(0, 0, 0); font-size: 12px; font-family: 仿宋;\"><strong>常压室温超导新材料</strong></span><span style=\"color: rgb(0, 0, 0); font-size: 12px; font-family: 仿宋;\">，完成关键实验复现与参数标定，凝聚态物理取得里程碑突破，为能源传输、精密电子领域带来革命性应用可能。</span></li><li style=\"text-align: start;\"><span style=\"color: rgb(0, 0, 0); font-size: 12px; font-family: 仿宋;\">个性化碱基编辑疗法完成</span><span style=\"color: rgb(0, 0, 0); font-size: 12px; font-family: 仿宋;\"><strong>全球首例罕见病婴儿临床治疗</strong></span><span style=\"color: rgb(0, 0, 0); font-size: 12px; font-family: 仿宋;\">，FDA 批准扩大儿童罕见遗传代谢病临床试验，突破传统疗法局限，开启精准基因治疗新时代。</span></li><li style=\"text-align: start;\"><span style=\"color: rgb(0, 0, 0); font-size: 12px; font-family: 仿宋;\">中国 **“梦想号” 大洋钻探船开启首航 **，钻探深度达 11000 米，首次穿透洋壳采集地幔样本，助力破解地球构造演化、板块运动与深部生命科学谜题。</span></li><li style=\"text-align: start;\"><span style=\"color: rgb(0, 0, 0); font-size: 12px; font-family: 仿宋;\">欧洲核子中心</span><span style=\"color: rgb(0, 0, 0); font-size: 12px; font-family: 仿宋;\"><strong>大型强子对撞机（LHC）启动高亮度升级</strong></span><span style=\"color: rgb(0, 0, 0); font-size: 12px; font-family: 仿宋;\">，停机三年提升碰撞率 5-10 倍，2030 年投用后将加速粒子物理新粒子与新相互作用探索。</span></li><li style=\"text-align: start;\"><span style=\"color: rgb(0, 0, 0); font-size: 12px; font-family: 仿宋;\">欧空局发射 **“柏拉图” 系外行星探测器 **，监测 20 万颗恒星寻找宜居带类地行星；韦伯望远镜发现宜居行星大气含水，天体生物学研究获关键观测证据。</span></li><li style=\"text-align: start;\"><span style=\"color: rgb(0, 0, 0); font-size: 12px; font-family: 仿宋;\">中国</span><span style=\"color: rgb(0, 0, 0); font-size: 12px; font-family: 仿宋;\"><strong>EAST 人造太阳实现 “亿度千秒” 稳态运行</strong></span><span style=\"color: rgb(0, 0, 0); font-size: 12px; font-family: 仿宋;\">，创造可控核聚变新世界纪录，突破长脉冲高约束模技术，为聚变能源商用化奠定核心工程基础。</span></li><li style=\"text-align: start;\"><span style=\"color: rgb(0, 0, 0); font-size: 12px; font-family: 仿宋;\">全球学术联盟推出</span><span style=\"color: rgb(0, 0, 0); font-size: 12px; font-family: 仿宋;\"><strong>AI 查重 + 同行评审透明化体系</strong></span><span style=\"color: rgb(0, 0, 0); font-size: 12px; font-family: 仿宋;\">，建立跨机构科研诚信数据库，严打数据造假、图片篡改与论文工厂，全面净化学术生态。</span></li><li style=\"text-align: start;\"><span style=\"color: rgb(0, 0, 0); font-size: 12px; font-family: 仿宋;\">中科大团队实现</span><span style=\"color: rgb(0, 0, 0); font-size: 12px; font-family: 仿宋;\"><strong>百量子比特超导量子计算高精度运算</strong></span><span style=\"color: rgb(0, 0, 0); font-size: 12px; font-family: 仿宋;\">，突破量子纠错与规模化瓶颈，在材料模拟、密码破译领域完成实用化验证，量子科技再进阶。</span></li><li style=\"text-align: start;\"><span style=\"color: rgb(0, 0, 0); font-size: 12px; font-family: 仿宋;\"><strong>世界顶尖科学家峰会在迪拜举办</strong></span><span style=\"color: rgb(0, 0, 0); font-size: 12px; font-family: 仿宋;\">，70 余位诺奖、图灵奖得主聚焦基础科学与人类共同挑战，达成跨国科研协作共识，推动全球基础研究资源共享。</span></li><li style=\"text-align: start;\"><span style=\"color: rgb(0, 0, 0); font-size: 12px; font-family: 仿宋;\">要不要我帮你把这 10 条</span><span style=\"color: rgb(0, 0, 0); font-size: 12px; font-family: 仿宋;\"><strong>精简为 30 字版本</strong></span><span style=\"color: rgb(0, 0, 0); font-size: 12px; font-family: 仿宋;\">，或</span><span style=\"color: rgb(0, 0, 0); font-size: 12px; font-family: 仿宋;\"><strong>按学科分类整理成学术报告格</strong></span></li></ol>', 1, 0, '2026-02-08 23:53:10', '2026-02-08 23:53:10');

-- ----------------------------
-- Table structure for slideshow
-- ----------------------------
DROP TABLE IF EXISTS `slideshow`;
CREATE TABLE `slideshow`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '幻灯片ID',
  `image_url` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '图片URL',
  `title` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '标题',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '描述',
  `sort_order` int NULL DEFAULT 0 COMMENT '排序顺序',
  `status` tinyint NULL DEFAULT 1 COMMENT '状态（0:禁用 1:启用）',
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 23 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '首页幻灯片表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of slideshow
-- ----------------------------
INSERT INTO `slideshow` VALUES (17, '/uploads/images/2026-03-23/6731e0ed-d925-43ef-9cb0-bdeae4777239.JPG', '学术树', '', 1, 1, '2026-02-06 17:26:57', '2026-02-06 17:26:57');
INSERT INTO `slideshow` VALUES (18, '/uploads/images/2026-03-23/2c3362d5-3c5b-47f0-82f5-a0c535cbc664.png', '风景', '', 0, 1, '2026-03-23 17:11:28', '2026-03-23 17:11:28');
INSERT INTO `slideshow` VALUES (19, '/uploads/images/2026-03-23/9d086113-8515-444b-95c9-8f4c91e867b0.JPG', '研究方向', '', 2, 1, '2026-02-06 17:26:57', '2026-02-06 17:26:57');
INSERT INTO `slideshow` VALUES (20, '/uploads/images/2026-03-23/6045721e-6861-4511-b667-1defe6e534b0.JPG', '国际交流与合作', '', 6, 1, '2026-02-06 17:26:57', '2026-02-06 17:26:57');
INSERT INTO `slideshow` VALUES (21, '/uploads/images/2026-03-23/48ea8159-b7a5-4cde-bf93-e65edb45b13f.JPG', '节能精馏研究基础', '', 5, 1, '2026-02-06 17:26:57', '2026-02-06 17:26:57');
INSERT INTO `slideshow` VALUES (22, '/uploads/images/2026-03-23/1d494ba4-7180-4bd1-ade3-d556edab2034.JPG', '钴基费托合成工业化', '', 4, 1, '2026-02-06 17:26:57', '2026-02-06 17:26:57');

SET FOREIGN_KEY_CHECKS = 1;
