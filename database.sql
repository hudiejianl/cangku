-- ====================================
-- 仓库管理系统数据库创建脚本
-- ====================================

-- 1. 创建数据库
DROP DATABASE IF EXISTS cangku;
CREATE DATABASE cangku CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE cangku;

-- ====================================
-- 2. 用户表
-- ====================================
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `username` VARCHAR(50) NOT NULL COMMENT '用户名',
    `password` VARCHAR(255) NOT NULL COMMENT '密码（加密存储）',
    `real_name` VARCHAR(50) DEFAULT NULL COMMENT '真实姓名',
    `phone` VARCHAR(20) DEFAULT NULL COMMENT '手机号码',
    `email` VARCHAR(100) DEFAULT NULL COMMENT '邮箱地址',
    `role` VARCHAR(20) DEFAULT 'user' COMMENT '角色：user-普通用户，admin-管理员',
    `status` TINYINT DEFAULT 1 COMMENT '状态：0-禁用，1-启用',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_username` (`username`),
    KEY `idx_phone` (`phone`),
    KEY `idx_email` (`email`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- ====================================
-- 3. 仓库表
-- ====================================
DROP TABLE IF EXISTS `warehouse`;
CREATE TABLE `warehouse` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `name` VARCHAR(100) NOT NULL COMMENT '仓库名称',
    `code` VARCHAR(50) NOT NULL COMMENT '仓库编码',
    `address` VARCHAR(255) DEFAULT NULL COMMENT '仓库地址',
    `manager` VARCHAR(50) DEFAULT NULL COMMENT '负责人',
    `phone` VARCHAR(20) DEFAULT NULL COMMENT '联系电话',
    `capacity` DECIMAL(10,2) DEFAULT NULL COMMENT '仓库容量（平方米）',
    `status` TINYINT DEFAULT 1 COMMENT '状态：0-停用，1-启用',
    `remark` VARCHAR(500) DEFAULT NULL COMMENT '备注',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_code` (`code`),
    KEY `idx_name` (`name`),
    KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='仓库表';

-- ====================================
-- 4. 物资表
-- ====================================
DROP TABLE IF EXISTS `material`;
CREATE TABLE `material` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `name` VARCHAR(100) NOT NULL COMMENT '物资名称',
    `code` VARCHAR(50) NOT NULL COMMENT '物资编码',
    `category` VARCHAR(50) DEFAULT NULL COMMENT '物资分类',
    `unit` VARCHAR(20) DEFAULT NULL COMMENT '计量单位',
    `price` DECIMAL(10,2) DEFAULT NULL COMMENT '单价',
    `specification` VARCHAR(200) DEFAULT NULL COMMENT '规格型号',
    `supplier` VARCHAR(100) DEFAULT NULL COMMENT '供应商',
    `min_stock` INT DEFAULT 0 COMMENT '最低库存预警值',
    `remark` VARCHAR(500) DEFAULT NULL COMMENT '备注',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_code` (`code`),
    KEY `idx_name` (`name`),
    KEY `idx_category` (`category`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='物资表';

-- ====================================
-- 5. 库存表
-- ====================================
DROP TABLE IF EXISTS `inventory`;
CREATE TABLE `inventory` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `warehouse_id` BIGINT NOT NULL COMMENT '仓库ID',
    `material_id` BIGINT NOT NULL COMMENT '物资ID',
    `quantity` INT DEFAULT 0 COMMENT '库存数量',
    `location` VARCHAR(50) DEFAULT NULL COMMENT '存放位置',
    `last_inbound_time` DATETIME DEFAULT NULL COMMENT '最后入库时间',
    `last_outbound_time` DATETIME DEFAULT NULL COMMENT '最后出库时间',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_warehouse_material` (`warehouse_id`, `material_id`),
    KEY `idx_warehouse_id` (`warehouse_id`),
    KEY `idx_material_id` (`material_id`),
    KEY `idx_quantity` (`quantity`),
    CONSTRAINT `fk_inventory_warehouse` FOREIGN KEY (`warehouse_id`) REFERENCES `warehouse` (`id`) ON DELETE CASCADE,
    CONSTRAINT `fk_inventory_material` FOREIGN KEY (`material_id`) REFERENCES `material` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='库存表';

-- ====================================
-- 6. 入库单主表
-- ====================================
DROP TABLE IF EXISTS `inbound_order`;
CREATE TABLE `inbound_order` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `order_no` VARCHAR(50) NOT NULL COMMENT '入库单号',
    `warehouse_id` BIGINT NOT NULL COMMENT '仓库ID',
    `type` VARCHAR(20) DEFAULT NULL COMMENT '入库类型：采购入库、退货入库、调拨入库等',
    `supplier` VARCHAR(100) DEFAULT NULL COMMENT '供应商',
    `total_amount` DECIMAL(12,2) DEFAULT 0.00 COMMENT '总金额',
    `status` TINYINT DEFAULT 0 COMMENT '状态：0-待入库，1-已入库',
    `operator` VARCHAR(50) DEFAULT NULL COMMENT '操作员',
    `inbound_time` DATETIME DEFAULT NULL COMMENT '入库时间',
    `remark` VARCHAR(500) DEFAULT NULL COMMENT '备注',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_order_no` (`order_no`),
    KEY `idx_warehouse_id` (`warehouse_id`),
    KEY `idx_status` (`status`),
    KEY `idx_create_time` (`create_time`),
    CONSTRAINT `fk_inbound_warehouse` FOREIGN KEY (`warehouse_id`) REFERENCES `warehouse` (`id`) ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='入库单主表';

-- ====================================
-- 7. 入库单明细表
-- ====================================
DROP TABLE IF EXISTS `inbound_item`;
CREATE TABLE `inbound_item` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `order_id` BIGINT NOT NULL COMMENT '入库单ID',
    `material_id` BIGINT NOT NULL COMMENT '物资ID',
    `quantity` INT NOT NULL COMMENT '入库数量',
    `price` DECIMAL(10,2) DEFAULT NULL COMMENT '单价',
    `amount` DECIMAL(12,2) DEFAULT NULL COMMENT '金额',
    `production_date` DATE DEFAULT NULL COMMENT '生产日期',
    `expiry_date` DATE DEFAULT NULL COMMENT '过期日期',
    `remark` VARCHAR(500) DEFAULT NULL COMMENT '备注',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`),
    KEY `idx_order_id` (`order_id`),
    KEY `idx_material_id` (`material_id`),
    CONSTRAINT `fk_inbound_item_order` FOREIGN KEY (`order_id`) REFERENCES `inbound_order` (`id`) ON DELETE CASCADE,
    CONSTRAINT `fk_inbound_item_material` FOREIGN KEY (`material_id`) REFERENCES `material` (`id`) ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='入库单明细表';

-- ====================================
-- 8. 出库单主表
-- ====================================
DROP TABLE IF EXISTS `outbound_order`;
CREATE TABLE `outbound_order` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `order_no` VARCHAR(50) NOT NULL COMMENT '出库单号',
    `warehouse_id` BIGINT NOT NULL COMMENT '仓库ID',
    `type` VARCHAR(20) DEFAULT NULL COMMENT '出库类型：销售出库、领用出库、调拨出库等',
    `department` VARCHAR(100) DEFAULT NULL COMMENT '领用部门',
    `recipient` VARCHAR(50) DEFAULT NULL COMMENT '领用人',
    `status` TINYINT DEFAULT 0 COMMENT '状态：0-待出库，1-已出库',
    `operator` VARCHAR(50) DEFAULT NULL COMMENT '操作员',
    `outbound_time` DATETIME DEFAULT NULL COMMENT '出库时间',
    `remark` VARCHAR(500) DEFAULT NULL COMMENT '备注',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_order_no` (`order_no`),
    KEY `idx_warehouse_id` (`warehouse_id`),
    KEY `idx_status` (`status`),
    KEY `idx_create_time` (`create_time`),
    CONSTRAINT `fk_outbound_warehouse` FOREIGN KEY (`warehouse_id`) REFERENCES `warehouse` (`id`) ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='出库单主表';

-- ====================================
-- 9. 出库单明细表
-- ====================================
DROP TABLE IF EXISTS `outbound_item`;
CREATE TABLE `outbound_item` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `order_id` BIGINT NOT NULL COMMENT '出库单ID',
    `material_id` BIGINT NOT NULL COMMENT '物资ID',
    `quantity` INT NOT NULL COMMENT '出库数量',
    `remark` VARCHAR(500) DEFAULT NULL COMMENT '备注',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`),
    KEY `idx_order_id` (`order_id`),
    KEY `idx_material_id` (`material_id`),
    CONSTRAINT `fk_outbound_item_order` FOREIGN KEY (`order_id`) REFERENCES `outbound_order` (`id`) ON DELETE CASCADE,
    CONSTRAINT `fk_outbound_item_material` FOREIGN KEY (`material_id`) REFERENCES `material` (`id`) ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='出库单明细表';


-- ====================================
-- 11. 创建视图（可选）
-- ====================================

-- 库存详情视图（关联仓库和物资信息）
CREATE OR REPLACE VIEW `v_inventory_detail` AS
SELECT 
    i.id,
    i.warehouse_id,
    w.name AS warehouse_name,
    w.code AS warehouse_code,
    i.material_id,
    m.name AS material_name,
    m.code AS material_code,
    m.category AS material_category,
    m.unit AS material_unit,
    m.price AS material_price,
    i.quantity,
    i.location,
    i.last_inbound_time,
    i.last_outbound_time,
    m.min_stock,
    CASE 
        WHEN i.quantity <= m.min_stock THEN '库存不足'
        WHEN i.quantity <= m.min_stock * 1.5 THEN '库存预警'
        ELSE '库存正常'
    END AS stock_status
FROM inventory i
LEFT JOIN warehouse w ON i.warehouse_id = w.id
LEFT JOIN material m ON i.material_id = m.id;

-- 入库单详情视图
CREATE OR REPLACE VIEW `v_inbound_order_detail` AS
SELECT 
    io.id,
    io.order_no,
    io.warehouse_id,
    w.name AS warehouse_name,
    io.type,
    io.supplier,
    io.total_amount,
    io.status,
    CASE io.status
        WHEN 0 THEN '待入库'
        WHEN 1 THEN '已入库'
        ELSE '未知'
    END AS status_text,
    io.operator,
    io.inbound_time,
    io.remark,
    io.create_time
FROM inbound_order io
LEFT JOIN warehouse w ON io.warehouse_id = w.id;

-- 出库单详情视图
CREATE OR REPLACE VIEW `v_outbound_order_detail` AS
SELECT 
    oo.id,
    oo.order_no,
    oo.warehouse_id,
    w.name AS warehouse_name,
    oo.type,
    oo.department,
    oo.recipient,
    oo.status,
    CASE oo.status
        WHEN 0 THEN '待出库'
        WHEN 1 THEN '已出库'
        ELSE '未知'
    END AS status_text,
    oo.operator,
    oo.outbound_time,
    oo.remark,
    oo.create_time
FROM outbound_order oo
LEFT JOIN warehouse w ON oo.warehouse_id = w.id;

-- ====================================
-- 12. 创建索引优化（已在建表时创建）
-- ====================================

-- ====================================
-- 完成！
-- ====================================
-- 数据库创建完成，包含：
-- 1. 9张业务表（user, warehouse, material, inventory, inbound_order, inbound_item, outbound_order, outbound_item）
-- 2. 初始测试数据
-- 3. 3个视图（库存详情、入库单详情、出库单详情）
-- 4. 完整的索引和外键约束
-- ====================================
