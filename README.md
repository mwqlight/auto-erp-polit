# Auto ERP 企业智能ERP全景驾驶舱

## 项目简介

基于 SpringBoot + Vue3 的企业智能ERP全景驾驶舱系统，提供全面的企业资源管理、数据可视化和AI决策支持功能。

## 技术栈

### 后端技术栈
- **框架**: Spring Boot 3.0+
- **安全**: Spring Security + JWT
- **数据库**: MySQL 8.0
- **缓存**: Redis
- **ORM**: JPA/Hibernate
- **文档**: SpringDoc OpenAPI 3.0

### 前端技术栈
- **框架**: Vue 3 + TypeScript
- **构建工具**: Vite
- **UI框架**: Element Plus
- **状态管理**: Pinia
- **路由**: Vue Router
- **HTTP客户端**: Axios

## 项目结构

```
auto-erp-polit/
├── auto-erp-backend/          # 后端项目
│   ├── src/main/java/com/enterprise/erp/
│   │   ├── config/           # 配置类
│   │   ├── controller/       # 控制器层
│   │   ├── dto/             # 数据传输对象
│   │   ├── entity/          # 实体类
│   │   ├── repository/      # 数据访问层
│   │   ├── service/         # 业务逻辑层
│   │   └── security/        # 安全配置
│   └── src/main/resources/
├── auto-erp-frontend/        # 前端项目
│   ├── src/
│   │   ├── api/             # API接口
│   │   ├── components/      # 组件
│   │   ├── stores/          # 状态管理
│   │   ├── types/           # 类型定义
│   │   └── views/           # 页面视图
│   └── package.json
└── database/                 # 数据库脚本
    └── init.sql
```

## 🚀 快速开始

### 环境要求

- **JDK**: 17+
- **Node.js**: 18+
- **MySQL**: 8.0+
- **Redis**: 7.0+
- **Docker & Docker Compose** (推荐)

### 一键部署 (推荐使用Docker Compose)

```bash
# 使用Docker Compose一键部署所有服务
docker-compose up -d

# 查看服务状态
docker-compose ps

# 查看日志
docker-compose logs -f
```

部署完成后访问：
- **前端应用**: http://localhost
- **后端API**: http://localhost:8080
- **API文档**: http://localhost:8080/swagger-ui.html

### 手动部署

#### 数据库初始化

1. 创建数据库
```sql
CREATE DATABASE auto_erp CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

2. 导入初始化数据
```bash
mysql -u root -p auto_erp < database/init.sql
```

#### 后端启动

```bash
cd auto-erp-backend

# 安装依赖
mvn clean install

# 启动应用
mvn spring-boot:run
```

后端服务将在 `http://localhost:8080` 启动

#### 前端启动

```bash
cd auto-erp-frontend

# 安装依赖
npm install

# 启动开发服务器
npm run dev
```

前端服务将在 `http://localhost:3000` 启动

### 默认用户账号

- **超级管理员**: admin / admin123
- **管理员**: manager / admin123  
- **普通用户**: user / admin123

## API文档

启动后端服务后，访问以下地址查看API文档：

- Swagger UI: http://localhost:8080/api/swagger-ui.html
- OpenAPI JSON: http://localhost:8080/api/v3/api-docs

## 📊 功能模块

### ✅ 认证授权模块
- 用户登录/登出
- JWT令牌认证
- 基于角色的权限控制
- 用户信息管理

### ✅ 核心业务模块
- **员工管理** - 完整的员工信息管理和组织架构
- **产品管理** - 产品信息、库存管理和价格策略
- **订单管理** - 销售订单全流程管理
- **库存管理** - 实时库存监控和预警
- **财务管理** - 财务数据分析和报表

### ✅ 数据可视化模块
- **仪表盘数据统计** - 企业健康度实时监控
- **3D可视化组件** - 使用Three.js实现沉浸式数据展示
- **AI决策支持** - 基于数据分析的智能决策建议
- **实时预警系统** - 库存预警和业务异常检测

### ✅ AI决策功能
- **库存优化建议** - 基于库存数据的智能优化
- **销售趋势预测** - 销售数据的AI分析预测
- **财务风险评估** - 财务健康状况评估
- **运营效率分析** - 运营效率优化建议

### ✅ 3D数据可视化
- **企业数据3D展示** - 沉浸式数据可视化体验
- **交互式数据探索** - 支持用户交互的数据探索
- **实时数据更新** - 动态数据实时更新展示

## 开发规范

本项目遵循 5A6S 开发规范：

### 5A原则
- **A1 Architecture**: 清晰的分层架构
- **A2 API**: 统一的RESTful接口规范
- **A3 Automation**: 自动化工程流程
- **A4 Assurance**: 质量保障体系
- **A5 Agility**: 敏捷协作机制

### 6S标准
- **S1 Structure**: 标准化的目录结构
- **S2 Standards**: 统一的编码规范
- **S3 Security**: 全面的安全标准
- **S4 Stability**: 稳定的系统运行
- **S5 Scalability**: 良好的扩展性
- **S6 Sustainability**: 可持续的维护性

## 🔄 CI/CD自动化流程

项目配置了完整的CI/CD流水线，支持自动化构建、测试和部署：

### GitHub Actions工作流

#### 后端CI流程
- **触发条件**: push到main/develop分支或pull request
- **构建环境**: Ubuntu + JDK 17 + MySQL 8.0 + Redis 7.0
- **执行步骤**:
  - 代码检查 (Checkstyle)
  - 单元测试 (JUnit5)
  - 集成测试 (Testcontainers)
  - 构建打包 (Maven)
  - 代码质量扫描 (SonarCloud)

#### 前端CI流程
- **触发条件**: push到main/develop分支或pull request
- **构建环境**: Ubuntu + Node.js 18
- **执行步骤**:
  - 代码检查 (ESLint + TypeScript)
  - 单元测试 (Vitest)
  - 构建优化 (Vite)
  - 性能测试 (Lighthouse CI)

### 部署说明

#### 生产环境部署

1. **后端部署**
```bash
mvn clean package -DskipTests
java -jar target/auto-erp-backend-1.0.0.jar
```

2. **前端部署**
```bash
npm run build
# 将dist目录部署到Nginx或CDN
```

#### Docker部署 (推荐)

```bash
# 构建镜像
docker build -t auto-erp-backend:latest .

# 运行容器
docker run -p 8080:8080 auto-erp-backend:latest

# 使用Docker Compose一键部署所有服务
docker-compose up -d
```

#### 容器化部署架构
```
Nginx (前端) → Spring Boot (后端) → MySQL + Redis
  80端口          8080端口           容器网络
```

## 贡献指南

1. Fork 本项目
2. 创建功能分支 (`git checkout -b feature/AmazingFeature`)
3. 提交更改 (`git commit -m 'Add some AmazingFeature'`)
4. 推送到分支 (`git push origin feature/AmazingFeature`)
5. 创建 Pull Request

## 许可证

本项目采用 MIT 许可证 - 查看 [LICENSE](LICENSE) 文件了解详情

## 联系方式

- 项目主页: [GitHub Repository]
- 问题反馈: [Issues]
- 邮箱: admin@enterprise.com