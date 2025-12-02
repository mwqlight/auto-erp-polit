# Auto ERP 部署文档

本文档详细说明 Auto ERP 系统的各种部署方式。

## 📋 部署方式概览

| 部署方式 | 适用环境 | 复杂度 | 推荐指数 |
|---------|---------|--------|----------|
| Docker Compose | 开发/测试/生产 | ⭐⭐ | ⭐⭐⭐⭐⭐ |
| 手动部署 | 开发环境 | ⭐⭐⭐ | ⭐⭐⭐ |
| Kubernetes | 生产环境 | ⭐⭐⭐⭐⭐ | ⭐⭐⭐⭐ |

## 🐳 Docker Compose 部署 (推荐)

### 前置条件
- Docker 20.10+
- Docker Compose 2.0+

### 部署步骤

1. **克隆项目**
```bash
git clone <repository-url>
cd auto-erp-polit
```

2. **一键部署**
```bash
# 启动所有服务
docker-compose up -d

# 查看服务状态
docker-compose ps

# 查看日志
docker-compose logs -f
```

3. **服务验证**
```bash
# 检查服务健康状态
docker-compose exec backend curl http://localhost:8080/actuator/health

# 检查数据库连接
docker-compose exec mysql mysql -u root -p -e "SHOW DATABASES;"
```

### 服务访问地址

- **前端应用**: http://localhost
- **后端API**: http://localhost:8080
- **API文档**: http://localhost:8080/swagger-ui.html
- **数据库**: localhost:3306 (用户名: root, 密码: root)
- **Redis**: localhost:6379

### 环境变量配置

可以通过环境文件配置服务：

```bash
# 创建环境文件
echo "MYSQL_ROOT_PASSWORD=your_password" > .env
echo "REDIS_PASSWORD=your_redis_password" >> .env

# 重新部署
docker-compose down
docker-compose up -d
```

## 🔧 手动部署

### 后端部署

1. **环境准备**
```bash
# 安装JDK 17
sudo apt update
sudo apt install openjdk-17-jdk

# 安装Maven
sudo apt install maven

# 验证安装
java -version
mvn -version
```

2. **数据库配置**
```bash
# 启动MySQL服务
sudo systemctl start mysql

# 创建数据库
mysql -u root -p -e "CREATE DATABASE auto_erp CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;"

# 导入初始化数据
mysql -u root -p auto_erp < database/init.sql
```

3. **Redis配置**
```bash
# 启动Redis服务
sudo systemctl start redis-server

# 验证Redis
redis-cli ping
```

4. **构建和部署**
```bash
cd auto-erp-backend

# 构建项目
mvn clean package -DskipTests

# 运行应用
java -jar target/auto-erp-backend-1.0.0.jar

# 或者使用Spring Boot Maven插件
mvn spring-boot:run
```

### 前端部署

1. **环境准备**
```bash
# 安装Node.js 18
curl -fsSL https://deb.nodesource.com/setup_18.x | sudo -E bash -
sudo apt-get install -y nodejs

# 验证安装
node --version
npm --version
```

2. **构建和部署**
```bash
cd auto-erp-frontend

# 安装依赖
npm install

# 开发环境运行
npm run dev

# 生产环境构建
npm run build

# 预览构建结果
npm run preview
```

## ☸️ Kubernetes 部署

### 前置条件
- Kubernetes 集群 (Minikube 或云服务)
- kubectl 命令行工具
- Helm (可选)

### 部署步骤

1. **创建命名空间**
```bash
kubectl create namespace auto-erp
```

2. **部署MySQL**
```yaml
# mysql-deployment.yaml
apiVersion: apps/v1
kind: Deployment
metadata:
  name: mysql
  namespace: auto-erp
spec:
  replicas: 1
  selector:
    matchLabels:
      app: mysql
  template:
    metadata:
      labels:
        app: mysql
    spec:
      containers:
      - name: mysql
        image: mysql:8.0
        env:
        - name: MYSQL_ROOT_PASSWORD
          value: root
        - name: MYSQL_DATABASE
          value: auto_erp
        ports:
        - containerPort: 3306
        volumeMounts:
        - name: mysql-data
          mountPath: /var/lib/mysql
      volumes:
      - name: mysql-data
        persistentVolumeClaim:
          claimName: mysql-pvc
---
apiVersion: v1
kind: Service
metadata:
  name: mysql
  namespace: auto-erp
spec:
  selector:
    app: mysql
  ports:
  - port: 3306
    targetPort: 3306
```

3. **部署Redis**
```yaml
# redis-deployment.yaml
apiVersion: apps/v1
kind: Deployment
metadata:
  name: redis
  namespace: auto-erp
spec:
  replicas: 1
  selector:
    matchLabels:
      app: redis
  template:
    metadata:
      labels:
        app: redis
    spec:
      containers:
      - name: redis
        image: redis:7-alpine
        ports:
        - containerPort: 6379
---
apiVersion: v1
kind: Service
metadata:
  name: redis
  namespace: auto-erp
spec:
  selector:
    app: redis
  ports:
  - port: 6379
    targetPort: 6379
```

4. **部署后端应用**
```yaml
# backend-deployment.yaml
apiVersion: apps/v1
kind: Deployment
metadata:
  name: backend
  namespace: auto-erp
spec:
  replicas: 2
  selector:
    matchLabels:
      app: backend
  template:
    metadata:
      labels:
        app: backend
    spec:
      containers:
      - name: backend
        image: auto-erp-backend:latest
        ports:
        - containerPort: 8080
        env:
        - name: SPRING_DATASOURCE_URL
          value: "jdbc:mysql://mysql:3306/auto_erp"
        - name: SPRING_DATASOURCE_USERNAME
          value: "root"
        - name: SPRING_DATASOURCE_PASSWORD
          value: "root"
        - name: SPRING_REDIS_HOST
          value: "redis"
        - name: SPRING_REDIS_PORT
          value: "6379"
        livenessProbe:
          httpGet:
            path: /actuator/health
            port: 8080
          initialDelaySeconds: 30
          periodSeconds: 10
        readinessProbe:
          httpGet:
            path: /actuator/health
            port: 8080
          initialDelaySeconds: 5
          periodSeconds: 5
---
apiVersion: v1
kind: Service
metadata:
  name: backend
  namespace: auto-erp
spec:
  selector:
    app: backend
  ports:
  - port: 8080
    targetPort: 8080
```

5. **部署前端应用**
```yaml
# frontend-deployment.yaml
apiVersion: apps/v1
kind: Deployment
metadata:
  name: frontend
  namespace: auto-erp
spec:
  replicas: 2
  selector:
    matchLabels:
      app: frontend
  template:
    metadata:
      labels:
        app: frontend
    spec:
      containers:
      - name: frontend
        image: auto-erp-frontend:latest
        ports:
        - containerPort: 80
---
apiVersion: v1
kind: Service
metadata:
  name: frontend
  namespace: auto-erp
spec:
  selector:
    app: frontend
  ports:
  - port: 80
    targetPort: 80
  type: LoadBalancer
```

6. **应用部署**
```bash
# 应用所有配置
kubectl apply -f mysql-deployment.yaml
kubectl apply -f redis-deployment.yaml
kubectl apply -f backend-deployment.yaml
kubectl apply -f frontend-deployment.yaml

# 查看部署状态
kubectl get pods -n auto-erp
kubectl get services -n auto-erp
```

## 🔍 部署验证

### 健康检查

1. **后端健康检查**
```bash
# Docker Compose
docker-compose exec backend curl http://localhost:8080/actuator/health

# Kubernetes
kubectl exec -n auto-erp <backend-pod> -- curl http://localhost:8080/actuator/health
```

2. **前端健康检查**
```bash
# Docker Compose
docker-compose exec frontend wget -qO- http://localhost:80

# Kubernetes
kubectl exec -n auto-erp <frontend-pod> -- wget -qO- http://localhost:80
```

### 功能测试

1. **API接口测试**
```bash
# 测试认证接口
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"admin123"}'

# 测试仪表盘接口
curl -X GET http://localhost:8080/api/dashboard/overview \
  -H "Authorization: Bearer <token>"
```

2. **前端功能测试**
- 访问 http://localhost
- 使用默认账号登录
- 验证各功能模块正常运行

## 🔧 故障排除

### 常见问题

1. **数据库连接失败**
```bash
# 检查MySQL服务状态
docker-compose ps mysql

# 查看MySQL日志
docker-compose logs mysql

# 检查网络连通性
docker-compose exec backend ping mysql
```

2. **Redis连接失败**
```bash
# 检查Redis服务状态
docker-compose ps redis

# 测试Redis连接
docker-compose exec backend redis-cli -h redis ping
```

3. **前端服务无法访问**
```bash
# 检查前端服务状态
docker-compose ps frontend

# 查看Nginx配置
docker-compose exec frontend nginx -t
```

### 日志查看

```bash
# 查看所有服务日志
docker-compose logs -f

# 查看特定服务日志
docker-compose logs -f backend
docker-compose logs -f frontend
docker-compose logs -f mysql

# Kubernetes日志查看
kubectl logs -n auto-erp <pod-name>
kubectl logs -n auto-erp -l app=backend
```

### 性能监控

```bash
# 查看容器资源使用
docker stats

# Kubernetes资源监控
kubectl top pods -n auto-erp
kubectl top nodes
```

## 📈 扩展配置

### 数据库备份

```bash
# 定时备份脚本
#!/bin/bash
BACKUP_DIR="/backup/auto-erp"
DATE=$(date +%Y%m%d_%H%M%S)

docker-compose exec mysql mysqldump -u root -proot auto_erp > $BACKUP_DIR/backup_$DATE.sql

# 保留最近7天备份
find $BACKUP_DIR -name "*.sql" -mtime +7 -delete
```

### 日志收集

配置ELK栈进行日志收集和分析：

```yaml
# filebeat配置
filebeat.inputs:
- type: container
  paths:
    - '/var/lib/docker/containers/*/*.log'

output.elasticsearch:
  hosts: ["elasticsearch:9200"]
```

### 监控告警

使用Prometheus + Grafana进行监控：

```yaml
# prometheus配置
scrape_configs:
  - job_name: 'auto-erp-backend'
    static_configs:
      - targets: ['backend:8080']
  - job_name: 'auto-erp-frontend'
    static_configs:
      - targets: ['frontend:80']
```

---

**注意**: 生产环境部署前请确保进行充分的安全配置和性能测试。