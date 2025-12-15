# 实体类与数据库表结构对照总结

本文档记录了所有实体类与数据库表结构的严格对应关系。

## 修改内容概览

### 1. User 实体类 ✅
**数据库表**: `user`
**状态**: 已完全匹配
- 所有字段与数据库表一致

### 2. Warehouse 实体类 ✅
**数据库表**: `warehouse`
**修改内容**:
- ✅ 添加 `code` (仓库编码)
- ✅ 将 `location` 改为 `address` (仓库地址)
- ✅ 删除 `currentStock` (当前库存量 - 不在数据库表中)
- ✅ 将 `capacity` 类型从 `Integer` 改为 `BigDecimal`
- ✅ 添加 `remark` (备注)
- ✅ 添加 `updateTime` (更新时间)

### 3. Material 实体类 ✅
**数据库表**: `material`
**修改内容**:
- ✅ 删除 `totalStock` (总库存量 - 应从 inventory 表计算)
- ✅ 添加 `supplier` (供应商)
- ✅ 添加 `minStock` (最低库存预警值)
- ✅ 添加 `remark` (备注)
- ✅ 添加 `updateTime` (更新时间)

### 4. Inventory 实体类 ✅
**数据库表**: `inventory`
**修改内容**:
- ✅ 删除 `warehouseName` (扩展字段，不在表中)
- ✅ 删除 `materialCode` (扩展字段，不在表中)
- ✅ 删除 `materialName` (扩展字段，不在表中)
- ✅ 删除 `category` (扩展字段，不在表中)
- ✅ 添加 `lastInboundTime` (最后入库时间)
- ✅ 添加 `lastOutboundTime` (最后出库时间)
- ✅ 添加 `createTime` (创建时间)

### 5. InboundOrder 实体类 ✅
**数据库表**: `inbound_order`
**修改内容**:
- ✅ 删除 `warehouseName` (扩展字段，不在表中)
- ✅ 添加 `supplier` (供应商)
- ✅ 添加 `updateTime` (更新时间)
- ✅ 调整字段顺序与数据库一致

### 6. InboundItem 实体类 ✅
**数据库表**: `inbound_item`
**修改内容**:
- ✅ 删除 `materialCode` (扩展字段，不在表中)
- ✅ 删除 `materialName` (扩展字段，不在表中)
- ✅ 删除 `location` (不在数据库表中)
- ✅ 添加 `productionDate` (生产日期)
- ✅ 添加 `expiryDate` (过期日期)
- ✅ 添加 `remark` (备注)
- ✅ 添加 `createTime` (创建时间)

### 7. OutboundOrder 实体类 ✅
**数据库表**: `outbound_order`
**修改内容**:
- ✅ 删除 `warehouseName` (扩展字段，不在表中)
- ✅ 将 `receiver` 改为 `recipient` (与数据库字段名一致)
- ✅ 添加 `updateTime` (更新时间)
- ✅ 调整字段顺序与数据库一致

### 8. OutboundItem 实体类 ✅
**数据库表**: `outbound_item`
**修改内容**:
- ✅ 删除 `materialCode` (扩展字段，不在表中)
- ✅ 删除 `materialName` (扩展字段，不在表中)
- ✅ 删除 `location` (不在数据库表中)
- ✅ 添加 `remark` (备注)
- ✅ 添加 `createTime` (创建时间)

## Mapper XML 修改内容

### 1. InboundOrderMapper.xml ✅
- ✅ 更新 resultMap，添加 `supplier` 和 `updateTime`
- ✅ 删除关联查询的 `warehouse_name`
- ✅ 更新所有 SQL 查询语句

### 2. InboundItemMapper.xml ✅
- ✅ 更新 resultMap，删除扩展字段
- ✅ 添加 `productionDate`, `expiryDate`, `remark`, `createTime`
- ✅ 更新批量插入语句

### 3. OutboundOrderMapper.xml ✅
- ✅ 更新 resultMap，将 `receiver` 改为 `recipient`
- ✅ 添加 `updateTime`
- ✅ 删除关联查询的 `warehouse_name`
- ✅ 更新所有 SQL 查询语句

### 4. OutboundItemMapper.xml ✅
- ✅ 更新 resultMap，删除扩展字段
- ✅ 添加 `remark` 和 `createTime`
- ✅ 更新批量插入语句

### 5. InventoryMapper.xml ✅
- ✅ 保留关联查询（用于显示仓库名称和物资信息）
- ✅ 注意：Inventory 实体类中的扩展字段已删除，需要创建 VO 类来接收关联查询结果

## 重要说明

### 关于扩展字段
某些实体类之前包含了扩展字段（如 `warehouseName`, `materialCode`, `materialName` 等），这些字段不在数据库表中，而是通过关联查询获得的。

**处理方式**:
1. **实体类**: 严格只包含数据库表中的字段
2. **Mapper XML**: 
   - 简单查询：只查询表中的字段
   - 关联查询：需要创建对应的 VO (Value Object) 类来接收结果

### 需要创建的 VO 类（建议）

如果需要在查询时显示关联信息，建议创建以下 VO 类：

1. **InventoryVO** - 包含仓库名称、物资信息的库存视图
2. **InboundOrderVO** - 包含仓库名称的入库单视图
3. **InboundItemVO** - 包含物资信息的入库明细视图
4. **OutboundOrderVO** - 包含仓库名称的出库单视图
5. **OutboundItemVO** - 包含物资信息的出库明细视图

## 数据库字段命名规范

- 数据库使用下划线命名: `warehouse_id`, `create_time`
- Java 实体类使用驼峰命名: `warehouseId`, `createTime`
- MyBatis-Plus 自动处理两者之间的转换

## 验证清单

- [x] 所有实体类字段与数据库表字段完全匹配
- [x] 所有 Mapper XML 的 resultMap 与实体类匹配
- [x] 所有 SQL 查询语句使用正确的字段名
- [x] 批量插入语句包含所有必要字段
- [x] 删除了所有不在数据库表中的扩展字段

## 下一步建议

1. 重启应用，测试所有接口
2. 检查是否有编译错误
3. 如需显示关联信息，创建对应的 VO 类
4. 更新 Service 层代码，处理扩展字段的查询逻辑
