# Academic 学术主页管理系统

完整的学术主页管理系统，包含前台展示、后台管理和SpringBoot后端服务。

## 📋 项目概述

这是一个为高校教师和科研团队设计的学术主页管理系统，支持：
- 📰 新闻动态发布
- 👥 团队成员管理
- 📚 科研成果展示（论文、专利、奖励）
- 💰 科研项目管理
- 📸 电子相册管理
- 🎓 招聘信息发布
- 🎨 首页幻灯片配置

## 🏗️ 系统架构

```
┌─────────────┐      ┌─────────────┐      ┌─────────────┐
│ 前台展示系统 │      │ 后台管理系统 │      │SpringBoot后端│
│  Vue 3 +    │  ◀──▶ │  Vue 3 +    │  ◀──▶ │  Spring Boot │
│  Element +  │      │  Element +  │      │  + MySQL     │
│  Vite :8080 │      │  Vite :8081 │      │  :8082       │
└─────────────┘      └─────────────┘      └──────┬──────┘
                                              │
                                         ┌────▼────┐
                                         │  MySQL  │
                                         │  :3306  │
                                         └─────────┘
```

## 🛠️ 技术栈

### 前台展示系统 (academic)
- **框架**: Vue 3.4.0 (Composition API)
- **构建工具**: Vite 5.0.0
- **UI组件**: Element Plus 2.5.0
- **开发语言**: JavaScript (ES6+)

### 后台管理系统 (academic-admin)
- **框架**: Vue 3.4.0
- **构建工具**: Vite 5.0.0
- **UI组件**: Element Plus 2.5.0
- **路由**: Vue Router 4.2.5
- **状态管理**: Pinia 2.1.7
- **HTTP客户端**: Axios 1.6.2
- **富文本编辑器**: WangEditor 5.1.23

### 后端服务 (academic-server)
- **框架**: Spring Boot 3.2.0
- **数据库**: MySQL 8.0+
- **ORM**: MyBatis-Plus 3.5.5
- **认证**: JWT (io.jsonwebtoken:jjwt:0.12.3)
- **JDK版本**: JDK 17+

## 📦 环境要求

### 开发环境
- **Node.js**: 18.0.0 或更高版本
- **JDK**: 17 或更高版本
- **MySQL**: 8.0 或更高版本
- **Maven**: 3.6.0 或更高版本

### 操作系统
- Windows / macOS / Linux

## 🚀 快速开始

### 1. 数据库配置

#### 1.1 创建数据库
```bash
# 登录MySQL
mysql -u root -p

# 执行数据库脚本
source D:/sx/home/academic-server/database.sql
```

#### 1.2 修改数据库配置
编辑 `academic-server/src/main/resources/application.yml`：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/academic?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai
    username: root
    password: your_password_here  # 修改为你的MySQL密码
```

#### 1.3 修改文件上传路径
编辑 `academic-server/src/main/resources/application.yml`：

```yaml
file:
  upload:
    path: D:/sx/home/uploads/  # 修改为你的上传目录
```

确保该目录存在并有写入权限：
```bash
mkdir -p D:/sx/home/uploads/images
mkdir -p D:/sx/home/uploads/files
mkdir -p D:/sx/home/uploads/avatars
```

### 2. 启动后端服务

#### 2.1 进入后端目录
```bash
cd D:/sx/home/academic-server
```

#### 2.2 使用Maven编译运行
```bash
# Windows
mvnw.cmd spring-boot:run

# macOS/Linux
./mvnw spring-boot:run
```

#### 2.3 或者在IDE中运行
- 使用IntelliJ IDEA打开 `academic-server` 项目
- 找到 `AcademicApplication.java`
- 右键 → Run 'AcademicApplication'

后端服务启动成功后，访问地址: `http://localhost:8082/api`

默认管理员账号：
- 用户名: `admin`
- 密码: `admin123`

### 3. 启动后台管理系统

#### 3.1 安装依赖
```bash
cd D:/sx/home/academic-admin
npm install
```

#### 3.2 启动开发服务器
```bash
npm run dev
```

后台管理系统启动成功后，访问地址: `http://localhost:8081`

### 4. 启动前台展示系统

#### 4.1 安装依赖
```bash
cd D:/sx/home/academic
npm install
```

#### 4.2 启动开发服务器
```bash
npm run dev
```

前台展示系统启动成功后，访问地址: `http://localhost:8080`

## 📁 项目结构

```
D:/sx/home/
├── academic/                  # 前台展示系统
│   ├── index.html          # 首页入口
│   ├── src/
│   │   ├── pages/          # 各页面组件
│   │   ├── components/     # 公共组件
│   │   └── utils/          # 工具类
│   └── package.json
│
├── academic-admin/            # 后台管理系统
│   ├── index.html          # 登录页
│   ├── admin.html          # 管理后台
│   ├── src/
│   │   ├── pages/          # 管理页面
│   │   ├── router/         # 路由配置
│   │   └── utils/          # API工具
│   └── package.json
│
├── academic-server/           # SpringBoot后端
│   ├── src/
│   │   └── main/
│   │       ├── java/com/academic/
│   │       │   ├── controller/  # 控制器
│   │       │   ├── service/     # 服务层
│   │       │   ├── mapper/      # 数据访问层
│   │       │   ├── entity/      # 实体类
│   │       │   ├── config/      # 配置类
│   │       │   └── common/      # 通用类
│   │       └── resources/
│   │           ├── application.yml
│   │           └── mapper/      # MyBatis XML
│   ├── database.sql        # 数据库脚本
│   └── pom.xml
│
└── uploads/                # 文件上传目录
    ├── images/
    ├── files/
    └── avatars/
```

## 🔌 API接口文档

### 认证接口

#### 登录
```
POST /api/auth/login
Content-Type: application/json

Request:
{
  "username": "admin",
  "password": "admin123"
}

Response:
{
  "code": 200,
  "message": "登录成功",
  "data": {
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
    "username": "admin",
    "tokenType": "Bearer",
    "expiresIn": 86400000
  }
}
```

### 新闻接口

#### 获取新闻列表
```
GET /api/news/list
Authorization: Bearer {token}

Response:
{
  "code": 200,
  "data": [
    {
      "id": 1,
      "title": "新闻标题",
      "content": "新闻内容",
      "category": "团队建设",
      "publishDate": "2024-01-01",
      "isImportant": true,
      "status": 1
    }
  ]
}
```

#### 添加新闻
```
POST /api/news
Authorization: Bearer {token}
Content-Type: application/json

Request:
{
  "title": "新闻标题",
  "content": "新闻内容",
  "category": "团队建设",
  "publishDate": "2024-01-01",
  "isImportant": false,
  "status": 1
}
```

#### 更新新闻
```
PUT /api/news/{id}
Authorization: Bearer {token}
Content-Type: application/json

Request:
{
  "title": "更新的标题",
  "content": "更新的内容",
  "category": "学术交流",
  "publishDate": "2024-01-01",
  "isImportant": true,
  "status": 1
}
```

#### 删除新闻
```
DELETE /api/news/{id}
Authorization: Bearer {token}
```

### 文件上传接口

#### 上传图片
```
POST /api/upload/image
Authorization: Bearer {token}
Content-Type: multipart/form-data

Form Data:
file: [图片文件]

Response:
{
  "code": 200,
  "message": "上传成功",
  "data": {
    "url": "/uploads/images/2024-01-01/xxx.jpg",
    "filename": "xxx.jpg",
    "originalFilename": "原始文件名.jpg",
    "size": "123456"
  }
}
```

#### 上传文件（PDF等）
```
POST /api/upload/file
Authorization: Bearer {token}
Content-Type: multipart/form-data

Form Data:
file: [文件]
```

## 🎨 使用指南

### 后台管理系统使用

1. **登录系统**
   - 访问 `http://localhost:8081`
   - 输入默认账号: `admin` / `admin123`

2. **新闻管理**
   - 点击左侧菜单"新闻管理"
   - 点击"添加新闻"按钮
   - 填写新闻信息并保存
   - 支持编辑、删除、搜索操作

3. **成员管理**
   - 点击左侧菜单"成员管理"
   - 可以添加指导教师、专任教师、研究生等
   - 支持头像上传、在读/毕业状态切换

4. **科研成果管理**
   - 管理论文、专利、奖励、合作伙伴
   - 支持PDF文件上传

5. **项目管理**
   - 管理科研项目信息
   - 录入项目经费、时间等

6. **相册管理**
   - 创建相册分类
   - 批量上传图片
   - 添加图片描述

7. **招聘管理**
   - 编辑招生专业、要求、流程等信息

### 前台展示系统查看

- 访问 `http://localhost:8080`
- 查看各个页面展示的内容
- 后台修改的数据会实时同步到前台

## 🔧 开发指南

### 添加新的管理模块

1. **后端添加实体和接口**
   ```java
   // 1. 创建实体类
   @Data
   @TableName("your_table")
   public class YourEntity extends BaseEntity {
       @TableId(type = IdType.AUTO)
       private Integer id;
       // 其他字段...
   }

   // 2. 创建Mapper
   @Mapper
   public interface YourMapper extends BaseMapper<YourEntity> {
   }

   // 3. 创建Service
   @Service
   public class YourService {
       // 实现业务逻辑
   }

   // 4. 创建Controller
   @RestController
   @RequestMapping("/your-path")
   public class YourController {
       // 实现API接口
   }
   ```

2. **前端添加管理页面**
   ```vue
   <!-- src/pages/YourManage.vue -->
   <template>
     <div class="your-manage">
       <!-- 页面内容 -->
     </div>
   </template>

   <script setup>
   import request from '../utils/api'

   // 实现业务逻辑
   </script>
   ```

3. **添加路由**
   ```javascript
   // src/router/index.js
   {
     path: '/your-path',
     name: 'YourManage',
     component: () => import('../pages/YourManage.vue'),
     meta: { title: '您的管理' }
   }
   ```

4. **添加侧边栏菜单**
   ```vue
   <!-- AppAdmin.vue -->
   <el-menu-item index="/your-path">
     <el-icon><YourIcon /></el-icon>
     <span>您的管理</span>
   </el-menu-item>
   ```

### 自定义样式

后台管理系统使用Element Plus默认主题，如需自定义：

```javascript
// vite.config.js
export default defineConfig({
  css: {
    preprocessorOptions: {
      scss: {
        additionalData: `$primary-color: #409EFF;`
      }
    }
  }
})
```

## ❓ 常见问题

### 1. 后端启动失败

**问题**: 端口8082被占用
```bash
# Windows - 查找占用端口的进程
netstat -ano | findstr :8082
taskkill /F /PID {进程ID}

# macOS/Linux
lsof -i :8082
kill -9 {进程ID}
```

**问题**: 数据库连接失败
- 检查MySQL服务是否启动
- 确认数据库用户名密码正确
- 检查数据库是否已创建

### 2. 前端启动失败

**问题**: npm install失败
```bash
# 清除缓存后重新安装
npm cache clean --force
npm install
```

**问题**: 依赖版本冲突
```bash
# 删除node_modules后重新安装
rm -rf node_modules
npm install
```

### 3. 文件上传失败

**问题**: 上传目录不存在
- 确保创建了 `uploads/images/`、`uploads/files/`、`uploads/avatars/` 目录
- 检查目录权限

**问题**: 文件大小超限
- 修改 `application.yml` 中的 `max-file-size` 配置

### 4. 登录失败

**问题**: Token过期
- Token有效期24小时，过期后需重新登录
- 可修改 `application.yml` 中的 `jwt.expiration` 配置

## 📝 待开发功能

- [ ] 富文本编辑器集成（已完成基础框架）
- [ ] 图片裁剪和压缩
- [ ] 数据导入导出
- [ ] 操作日志记录
- [ ] 数据备份恢复
- [ ] 多语言支持
- [ ] 主题切换功能
- [ ] 前台系统改造为API驱动（部分完成）

## 🤝 贡献指南

欢迎提交Issue和Pull Request！

## 📄 许可证

MIT License

## 👥 联系方式

- 项目地址: `D:/sx/home/`
- 问题反馈: 请提交Issue

---

**祝您使用愉快！** 🎉
