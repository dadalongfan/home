-- ============================================
-- Academic 学术主页管理系统 - 数据库初始化脚本
-- 数据库版本: MySQL 8.0+
-- 字符集: utf8mb4
-- ============================================

-- 创建数据库
CREATE DATABASE IF NOT EXISTS academic DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE academic;

-- ============================================
-- 1. 管理员表
-- ============================================
DROP TABLE IF EXISTS admin;
CREATE TABLE admin (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '管理员ID',
    username VARCHAR(50) UNIQUE NOT NULL COMMENT '用户名',
    password VARCHAR(255) NOT NULL COMMENT '密码（BCrypt加密）',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='管理员表';

-- 插入默认管理员（用户名: admin, 密码: admin123）
-- BCrypt加密后的admin123: $2a$10$0hE/RUiez.bXmw1sGlFGOON.v3PO1DO8sMdoOvmazOKQFx/UyfyIm
INSERT INTO admin (username, password) VALUES
('admin', '$2a$10$0hE/RUiez.bXmw1sGlFGOON.v3PO1DO8sMdoOvmazOKQFx/UyfyIm');

-- ============================================
-- 2. 幻灯片配置表
-- ============================================
DROP TABLE IF EXISTS slideshow;
CREATE TABLE slideshow (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '幻灯片ID',
    image_url VARCHAR(500) NOT NULL COMMENT '图片URL',
    title VARCHAR(200) COMMENT '标题',
    description TEXT COMMENT '描述',
    sort_order INT DEFAULT 0 COMMENT '排序顺序',
    status TINYINT DEFAULT 1 COMMENT '状态（0:禁用 1:启用）',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='首页幻灯片表';

-- ============================================
-- 3. 新闻表
-- ============================================
DROP TABLE IF EXISTS news;
CREATE TABLE news (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '新闻ID',
    title VARCHAR(200) NOT NULL COMMENT '新闻标题',
    content TEXT NOT NULL COMMENT '新闻内容（富文本）',
    category VARCHAR(50) COMMENT '分类（团队建设/学术交流/科研成果等）',
    is_important BOOLEAN DEFAULT FALSE COMMENT '是否重要新闻',
    publish_date DATE COMMENT '发布日期',
    status TINYINT DEFAULT 1 COMMENT '状态（0:下架 1:上架）',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='新闻表';

-- ============================================
-- 4. 成员角色表
-- ============================================
DROP TABLE IF EXISTS member_roles;
CREATE TABLE member_roles (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '角色ID',
    name VARCHAR(50) NOT NULL COMMENT '角色名称',
    sort_order INT DEFAULT 0 COMMENT '排序顺序（越小越靠前）',
    is_visible BOOLEAN DEFAULT TRUE COMMENT '是否显示',
    status TINYINT DEFAULT 1 COMMENT '状态（0:禁用 1:启用）',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='成员角色表';

-- 初始化默认角色
INSERT INTO member_roles (name, sort_order, is_visible, status) VALUES
('指导教师', 1, TRUE, 1),
('专任教师', 2, TRUE, 1),
('研究生', 3, TRUE, 1),
('校友', 4, TRUE, 1);

-- ============================================
-- 5. 成员表
-- ============================================
DROP TABLE IF EXISTS members;
CREATE TABLE members (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '成员ID',
    name VARCHAR(100) NOT NULL COMMENT '姓名',
    role_id INT COMMENT '角色ID，关联 member_roles 表',
    avatar_url VARCHAR(500) COMMENT '头像URL',
    email VARCHAR(100) COMMENT '邮箱',
    phone VARCHAR(20) COMMENT '电话',
    grade INT COMMENT '年级（研究生用）',
    is_graduated BOOLEAN DEFAULT FALSE COMMENT '是否毕业',
    honors TEXT COMMENT '荣誉标记',
    bio TEXT COMMENT '个人简介',
    research_direction VARCHAR(200) COMMENT '研究方向',
    status TINYINT DEFAULT 1 COMMENT '状态（0:禁用 1:启用）',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    FOREIGN KEY (role_id) REFERENCES member_roles(id) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='成员表';

-- ============================================
-- 5. 论文表
-- ============================================
DROP TABLE IF EXISTS papers;
CREATE TABLE papers (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '论文ID',
    title VARCHAR(500) NOT NULL COMMENT '论文标题',
    authors TEXT NOT NULL COMMENT '作者列表',
    journal VARCHAR(200) COMMENT '期刊名称',
    year INT COMMENT '发表年份',
    volume VARCHAR(50) COMMENT '卷号',
    issue VARCHAR(50) COMMENT '期号',
    pages VARCHAR(50) COMMENT '页码',
    doi VARCHAR(200) COMMENT 'DOI',
    pdf_url VARCHAR(500) COMMENT 'PDF文件URL',
    type VARCHAR(50) DEFAULT 'journal' COMMENT '类型（journal:期刊论文 conference:会议论文）',
    status TINYINT DEFAULT 1 COMMENT '状态（0:禁用 1:启用）',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='代表论文表';

-- ============================================
-- 6. 专利表
-- ============================================
DROP TABLE IF EXISTS patents;
CREATE TABLE patents (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '专利ID',
    title VARCHAR(500) NOT NULL COMMENT '专利名称',
    patent_number VARCHAR(100) UNIQUE COMMENT '专利号',
    inventors TEXT NOT NULL COMMENT '发明人',
    patent_type VARCHAR(50) COMMENT '专利类型（发明/实用新型/外观设计）',
    authorization_date DATE COMMENT '授权日期',
    application_date DATE COMMENT '申请日期',
    status TINYINT DEFAULT 1 COMMENT '状态（0:禁用 1:启用）',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='代表专利表';

-- ============================================
-- 7. 奖励表
-- ============================================
DROP TABLE IF EXISTS honors;
CREATE TABLE honors (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '奖励ID',
    title VARCHAR(200) NOT NULL COMMENT '奖励名称',
    description TEXT COMMENT '奖励描述',
    award_date DATE COMMENT '获奖日期',
    award_level VARCHAR(50) COMMENT '奖励级别（国家级/省部级/校级）',
    status TINYINT DEFAULT 1 COMMENT '状态（0:禁用 1:启用）',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='代表奖励表';

-- ============================================
-- 8. 阶段成就表
-- ============================================
DROP TABLE IF EXISTS achievements;
CREATE TABLE achievements (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '成就ID',
    title VARCHAR(200) NOT NULL COMMENT '成就标题',
    description TEXT NOT NULL COMMENT '成就描述',
    icon VARCHAR(50) DEFAULT '🎯' COMMENT '图标（emoji）',
    tags VARCHAR(500) COMMENT '标签（逗号分隔，如：中试验证,万吨级示范,产业化应用）',
    sort_order INT DEFAULT 0 COMMENT '排序顺序',
    status TINYINT DEFAULT 1 COMMENT '状态（0:禁用 1:启用）',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='阶段成就表';

-- 插入默认阶段成就数据
INSERT INTO achievements (title, description, icon, tags, sort_order) VALUES
('钴基费托合成催化剂与反应器技术突破',
'在钴基费托合成领域取得重大突破，开发了系列高性能钴基催化剂及新型反应器技术。相关成果已成功应用于中试装置及万吨级工程示范，实现了从实验室研究到工业化应用的技术跨越。该技术路线为煤制油产业的发展提供了重要支撑，具有良好的工业应用前景。',
'🎯', '中试验证,万吨级示范,产业化应用', 1),
('分离工程与精馏技术创新',
'针对复杂混合物分离难题，开发了系列新型精馏技术与分离工艺。在萃取精馏、分壁精馏塔设计等方面取得重要进展，提出了多项创新性工艺流程。相关技术在丙酮精制、碳酸二甲酯生产等工业过程中得到应用，为化工分离领域提供了高效解决方案。',
'🔬', '工艺创新,节能降耗,工业应用', 2),
('化工过程模拟与优化平台建设',
'建立了完善的化工过程模拟与优化平台，将计算机模拟与实验研究紧密结合。通过流程模拟、反应器设计优化、操作参数调控等手段，实现了化工过程的智能化设计与优化。该平台成功应用于多个工业项目的工艺开发与优化，显著提升了研发效率和工艺水平。',
'⚙️', '数字化设计,智能优化,平台建设', 3);

-- ============================================
-- 9. 合作伙伴表
-- ============================================
DROP TABLE IF EXISTS partners;
CREATE TABLE partners (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '合作伙伴ID',
    name VARCHAR(200) NOT NULL COMMENT '合作单位名称',
    logo_url VARCHAR(500) COMMENT 'Logo URL',
    description TEXT COMMENT '合作描述',
    website VARCHAR(200) COMMENT '官网链接',
    cooperation_type VARCHAR(50) COMMENT '合作类型',
    status TINYINT DEFAULT 1 COMMENT '状态（0:禁用 1:启用）',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='合作伙伴表';

-- ============================================
-- 10. 专业能力表
-- ============================================
DROP TABLE IF EXISTS expertise;
CREATE TABLE expertise (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '专业能力ID',
    name VARCHAR(100) NOT NULL COMMENT '专业能力名称',
    description TEXT COMMENT '专业能力描述',
    sort_order INT DEFAULT 0 COMMENT '排序顺序（越小越靠前）',
    status TINYINT DEFAULT 1 COMMENT '状态（0:隐藏 1:显示）',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='专业能力表';

-- 插入默认专业能力示例数据
INSERT INTO expertise (name, description, sort_order, status) VALUES
('催化剂制备技术', '掌握钴基、铁基等多种费托合成催化剂的制备技术，具备从实验室到工业放大的全流程开发能力', 1, 1),
('反应器设计与放大', '精通固定床反应器、浆态床反应器的设计与工程放大，具备万吨级工业装置设计经验', 2, 1),
('化工过程模拟', '熟练运用Aspen Plus、COMSOL等软件进行化工流程模拟与优化，实现数字化设计', 3, 1),
('分离工程技术', '掌握精馏、萃取、吸附等分离技术，开发高效节能的分离工艺流程', 4, 1);

-- ============================================
-- 11. 研究方向表
-- ============================================
DROP TABLE IF EXISTS research_directions;
CREATE TABLE research_directions (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '研究方向ID',
    name VARCHAR(100) NOT NULL COMMENT '研究方向名称',
    description TEXT COMMENT '研究方向描述',
    sort_order INT DEFAULT 0 COMMENT '排序顺序（越小越靠前）',
    status TINYINT DEFAULT 1 COMMENT '状态（0:隐藏 1:显示）',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='研究方向表';

-- 插入默认研究方向示例数据
INSERT INTO research_directions (name, description, sort_order, status) VALUES
('催化反应工程', '研究催化剂的设计、制备与反应器放大技术，包括钴基费托合成催化剂、分子筛催化剂等', 1, 1),
('煤间接液化', '研究煤炭间接液化工艺技术，包括合成气制备、费托合成、产品分离等关键技术', 2, 1),
('绿色化工过程', '研究化工过程的绿色化改造，包括节能减排、清洁生产、循环经济等', 3, 1),
('化工过程强化', '研究化工过程强化技术，包括反应器设计、传质强化、过程集成等', 4, 1);

-- ============================================
-- 11. 项目表
-- ============================================
DROP TABLE IF EXISTS projects;
CREATE TABLE projects (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '项目ID',
    name VARCHAR(200) NOT NULL COMMENT '项目名称',
    type VARCHAR(50) COMMENT '项目类型（国家级/省部级/部委级/横向）',
    funding DECIMAL(12,2) COMMENT '项目经费（万元）',
    start_date DATE COMMENT '开始日期',
    end_date DATE COMMENT '结束日期',
    role VARCHAR(100) COMMENT '承担角色（主持/参与）',
    project_number VARCHAR(100) COMMENT '项目编号',
    description TEXT COMMENT '项目描述',
    status TINYINT DEFAULT 1 COMMENT '状态（0:禁用 1:启用）',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='科研项目表';

-- 插入项目示例数据
INSERT INTO projects (name, type, funding, start_date, end_date, role, project_number, description, status) VALUES
('国家重点研发计划项目', '国家级', 580.00, '2020-01-01', '2024-12-31', '主持', '2020YFA0908900', '面向新一代煤制油工艺的钴基催化剂创制及反应器放大研究', 1),
('国家自然科学基金面上项目', '国家级', 65.00, '2021-01-01', '2024-12-31', '主持', '22078012', '费托合成钴基催化剂的晶面调控与性能强化研究', 1),
('中科院先导专项课题', '省部级', 320.00, '2019-06-01', '2023-12-31', '主持', 'XDA21020300', '煤间接液化关键催化剂及工艺优化', 1),
('山西省科技重大专项', '省部级', 150.00, '2020-03-01', '2023-12-31', '主持', '202005D121008', '钴基费托合成催化剂工业化制备技术研究', 1),
('企业横向合作项目', '横向', 120.00, '2021-09-01', '2023-08-31', '主持', 'H20210905', '与山东能源集团合作的煤制油工艺优化项目', 1),
('国家自然科学基金青年基金', '国家级', 30.00, '2022-01-01', '2024-12-31', '主持', '22108014', '新型费托合成催化剂的设计与性能研究', 1);

-- ============================================
-- 11. 相册分类表
-- ============================================
DROP TABLE IF EXISTS gallery_categories;
CREATE TABLE gallery_categories (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '分类ID',
    name VARCHAR(100) NOT NULL COMMENT '分类名称',
    description TEXT COMMENT '分类描述',
    sort_order INT DEFAULT 0 COMMENT '排序顺序',
    status TINYINT DEFAULT 1 COMMENT '状态（0:禁用 1:启用）',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='相册分类表';

-- 插入默认相册分类
INSERT INTO gallery_categories (name, description, sort_order) VALUES
('学术会议', '参加国内外学术会议的照片', 1),
('团队活动', '课题组日常活动照片', 2),
('获奖荣誉', '团队获奖照片', 3),
('毕业留念', '研究生毕业照片', 4);

-- ============================================
-- 12. 相册图片表
-- ============================================
DROP TABLE IF EXISTS gallery_images;
CREATE TABLE gallery_images (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '图片ID',
    category_id INT COMMENT '分类ID',
    image_url VARCHAR(500) NOT NULL COMMENT '图片URL',
    description TEXT COMMENT '图片描述',
    upload_date DATE COMMENT '上传日期',
    status TINYINT DEFAULT 1 COMMENT '状态（0:禁用 1:启用）',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    FOREIGN KEY (category_id) REFERENCES gallery_categories(id) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='相册图片表';

-- ============================================
-- 13. 招聘信息表
-- ============================================
DROP TABLE IF EXISTS recruitment;
CREATE TABLE recruitment (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '招聘信息ID',
    category VARCHAR(50) COMMENT '信息类别（招生专业/课题组优势/招生要求/申请流程）',
    title VARCHAR(200) NOT NULL COMMENT '标题',
    content TEXT NOT NULL COMMENT '内容（富文本）',
    sort_order INT DEFAULT 0 COMMENT '排序顺序',
    status TINYINT DEFAULT 1 COMMENT '状态（0:禁用 1:启用）',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='招聘信息表';

-- ============================================
-- 14. 首页配置表（已废弃，迁移到leader_info表）
-- ============================================
DROP TABLE IF EXISTS home_config;

-- ============================================
-- 15. 负责人信息表
-- ============================================
DROP TABLE IF EXISTS leader_info;
CREATE TABLE leader_info (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '负责人ID',
    name VARCHAR(50) NOT NULL COMMENT '负责人姓名',
    title VARCHAR(100) NOT NULL COMMENT '负责人职称',
    institution VARCHAR(200) NOT NULL COMMENT '所属单位',
    email VARCHAR(100) COMMENT '联系邮箱',
    phone VARCHAR(20) COMMENT '联系电话',
    address VARCHAR(300) COMMENT '地址',
    postcode VARCHAR(20) COMMENT '邮编',
    introduction TEXT COMMENT '个人简介（富文本）',
    team_introduction TEXT COMMENT '团队简介（富文本）',
    avatar_url VARCHAR(500) COMMENT '头像URL',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='负责人信息表';

-- 插入默认负责人信息
INSERT INTO leader_info (name, title, institution, email, phone, introduction, team_introduction) VALUES
('夏铭', '副教授', '某某大学计算机学院', 'example@university.edu', '暂不公开', '这里是负责人个人简介的占位符，请在后台管理系统中修改', '这里是团队简介的占位符，请在后台管理系统中修改');

-- ============================================
-- 16. 负责人教育经历表
-- ============================================
DROP TABLE IF EXISTS leader_education;
CREATE TABLE leader_education (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '教育经历ID',
    leader_id INT NOT NULL COMMENT '负责人ID',
    degree VARCHAR(50) NOT NULL COMMENT '学位（学士、硕士、博士等）',
    major VARCHAR(100) NOT NULL COMMENT '专业',
    institution VARCHAR(200) NOT NULL COMMENT '学校/机构',
    start_date DATE COMMENT '开始日期',
    end_date DATE COMMENT '结束日期',
    description TEXT COMMENT '描述',
    sort_order INT DEFAULT 0 COMMENT '排序顺序',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    FOREIGN KEY (leader_id) REFERENCES leader_info(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='负责人教育经历表';

-- 插入默认教育经历
INSERT INTO leader_education (leader_id, degree, major, institution, start_date, end_date, description, sort_order) VALUES
(1, '博士', '计算机科学与技术', '清华大学', '2015-09-01', '2020-06-30', '主要研究方向：人工智能、机器学习', 0),
(1, '硕士', '计算机科学与技术', '北京大学', '2012-09-01', '2015-06-30', '主要研究方向：数据挖掘', 1),
(1, '学士', '计算机科学与技术', '复旦大学', '2008-09-01', '2012-06-30', '本科阶段学习', 2);

-- ============================================
-- 17. 负责人工作经历表
-- ============================================
DROP TABLE IF EXISTS leader_work_experience;
CREATE TABLE leader_work_experience (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '工作经历ID',
    leader_id INT NOT NULL COMMENT '负责人ID',
    position VARCHAR(100) NOT NULL COMMENT '职位',
    company VARCHAR(200) NOT NULL COMMENT '公司/机构',
    start_date DATE COMMENT '开始日期',
    end_date DATE COMMENT '结束日期',
    description TEXT COMMENT '描述',
    sort_order INT DEFAULT 0 COMMENT '排序顺序',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    FOREIGN KEY (leader_id) REFERENCES leader_info(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='负责人工作经历表';

-- 插入默认工作经历
INSERT INTO leader_work_experience (leader_id, position, company, start_date, end_date, description, sort_order) VALUES
(1, '副教授', '某某大学计算机学院', '2022-09-01', NULL, '目前任职，从事教学和科研工作', 0),
(1, '博士后', '清华大学计算机系', '2020-07-01', '2022-08-31', '博士后研究工作', 1);

-- ============================================
-- 创建索引（优化查询性能）
-- ============================================

-- 新闻表索引
CREATE INDEX idx_news_publish_date ON news(publish_date);
CREATE INDEX idx_news_category ON news(category);
CREATE INDEX idx_news_status ON news(status);

-- 成员角色表索引
CREATE INDEX idx_member_roles_sort ON member_roles(sort_order);
CREATE INDEX idx_member_roles_visible ON member_roles(is_visible);
CREATE INDEX idx_member_roles_status ON member_roles(status);

-- 成员表索引
CREATE INDEX idx_members_role_id ON members(role_id);
CREATE INDEX idx_members_grade ON members(grade);
CREATE INDEX idx_members_graduated ON members(is_graduated);

-- 论文表索引
CREATE INDEX idx_papers_year ON papers(year);
CREATE INDEX idx_papers_type ON papers(type);

-- 专利表索引
CREATE INDEX idx_patents_type ON patents(patent_type);
CREATE INDEX idx_patents_date ON patents(authorization_date);

-- 荣誉表索引
CREATE INDEX idx_honors_level ON honors(award_level);
CREATE INDEX idx_honors_date ON honors(award_date);

-- 阶段成就表索引
CREATE INDEX idx_achievements_sort ON achievements(sort_order);
CREATE INDEX idx_achievements_status ON achievements(status);

-- 项目表索引
CREATE INDEX idx_projects_type ON projects(type);
CREATE INDEX idx_projects_start_date ON projects(start_date);

-- 相册图片表索引
CREATE INDEX idx_gallery_category ON gallery_images(category_id);

-- ============================================
-- 研究征途表
-- ============================================

CREATE TABLE research_journeys (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '征途ID',
    title VARCHAR(200) NOT NULL COMMENT '标题',
    cover_image VARCHAR(500) COMMENT '封面图片URL',
    summary VARCHAR(500) COMMENT '摘要（列表页显示）',
    content MEDIUMTEXT NOT NULL COMMENT '内容（富文本HTML）',
    status TINYINT DEFAULT 1 COMMENT '状态（0:下架 1:上架）',
    sort_order INT DEFAULT 0 COMMENT '排序权重（数值越大越靠前）',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_status (status),
    INDEX idx_sort_order (sort_order)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='研究征途表';

-- ============================================
-- 研途趣事表
-- ============================================

CREATE TABLE daily_moments (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '趣事ID',
    title VARCHAR(200) NOT NULL COMMENT '标题',
    image VARCHAR(500) NOT NULL COMMENT '图片URL',
    status TINYINT DEFAULT 1 COMMENT '状态（0:下架 1:上架）',
    sort_order INT DEFAULT 0 COMMENT '排序权重（数值越大越靠前）',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_status (status),
    INDEX idx_sort_order (sort_order)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='研途趣事表';

-- ============================================
-- 年度大事件表
-- ============================================

DROP TABLE IF EXISTS annual_events;
CREATE TABLE annual_events (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '事件ID',
    content TEXT COMMENT '事件内容（富文本）',
    year INT COMMENT '所属年份（用于快速筛选和分组）',
    status TINYINT DEFAULT 1 COMMENT '状态（0:下架 1:上架）',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',

    INDEX idx_year (year),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='年度大事件表';

-- ============================================
-- 数据库初始化完成
-- ============================================
SELECT '数据库初始化完成！默认管理员账号: admin, 密码: admin123' AS message;
