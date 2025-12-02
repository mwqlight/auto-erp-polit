-- 创建数据库用户
CREATE USER IF NOT EXISTS 'erp_user'@'%' IDENTIFIED BY 'erp_password';
GRANT ALL PRIVILEGES ON auto_erp.* TO 'erp_user'@'%';
FLUSH PRIVILEGES;

-- 使用数据库
USE auto_erp;

-- 创建部门表
CREATE TABLE IF NOT EXISTS departments (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    code VARCHAR(50) UNIQUE NOT NULL,
    description TEXT,
    parent_id BIGINT,
    manager_id BIGINT,
    status TINYINT DEFAULT 1,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (parent_id) REFERENCES departments(id)
);

-- 创建员工表
CREATE TABLE IF NOT EXISTS employees (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    employee_id VARCHAR(50) UNIQUE NOT NULL,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    phone VARCHAR(20),
    department_id BIGINT,
    position VARCHAR(100),
    salary DECIMAL(10,2),
    hire_date DATE,
    status TINYINT DEFAULT 1,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (department_id) REFERENCES departments(id)
);

-- 创建产品表
CREATE TABLE IF NOT EXISTS products (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(200) NOT NULL,
    sku VARCHAR(100) UNIQUE NOT NULL,
    category VARCHAR(100),
    description TEXT,
    unit_price DECIMAL(10,2),
    cost_price DECIMAL(10,2),
    stock_quantity INT DEFAULT 0,
    min_stock_level INT DEFAULT 10,
    max_stock_level INT DEFAULT 1000,
    status TINYINT DEFAULT 1,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 创建库存记录表
CREATE TABLE IF NOT EXISTS inventory_records (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    product_id BIGINT NOT NULL,
    warehouse_location VARCHAR(100),
    quantity_change INT NOT NULL,
    current_quantity INT NOT NULL,
    transaction_type ENUM('IN', 'OUT', 'ADJUST') NOT NULL,
    reference_number VARCHAR(100),
    notes TEXT,
    created_by BIGINT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (product_id) REFERENCES products(id),
    FOREIGN KEY (created_by) REFERENCES employees(id)
);

-- 创建订单表
CREATE TABLE IF NOT EXISTS orders (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    order_number VARCHAR(100) UNIQUE NOT NULL,
    customer_name VARCHAR(200) NOT NULL,
    customer_email VARCHAR(100),
    customer_phone VARCHAR(20),
    total_amount DECIMAL(10,2),
    status ENUM('PENDING', 'CONFIRMED', 'SHIPPED', 'DELIVERED', 'CANCELLED') DEFAULT 'PENDING',
    order_date DATE,
    delivery_date DATE,
    notes TEXT,
    created_by BIGINT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (created_by) REFERENCES employees(id)
);

-- 创建订单项表
CREATE TABLE IF NOT EXISTS order_items (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    order_id BIGINT NOT NULL,
    product_id BIGINT NOT NULL,
    quantity INT NOT NULL,
    unit_price DECIMAL(10,2),
    total_price DECIMAL(10,2),
    FOREIGN KEY (order_id) REFERENCES orders(id) ON DELETE CASCADE,
    FOREIGN KEY (product_id) REFERENCES products(id)
);

-- 插入示例数据
INSERT IGNORE INTO departments (id, name, code, description) VALUES 
(1, '技术部', 'TECH', '负责技术研发和创新'),
(2, '销售部', 'SALES', '负责产品销售和市场拓展'),
(3, '财务部', 'FINANCE', '负责财务管理和资金运作'),
(4, '人力资源部', 'HR', '负责人才招聘和员工管理');

INSERT IGNORE INTO employees (id, employee_id, name, email, phone, department_id, position) VALUES 
(1, 'EMP001', '张三', 'zhangsan@company.com', '13800138001', 1, '高级工程师'),
(2, 'EMP002', '李四', 'lisi@company.com', '13800138002', 2, '销售经理'),
(3, 'EMP003', '王五', 'wangwu@company.com', '13800138003', 3, '财务主管'),
(4, 'EMP004', '赵六', 'zhaoliu@company.com', '13800138004', 1, '前端工程师');

INSERT IGNORE INTO products (id, name, sku, category, unit_price, cost_price, stock_quantity) VALUES 
(1, '笔记本电脑', 'NB-001', '电子产品', 5999.00, 4500.00, 50),
(2, '智能手机', 'PH-001', '电子产品', 3999.00, 3000.00, 100),
(3, '办公桌', 'OF-001', '办公家具', 899.00, 600.00, 30),
(4, '会议椅', 'OF-002', '办公家具', 299.00, 200.00, 80);

-- 创建索引以提高查询性能
CREATE INDEX idx_departments_parent_id ON departments(parent_id);
CREATE INDEX idx_employees_department_id ON employees(department_id);
CREATE INDEX idx_products_category ON products(category);
CREATE INDEX idx_inventory_records_product_id ON inventory_records(product_id);
CREATE INDEX idx_orders_status ON orders(status);
CREATE INDEX idx_order_items_order_id ON order_items(order_id);