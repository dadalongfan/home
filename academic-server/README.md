# Academic 学术主页 - 后端服务

Spring Boot后端服务，提供RESTful API接口。

## 技术栈
- Spring Boot 3.2.0
- MyBatis-Plus 3.5.5
- MySQL 8.0+
- JWT认证
- JDK 17+

## 快速开始

### 1. 配置数据库
```bash
# 执行数据库脚本
mysql -u root -p < database.sql
```

### 2. 修改配置
编辑 `src/main/resources/application.yml`：
```yaml
spring:
  datasource:
    username: root
    password: your_password
```

### 3. 运行项目
```bash
mvn spring-boot:run
```

服务地址: `http://localhost:8082/api`

默认账号: `admin` / `admin123`

## API文档
详见主目录 README.md
