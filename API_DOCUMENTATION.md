# Auto ERP API 文档

本文档详细说明 Auto ERP 系统的所有 RESTful API 接口。

## 📋 接口概览

### 基础信息
- **API 版本**: v1
- **基础路径**: `/api`
- **认证方式**: JWT Bearer Token
- **数据格式**: JSON

### 响应格式

#### 成功响应
```json
{
  "code": 200,
  "message": "操作成功",
  "data": {},
  "timestamp": 1650000000000
}
```

#### 错误响应
```json
{
  "code": 400,
  "message": "请求参数错误",
  "data": null,
  "timestamp": 1650000000000
}
```

## 🔐 认证授权接口

### 用户登录

**POST** `/api/auth/login`

#### 请求参数
```json
{
  "username": "admin",
  "password": "admin123"
}
```

#### 响应示例
```json
{
  "code": 200,
  "message": "登录成功",
  "data": {
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
    "userInfo": {
      "id": 1,
      "username": "admin",
      "email": "admin@company.com",
      "roles": ["ROLE_ADMIN"]
    }
  },
  "timestamp": 1650000000000
}
```

### 用户登出

**POST** `/api/auth/logout`

#### 请求头
```
Authorization: Bearer <token>
```

#### 响应示例
```json
{
  "code": 200,
  "message": "登出成功",
  "data": null,
  "timestamp": 1650000000000
}
```

### 获取当前用户信息

**GET** `/api/auth/me`

#### 请求头
```
Authorization: Bearer <token>
```

#### 响应示例
```json
{
  "code": 200,
  "message": "获取成功",
  "data": {
    "id": 1,
    "username": "admin",
    "email": "admin@company.com",
    "roles": ["ROLE_ADMIN"],
    "permissions": ["user:read", "user:write"]
  },
  "timestamp": 1650000000000
}
```

## 📊 仪表盘接口

### 获取仪表盘概览数据

**GET** `/api/dashboard/overview`

#### 请求头
```
Authorization: Bearer <token>
```

#### 响应示例
```json
{
  "code": 200,
  "message": "获取成功",
  "data": {
    "totalEmployees": 156,
    "totalProducts": 2345,
    "totalOrders": 789,
    "totalRevenue": 1256789.50,
    "healthScore": 85,
    "healthStatus": "良好",
    "recentActivities": [
      {
        "id": 1,
        "type": "ORDER_CREATED",
        "description": "新订单 #ORD001 已创建",
        "timestamp": "2024-01-15T10:30:00"
      }
    ]
  },
  "timestamp": 1650000000000
}
```

### 获取KPI指标数据

**GET** `/api/dashboard/kpi`

#### 请求头
```
Authorization: Bearer <token>
```

#### 响应示例
```json
{
  "code": 200,
  "message": "获取成功",
  "data": {
    "salesMetrics": {
      "monthlyRevenue": 256890.75,
      "growthRate": 12.5,
      "targetCompletion": 85.2
    },
    "inventoryMetrics": {
      "totalStockValue": 567890.25,
      "turnoverRate": 3.2,
      "outOfStockItems": 5
    },
    "employeeMetrics": {
      "totalEmployees": 156,
      "attendanceRate": 96.8,
      "productivityScore": 88.5
    }
  },
  "timestamp": 1650000000000
}
```

### 获取库存预警数据

**GET** `/api/dashboard/inventory-alerts`

#### 请求头
```
Authorization: Bearer <token>
```

#### 响应示例
```json
{
  "code": 200,
  "message": "获取成功",
  "data": [
    {
      "id": 1,
      "productName": "笔记本电脑",
      "sku": "NB-001",
      "currentStock": 5,
      "minStockLevel": 10,
      "alertLevel": "HIGH",
      "alertMessage": "库存低于安全水平"
    }
  ],
  "timestamp": 1650000000000
}
```

## 🤖 AI决策接口

### 获取综合AI决策建议

**GET** `/api/ai/comprehensive-advice`

#### 请求头
```
Authorization: Bearer <token>
```

#### 响应示例
```json
{
  "code": 200,
  "message": "获取成功",
  "data": {
    "decisionType": "COMPREHENSIVE",
    "confidence": 0.85,
    "suggestions": [
      {
        "category": "INVENTORY",
        "title": "库存优化建议",
        "description": "建议调整笔记本电脑的安全库存水平",
        "impactLevel": "MEDIUM",
        "implementationTime": "1周",
        "expectedBenefit": "减少库存成本15%"
      }
    ],
    "riskAssessment": {
      "overallRisk": "LOW",
      "financialRisk": 0.2,
      "operationalRisk": 0.3
    },
    "priority": "HIGH"
  },
  "timestamp": 1650000000000
}
```

### 获取库存优化建议

**GET** `/api/ai/inventory-advice`

#### 请求头
```
Authorization: Bearer <token>
```

#### 响应示例
```json
{
  "code": 200,
  "message": "获取成功",
  "data": {
    "decisionType": "INVENTORY_OPTIMIZATION",
    "confidence": 0.92,
    "suggestions": [
      {
        "productName": "笔记本电脑",
        "currentStock": 50,
        "recommendedStock": 35,
        "reason": "销售趋势显示需求下降",
        "expectedSavings": 15000.00
      }
    ],
    "priority": "MEDIUM"
  },
  "timestamp": 1650000000000
}
```

### 获取财务优化建议

**GET** `/api/ai/financial-advice`

#### 请求头
```
Authorization: Bearer <token>
```

#### 响应示例
```json
{
  "code": 200,
  "message": "获取成功",
  "data": {
    "decisionType": "FINANCIAL_OPTIMIZATION",
    "confidence": 0.78,
    "suggestions": [
      {
        "area": "CASH_FLOW",
        "title": "现金流优化",
        "description": "建议缩短应收账款周期",
        "expectedImpact": "改善现金流20%"
      }
    ],
    "priority": "HIGH"
  },
  "timestamp": 1650000000000
}
```

## 👥 员工管理接口

### 获取员工列表

**GET** `/api/employees`

#### 查询参数
- `page` (可选): 页码，默认1
- `size` (可选): 每页大小，默认10
- `departmentId` (可选): 部门ID筛选
- `keyword` (可选): 关键词搜索

#### 请求头
```
Authorization: Bearer <token>
```

#### 响应示例
```json
{
  "code": 200,
  "message": "获取成功",
  "data": {
    "items": [
      {
        "id": 1,
        "employeeId": "EMP001",
        "name": "张三",
        "email": "zhangsan@company.com",
        "department": "技术部",
        "position": "高级工程师",
        "status": "ACTIVE"
      }
    ],
    "total": 156,
    "page": 1,
    "size": 10
  },
  "timestamp": 1650000000000
}
```

### 创建员工

**POST** `/api/employees`

#### 请求头
```
Authorization: Bearer <token>
Content-Type: application/json
```

#### 请求体
```json
{
  "employeeId": "EMP002",
  "name": "李四",
  "email": "lisi@company.com",
  "departmentId": 1,
  "position": "工程师"
}
```

#### 响应示例
```json
{
  "code": 200,
  "message": "创建成功",
  "data": {
    "id": 2,
    "employeeId": "EMP002",
    "name": "李四",
    "email": "lisi@company.com"
  },
  "timestamp": 1650000000000
}
```

### 更新员工信息

**PUT** `/api/employees/{id}`

#### 请求头
```
Authorization: Bearer <token>
Content-Type: application/json
```

#### 请求体
```json
{
  "name": "李四(更新)",
  "position": "高级工程师"
}
```

#### 响应示例
```json
{
  "code": 200,
  "message": "更新成功",
  "data": {
    "id": 2,
    "name": "李四(更新)",
    "position": "高级工程师"
  },
  "timestamp": 1650000000000
}
```

### 删除员工

**DELETE** `/api/employees/{id}`

#### 请求头
```
Authorization: Bearer <token>
```

#### 响应示例
```json
{
  "code": 200,
  "message": "删除成功",
  "data": null,
  "timestamp": 1650000000000
}
```

## 📦 产品管理接口

### 获取产品列表

**GET** `/api/products`

#### 查询参数
- `page` (可选): 页码，默认1
- `size` (可选): 每页大小，默认10
- `category` (可选): 产品分类筛选
- `keyword` (可选): 关键词搜索

#### 请求头
```
Authorization: Bearer <token>
```

#### 响应示例
```json
{
  "code": 200,
  "message": "获取成功",
  "data": {
    "items": [
      {
        "id": 1,
        "name": "笔记本电脑",
        "sku": "NB-001",
        "category": "电子产品",
        "unitPrice": 5999.00,
        "stockQuantity": 50,
        "status": "ACTIVE"
      }
    ],
    "total": 2345,
    "page": 1,
    "size": 10
  },
  "timestamp": 1650000000000
}
```

### 创建产品

**POST** `/api/products`

#### 请求头
```
Authorization: Bearer <token>
Content-Type: application/json
```

#### 请求体
```json
{
  "name": "智能手机",
  "sku": "PH-002",
  "category": "电子产品",
  "unitPrice": 3999.00,
  "costPrice": 3000.00,
  "minStockLevel": 20,
  "maxStockLevel": 500
}
```

#### 响应示例
```json
{
  "code": 200,
  "message": "创建成功",
  "data": {
    "id": 2,
    "name": "智能手机",
    "sku": "PH-002"
  },
  "timestamp": 1650000000000
}
```

## 📋 订单管理接口

### 获取订单列表

**GET** `/api/orders`

#### 查询参数
- `page` (可选): 页码，默认1
- `size` (可选): 每页大小，默认10
- `status` (可选): 订单状态筛选
- `startDate` (可选): 开始日期
- `endDate` (可选): 结束日期

#### 请求头
```
Authorization: Bearer <token>
```

#### 响应示例
```json
{
  "code": 200,
  "message": "获取成功",
  "data": {
    "items": [
      {
        "id": 1,
        "orderNumber": "ORD001",
        "customerName": "张三",
        "totalAmount": 11998.00,
        "status": "CONFIRMED",
        "orderDate": "2024-01-15",
        "items": [
          {
            "productName": "笔记本电脑",
            "quantity": 2,
            "unitPrice": 5999.00
          }
        ]
      }
    ],
    "total": 789,
    "page": 1,
    "size": 10
  },
  "timestamp": 1650000000000
}
```

### 创建订单

**POST** `/api/orders`

#### 请求头
```
Authorization: Bearer <token>
Content-Type: application/json
```

#### 请求体
```json
{
  "customerName": "李四",
  "customerEmail": "lisi@example.com",
  "items": [
    {
      "productId": 1,
      "quantity": 1,
      "unitPrice": 5999.00
    }
  ]
}
```

#### 响应示例
```json
{
  "code": 200,
  "message": "创建成功",
  "data": {
    "id": 2,
    "orderNumber": "ORD002",
    "totalAmount": 5999.00
  },
  "timestamp": 1650000000000
}
```

## 🏢 部门管理接口

### 获取部门列表

**GET** `/api/departments`

#### 请求头
```
Authorization: Bearer <token>
```

#### 响应示例
```json
{
  "code": 200,
  "message": "获取成功",
  "data": [
    {
      "id": 1,
      "name": "技术部",
      "code": "TECH",
      "description": "负责技术研发和创新",
      "parentId": null,
      "employeeCount": 45
    }
  ],
  "timestamp": 1650000000000
}
```

## 🔧 系统管理接口

### 获取系统健康状态

**GET** `/api/system/health`

#### 请求头
```
Authorization: Bearer <token>
```

#### 响应示例
```json
{
  "code": 200,
  "message": "系统运行正常",
  "data": {
    "status": "UP",
    "components": {
      "database": {
        "status": "UP",
        "details": "MySQL连接正常"
      },
      "redis": {
        "status": "UP",
        "details": "Redis连接正常"
      },
      "diskSpace": {
        "status": "UP",
        "details": "磁盘空间充足"
      }
    }
  },
  "timestamp": 1650000000000
}
```

## ⚠️ 错误码说明

| 错误码 | 说明 | 解决方案 |
|--------|------|----------|
| 200 | 成功 | - |
| 400 | 请求参数错误 | 检查请求参数格式 |
| 401 | 未授权 | 检查Token是否有效 |
| 403 | 权限不足 | 检查用户权限 |
| 404 | 资源不存在 | 检查资源ID是否正确 |
| 500 | 服务器内部错误 | 联系系统管理员 |
| 10001 | 用户不存在 | 检查用户名是否正确 |
| 10002 | 密码错误 | 检查密码是否正确 |
| 10003 | 账号已禁用 | 联系管理员启用账号 |

## 🔄 接口版本管理

- **v1**: 当前稳定版本
- 向后兼容，新增字段不会影响现有功能
- 重大变更会发布新版本并保持旧版本一段时间

## 📝 使用建议

1. **认证**: 所有接口都需要Bearer Token认证
2. **分页**: 列表接口都支持分页查询
3. **错误处理**: 统一错误码和消息格式
4. **数据验证**: 客户端和服务端都需要进行数据验证
5. **性能**: 大数据量查询建议使用分页和筛选条件

---

**注意**: 本文档基于当前API版本，实际接口可能有所调整，请以Swagger文档为准。