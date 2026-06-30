# Spring AI 用户系统 (Spring Boot 3 + Shiro 2.0)

这是一个基于 **Spring Boot 3.2** 和 **Spring AI** 框架构建的现代化用户系统，集成了 **Apache Shiro 2.0** 进行安全认证，并提供 OpenAI 对话能力。

## ✨ 核心特性

- **Spring AI**: 集成 `spring-ai-openai`，提供原生 AI 对话能力，本期只做登录功能，后续可以集成对话能力。
- **Spring Boot 3**: 基于最新的 Spring Boot 3.2.5，全面拥抱 Jakarta EE。
- **Shiro 2.0**: 使用 Shiro 2.0.0 (Jakarta版本) 实现完全自定义的安全认证。
- **MyBatis-Plus**: 高效的 ORM 框架，简化数据库操作。
- **Vue 3 前端**: 使用 Vue 3 + TailwindCSS 构建的现代化 UI。
- **Docker 化**: 支持 Docker Compose 一键部署。

## 🛠 技术栈

### 后端
- **框架**: Spring Boot 3.2.5
- **AI**: Spring AI 1.0.0-M1
- **安全**: Apache Shiro 2.0.0 (Core + Web Jakarta)
- **数据库**: MySQL 8.0
- **ORM**: MyBatis-Plus 3.5.7
- **JDK**: Java 17

### 前端
- **框架**: Vue 3 (Composition API)
- **构建**: Vite
- **样式**: TailwindCSS
- **状态**: Pinia
- **路由**: Vue Router

## 🚀 快速开始

### 前置要求
- Docker & Docker Compose
- (可选) Java 17+, Node.js 20+

### 一键启动
项目已完全 Docker 化，只需一条命令即可启动所有服务：

```bash
docker compose up --build -d
```

启动完成后，访问：
- **前端页面**: http://localhost:3000
- **后端接口**: http://localhost:8080

### 默认账号
- **用户名**: `admin`
- **密码**: `123456`

## 📂 项目结构

```
root
├── backend/            # Spring Boot 后端
│   ├── src/main/java/  # Java 源代码
│   │   ├── config/     # 配置类 (Shiro, Web)
│   │   ├── controller/ # 控制器 (Auth, Chat)
│   │   ├── service/    # 业务逻辑 (ChatService)
│   │   └── realm/      # ShiroRealm
│   └── Dockerfile
├── frontend/           # Vue 3 前端
│   ├── src/            # 前端源码
│   └── Dockerfile
├── docker-compose.yml  # Docker 编排文件
└── README.md           # 项目文档
```

## 📝 开发指南

### 本地开发

1. **启动数据库**:
   使用 docker-compose 启动 db 服务，或配置本地 MySQL。

2. **后端启动**:
   ```bash
   cd backend
   # 确保配置好 Maven 镜像
   mvn spring-boot:run
   ```

3. **前端启动**:
   ```bash
   cd frontend
   npm install
   npm run dev
   ```

## 📄 许可证

MIT License
