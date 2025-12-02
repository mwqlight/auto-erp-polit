-- Auto ERP 数据库初始化脚本
-- 创建默认用户数据

USE auto_erp;

-- 插入默认用户数据
INSERT INTO user (id, username, password, email, phone, avatar, user_type, status, create_time, update_time) 
VALUES 
(1, 'admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVsVWq', 'admin@enterprise.com', '13800138000', '/avatar/admin.png', 2, 1, NOW(), NOW()),
(2, 'manager', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVsVWq', 'manager@enterprise.com', '13800138001', '/avatar/manager.png', 1, 1, NOW(), NOW()),
(3, 'user', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVsVWq', 'user@enterprise.com', '13800138002', '/avatar/user.png', 0, 1, NOW(), NOW());

-- 插入默认角色数据
INSERT INTO role (id, role_name, role_code, description, status, create_time, update_time)
VALUES 
(1, '超级管理员', 'SUPER_ADMIN', '系统最高权限管理员', 1, NOW(), NOW()),
(2, '管理员', 'ADMIN', '系统管理员', 1, NOW(), NOW()),
(3, '普通用户', 'USER', '普通系统用户', 1, NOW(), NOW());

-- 插入用户角色关联数据
INSERT INTO user_role (user_id, role_id, create_time)
VALUES 
(1, 1, NOW()),
(2, 2, NOW()),
(3, 3, NOW());

-- 插入权限数据
INSERT INTO permission (id, permission_name, permission_code, description, resource_type, resource_path, status, create_time, update_time)
VALUES 
(1, '用户管理', 'USER_MANAGE', '用户管理权限', 'MENU', '/user', 1, NOW(), NOW()),
(2, '角色管理', 'ROLE_MANAGE', '角色管理权限', 'MENU', '/role', 1, NOW(), NOW()),
(3, '权限管理', 'PERMISSION_MANAGE', '权限管理权限', 'MENU', '/permission', 1, NOW(), NOW()),
(4, '系统设置', 'SYSTEM_SETTING', '系统设置权限', 'MENU', '/system', 1, NOW(), NOW()),
(5, '数据查看', 'DATA_VIEW', '数据查看权限', 'MENU', '/dashboard', 1, NOW(), NOW());

-- 插入角色权限关联数据
INSERT INTO role_permission (role_id, permission_id, create_time)
VALUES 
(1, 1, NOW()),
(1, 2, NOW()),
(1, 3, NOW()),
(1, 4, NOW()),
(1, 5, NOW()),
(2, 1, NOW()),
(2, 5, NOW()),
(3, 5, NOW());

-- 插入部门数据
INSERT INTO department (id, dept_name, dept_code, parent_id, leader_id, phone, email, status, create_time, update_time)
VALUES 
(1, '总部', 'HEADQUARTERS', 0, 1, '010-12345678', 'headquarters@enterprise.com', 1, NOW(), NOW()),
(2, '技术部', 'TECHNOLOGY', 1, 2, '010-12345679', 'tech@enterprise.com', 1, NOW(), NOW()),
(3, '销售部', 'SALES', 1, 3, '010-12345680', 'sales@enterprise.com', 1, NOW(), NOW());

-- 更新用户部门信息
UPDATE user SET department_id = 1 WHERE id = 1;
UPDATE user SET department_id = 2 WHERE id = 2;
UPDATE user SET department_id = 3 WHERE id = 3;

COMMIT;