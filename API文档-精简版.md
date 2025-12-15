# 仓库管理系统 API 接口文档

## 1. 概述

### 1.1 项目简介
本系统为供应部门仓库管理系统，主要实现物资的入库、出库、库存管理等核心功能。

### 1.2 接口规范
- **Base URL**: `http://localhost:8080/api`
- **数据格式**: JSON
- **字符编码**: UTF-8

### 1.3 通用响应格式
```json
{
  "code": 200,
  "message": "操作成功",
  "data": {}
}
```

**响应码说明**：
- `200`: 操作成功
- `400`: 请求参数错误
- `404`: 资源不存在
- `500`: 服务器内部错误

---

## 2. 用户认证模块

### 2.1 用户注册
**接口地址**: `POST /auth/register`

**请求体**:
```json
{
  "username": "zhangsan",
  "password": "123456",
  "realName": "张三",
  "phone": "13800138000",
  "email": "zhangsan@example.com",
  "role": "user"
}
```

**请求参数说明**:

| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| username | string | 是 | 用户名，4-20位字符 |
| password | string | 是 | 密码，6-20位字符 |
| realName | string | 是 | 真实姓名 |
| phone | string | 是 | 手机号码 |
| email | string | 否 | 邮箱地址 |
| role | string | 否 | 角色：user-普通用户，admin-管理员，默认user |

**响应示例**:
```json
{
    "code": 200,
    "message": "注册成功",
    "data": {
        "realName": "张三",
        "userId": 7,
        "username": "testuser001"
    }
}
```

**错误响应示例**:
```json
{
  "code": 400,
  "message": "用户名已存在"
}
```

### 2.2 用户登录
**接口地址**: `POST /auth/login`

**请求体**:
```json
{
  "username": "zhangsan",
  "password": "123456"
}
```

**请求参数说明**:
| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| username | string | 是 | 用户名 |
| password | string | 是 | 密码 |

**响应示例**:

```json
{
    "code": 200,
    "message": "登录成功",
    "data": {
        "userId": 7,
        "username": "testuser001",
        "realName": "张三",
        "role": "user",
        "token": "eyJhbGciOiJIUzI1NiJ9.eyJ1c2VySWQiOjcsInVzZXJuYW1lIjoidGVzdHVzZXIwMDEiLCJzdWIiOiJ0ZXN0dXNlcjAwMSIsImlhdCI6MTc2MjcwMTkyNywiZXhwIjoxNzYyNzg4MzI3fQ.lQCJpXpmk0FWIUwuVZolgkUWCWa-TAeNSG8G50H4Y7A",
        "tokenExpire": "2025-11-10 23:25:27"
    }
}
```

**错误响应示例**:
```json
{
  "code": 401,
  "message": "用户名或密码错误"
}
```

**注意事项**:
- 登录成功后返回token，后续请求需在Header中携带：`Authorization: Bearer {token}`
- token有效期为24小时

### 2.3 用户登出
**接口地址**: `POST /auth/logout`

**请求头**:
```
Authorization: Bearer {token}
```

**响应示例**:
```json
{
  "code": 200,
  "message": "登出成功"
}
```

### 2.4 获取当前用户信息
**接口地址**: `GET /auth/userinfo`

**请求头**:
```
Authorization: Bearer {token}
```

**响应示例**:
```json
{
    "code": 200,
    "message": "查询成功",
    "data": {
        "id": 7,
        "username": "testuser001",
        "password": null,
        "realName": "张三",
        "phone": "13800138000",
        "email": "zhangsan@example.com",
        "role": "user",
        "status": 1,
        "createTime": "2025-11-09 23:24:47",
        "updateTime": "2025-11-09 23:24:47"
    }
}
```

### 2.5 修改密码
**接口地址**: `PUT /auth/password`

**请求头**:
```
Authorization: Bearer {token}
```

**请求体**:
```json
{
  "oldPassword": "123456",
  "newPassword": "654321",
}
```

**请求参数说明**:
| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| oldPassword | string | 是 | 原密码 |
| newPassword | string | 是 | 新密码，6-20位字符 |

**响应示例**:
```json
{
  "code": 200,
  "message": "密码修改成功"
}
```

**错误响应示例**:
```json
{
  "code": 400,
  "message": "原密码错误"
}
```

---

## 3. 仓库管理模块

### 3.1 获取仓库列表
**接口地址**: `GET /warehouses`

**请求参数**:
| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| page | int | 否 | 页码，默认1 |
| size | int | 否 | 每页数量，默认10 |
| name | string | 否 | 仓库名称（模糊查询） |

**响应示例**:
```json
{
    "code": 200,
    "message": "查询成功",
    "data": {
        "total": 6,
        "list": [
            {
                "id": 1,
                "name": "北京中心仓库",
                "code": "WH001",
                "address": "北京市朝阳区建国路88号",
                "manager": "张三",
                "phone": "010-88888888",
                "capacity": 2000.00,
                "status": 1,
                "remark": "主要仓库，负责华北地区物资存储",
                "createTime": "2025-11-09 23:21:03",
                "updateTime": "2025-11-09 23:21:03"
            },
            {
                "id": 2,
                "name": "上海分仓库",
                "code": "WH002",
                "address": "上海市浦东新区世纪大道200号",
                "manager": "李四",
                "phone": "021-66666666",
                "capacity": 1500.00,
                "status": 1,
                "remark": "华东地区主要仓库",
                "createTime": "2025-11-09 23:21:03",
                "updateTime": "2025-11-09 23:21:03"
            },
            {
                "id": 3,
                "name": "广州分仓库",
                "code": "WH003",
                "address": "广州市天河区天河路123号",
                "manager": "王五",
                "phone": "020-99999999",
                "capacity": 1200.00,
                "status": 1,
                "remark": "华南地区主要仓库",
                "createTime": "2025-11-09 23:21:03",
                "updateTime": "2025-11-09 23:21:03"
            },
            {
                "id": 4,
                "name": "成都分仓库",
                "code": "WH004",
                "address": "成都市武侯区人民南路456号",
                "manager": "赵六",
                "phone": "028-77777777",
                "capacity": 1000.00,
                "status": 1,
                "remark": "西南地区主要仓库",
                "createTime": "2025-11-09 23:21:03",
                "updateTime": "2025-11-09 23:21:03"
            },
            {
                "id": 5,
                "name": "深圳分仓库",
                "code": "WH005",
                "address": "深圳市南山区科技园南路789号",
                "manager": "孙七",
                "phone": "0755-55555555",
                "capacity": 1800.00,
                "status": 1,
                "remark": "深圳地区仓库",
                "createTime": "2025-11-09 23:21:03",
                "updateTime": "2025-11-09 23:21:03"
            },
            {
                "id": 6,
                "name": "杭州临时仓库",
                "code": "WH006",
                "address": "杭州市西湖区文一路321号",
                "manager": "周八",
                "phone": "0571-44444444",
                "capacity": 500.00,
                "status": 0,
                "remark": "临时仓库，已停用",
                "createTime": "2025-11-09 23:21:03",
                "updateTime": "2025-11-09 23:21:03"
            }
        ]
    }
}
```

### 3.2 获取仓库详情
**接口地址**: `GET /warehouses/{id}`

**路径参数**:
| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| id | long | 是 | 仓库ID |

**响应示例**:
```json
{
    "code": 200,
    "message": "查询成功",
    "data": {
        "id": 1,
        "name": "北京中心仓库",
        "code": "WH001",
        "address": "北京市朝阳区建国路88号",
        "manager": "张三",
        "phone": "010-88888888",
        "capacity": 2000.00,
        "status": 1,
        "remark": "主要仓库，负责华北地区物资存储",
        "createTime": "2025-11-09 23:21:03",
        "updateTime": "2025-11-09 23:21:03"
    }
}
```

### 3.3 搜索仓库
**接口地址**: `GET /warehouses/search`

**请求参数**:
| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| page | int | 否 | 页码，默认1 |
| size | int | 否 | 每页数量，默认10 |
| keyword | string | 否 | 关键词（搜索仓库名称、位置、管理员） |
| status | int | 否 | 状态：0-停用，1-启用 |
| location | string | 否 | 位置（模糊查询） |

**响应示例**:
```json
{
  "code": 200,
  "message": "查询成功",
  "data": {
    "total": 2,
    "list": [
      {
        "id": 1,
        "name": "北京中心仓库",
        "code": "WH001",
        "address": "北京市朝阳区建国路88号",
        "manager": "张三",
        "phone": "010-88888888",
        "capacity": 2000.00,
        "status": 1,
        "remark": "主要仓库，负责华北地区物资存储",
        "createTime": "2025-11-09 23:21:03",
        "updateTime": "2025-11-09 23:21:03"
      }
    ]
  }
}
```

### 3.4 新增仓库
**接口地址**: `POST /warehouses`

**请求体**:
```json
{
  "name": "二号仓库",
  "location": "上海市浦东新区",
  "capacity": 8000,
  "manager": "李四",
  "phone": "13900139000"，
    
}
```

**响应示例**:
```json
{
  "code": 200,
  "message": "新增成功",
  "data": {
    "id": 2
  }
}
```

### 3.5 修改仓库信息
**接口地址**: `PUT /warehouses/{id}`

**路径参数**:
| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| id | long | 是 | 仓库ID |

**请求体**:
```json
{
  "name": "二号仓库",
  "location": "上海市浦东新区",
  "capacity": 12000,
  "manager": "李四",
  "phone": "13900139000",
  "status": 1
}
```

**响应示例**:
```json
{
  "code": 200,
  "message": "修改成功"
}
```

### 3.6 删除仓库
**接口地址**: `DELETE /warehouses/{id}`

**路径参数**:
| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| id | long | 是 | 仓库ID |

**响应示例**:
```json
{
  "code": 200,
  "message": "删除成功"
}
```

**注意事项**:
- 删除仓库前需确保该仓库下没有库存记录
- 删除仓库前需确保该仓库没有未完成的入库/出库单

---

## 4. 物资管理模块

### 4.1 获取物资列表
**接口地址**: `GET /materials`

**请求参数**:
| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| page | int | 否 | 页码，默认1 |
| size | int | 否 | 每页数量，默认10 |
| name | string | 否 | 物资名称（模糊查询） |
| category | string | 否 | 物资分类 |

**响应示例**:
```json
{
    "code": 200,
    "message": "查询成功",
    "data": {
        "total": 30,
        "list": [
            {
                "id": 11,
                "code": "MAT011",
                "name": "显示器",
                "category": "电子设备",
                "unit": "台",
                "specification": "27寸/2K分辨率/IPS屏",
                "price": 1200.00,
                "supplier": "戴尔中国",
                "minStock": 15,
                "remark": "办公显示器",
                "createTime": "2025-11-09 23:21:03",
                "updateTime": "2025-11-09 23:21:03"
            },
            {
                "id": 12,
                "code": "MAT012",
                "name": "无线路由器",
                "category": "电子设备",
                "unit": "台",
                "specification": "千兆双频/WiFi6",
                "price": 350.00,
                "supplier": "华为技术",
                "minStock": 20,
                "remark": "企业级路由器",
                "createTime": "2025-11-09 23:21:03",
                "updateTime": "2025-11-09 23:21:03"
            },
            {
                "id": 13,
                "code": "MAT013",
                "name": "A4复印纸",
                "category": "办公用品",
                "unit": "箱",
                "specification": "70g/500张/包，10包/箱",
                "price": 180.00,
                "supplier": "晨光文具",
                "minStock": 100,
                "remark": "日常办公用纸",
                "createTime": "2025-11-09 23:21:03",
                "updateTime": "2025-11-09 23:21:03"
            },
            {
                "id": 14,
                "code": "MAT014",
                "name": "签字笔",
                "category": "办公用品",
                "unit": "盒",
                "specification": "0.5mm黑色/12支/盒",
                "price": 25.00,
                "supplier": "晨光文具",
                "minStock": 200,
                "remark": "办公签字笔",
                "createTime": "2025-11-09 23:21:03",
                "updateTime": "2025-11-09 23:21:03"
            },
            {
                "id": 15,
                "code": "MAT015",
                "name": "中性笔",
                "category": "办公用品",
                "unit": "盒",
                "specification": "0.5mm蓝色/12支/盒",
                "price": 30.00,
                "supplier": "晨光文具",
                "minStock": 150,
                "remark": "办公中性笔",
                "createTime": "2025-11-09 23:21:03",
                "updateTime": "2025-11-09 23:21:03"
            },
            {
                "id": 16,
                "code": "MAT016",
                "name": "订书机",
                "category": "办公用品",
                "unit": "个",
                "specification": "标准型/可订20页",
                "price": 15.00,
                "supplier": "得力文具",
                "minStock": 50,
                "remark": "办公订书机",
                "createTime": "2025-11-09 23:21:03",
                "updateTime": "2025-11-09 23:21:03"
            },
            {
                "id": 17,
                "code": "MAT017",
                "name": "计算器",
                "category": "办公用品",
                "unit": "个",
                "specification": "12位数显示/太阳能",
                "price": 35.00,
                "supplier": "卡西欧",
                "minStock": 30,
                "remark": "办公计算器",
                "createTime": "2025-11-09 23:21:03",
                "updateTime": "2025-11-09 23:21:03"
            },
            {
                "id": 18,
                "code": "MAT018",
                "name": "文件夹",
                "category": "办公用品",
                "unit": "个",
                "specification": "A4/塑料材质",
                "price": 8.00,
                "supplier": "得力文具",
                "minStock": 100,
                "remark": "资料整理用",
                "createTime": "2025-11-09 23:21:03",
                "updateTime": "2025-11-09 23:21:03"
            },
            {
                "id": 19,
                "code": "MAT019",
                "name": "便签纸",
                "category": "办公用品",
                "unit": "包",
                "specification": "76*76mm/100张/本，10本/包",
                "price": 12.00,
                "supplier": "3M公司",
                "minStock": 80,
                "remark": "便利贴",
                "createTime": "2025-11-09 23:21:03",
                "updateTime": "2025-11-09 23:21:03"
            },
            {
                "id": 20,
                "code": "MAT020",
                "name": "白板笔",
                "category": "办公用品",
                "unit": "盒",
                "specification": "可擦写/4色/盒",
                "price": 20.00,
                "supplier": "晨光文具",
                "minStock": 60,
                "remark": "会议室用",
                "createTime": "2025-11-09 23:21:03",
                "updateTime": "2025-11-09 23:21:03"
            }
        ]
    }
}
```

### 4.2 获取物资详情
**接口地址**: `GET /materials/{id}`

**路径参数**:
| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| id | long | 是 | 物资ID |

**响应示例**:
```json
{
    "code": 200,
    "message": "查询成功",
    "data": {
        "id": 1,
        "code": "MAT001",
        "name": "实木办公桌",
        "category": "办公家具",
        "unit": "张",
        "specification": "1.4m*0.7m*0.75m",
        "price": 1200.00,
        "supplier": "北京家具有限公司",
        "minStock": 15,
        "remark": "高档实木材质",
        "createTime": "2025-11-09 23:21:03",
        "updateTime": "2025-11-09 23:21:03"
    }
}
```

### 4.3 搜索物资
**接口地址**: `GET /materials/search`

**请求参数**:
| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| page | int | 否 | 页码，默认1 |
| size | int | 否 | 每页数量，默认10 |
| keyword | string | 否 | 关键词（搜索物资编码、名称） |
| category | string | 否 | 物资分类 |
| minPrice | decimal | 否 | 最低价格 |
| maxPrice | decimal | 否 | 最高价格 |

**响应示例**:
```json
{
  "code": 200,
  "message": "查询成功",
  "data": {
    "total": 1,
    "list": [
      {
        "id": 1,
        "code": "MAT001",
        "name": "实木办公桌",
        "category": "办公家具",
        "unit": "张",
        "specification": "1.4m*0.7m*0.75m",
        "price": 1200.00,
        "supplier": "北京家具有限公司",
        "minStock": 15,
        "remark": "高档实木材质",
        "createTime": "2025-11-09 23:21:03",
        "updateTime": "2025-11-09 23:21:03"
      }
    ]
  }
}
```

### 4.4 新增物资
**接口地址**: `POST /materials`

**请求体**:
```json
{
  "code": "MAT002",
  "name": "办公椅",
  "category": "办公家具",
  "unit": "把",
  "specification": "可调节高度",
  "price": 300.00
}
```

**响应示例**:
```json
{
  "code": 200,
  "message": "新增成功",
  "data": {
    "id": 2
  }
}
```

### 4.5 删除物资
**接口地址**: `DELETE /materials/{id}`

**路径参数**:
| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| id | long | 是 | 物资ID |

**响应示例**:
```json
{
  "code": 200,
  "message": "删除成功"
}
```

**注意事项**:
- 删除物资前需确保该物资在所有仓库中的库存为0
- 删除物资前需确保该物资没有未完成的入库/出库单

---

## 5. 库存管理模块

### 5.1 获取库存列表
**接口地址**: `GET /inventory`

**请求参数**:
| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| page | int | 否 | 页码，默认1 |
| size | int | 否 | 每页数量，默认10 |
| warehouseId | long | 否 | 仓库ID |
| materialId | long | 否 | 物资ID |

**响应示例**:
```json
{
    "code": 200,
    "message": "查询成功",
    "data": {
        "total": 78,
        "list": [
            {
                "id": 1,
                "warehouseId": 1,
                "warehouseName": "北京中心仓库",
                "materialId": 1,
                "materialCode": "MAT001",
                "materialName": "实木办公桌",
                "category": "办公家具",
                "quantity": 45,
                "location": "A区-01-01",
                "updateTime": "2025-11-09 23:22:25"
            },
            {
                "id": 2,
                "warehouseId": 1,
                "warehouseName": "北京中心仓库",
                "materialId": 2,
                "materialCode": "MAT002",
                "materialName": "人体工学椅",
                "category": "办公家具",
                "quantity": 68,
                "location": "A区-01-02",
                "updateTime": "2025-11-09 23:22:25"
            },
            {
                "id": 3,
                "warehouseId": 1,
                "warehouseName": "北京中心仓库",
                "materialId": 3,
                "materialCode": "MAT003",
                "materialName": "会议桌",
                "category": "办公家具",
                "quantity": 12,
                "location": "A区-02-01",
                "updateTime": "2025-11-09 23:22:25"
            },
            {
                "id": 4,
                "warehouseId": 1,
                "warehouseName": "北京中心仓库",
                "materialId": 4,
                "materialCode": "MAT004",
                "materialName": "文件柜",
                "category": "办公家具",
                "quantity": 28,
                "location": "A区-02-02",
                "updateTime": "2025-11-09 23:22:25"
            },
            {
                "id": 5,
                "warehouseId": 1,
                "warehouseName": "北京中心仓库",
                "materialId": 5,
                "materialCode": "MAT005",
                "materialName": "书架",
                "category": "办公家具",
                "quantity": 15,
                "location": "A区-02-03",
                "updateTime": "2025-11-09 23:22:25"
            },
            {
                "id": 6,
                "warehouseId": 1,
                "warehouseName": "北京中心仓库",
                "materialId": 6,
                "materialCode": "MAT006",
                "materialName": "联想笔记本电脑",
                "category": "电子设备",
                "quantity": 35,
                "location": "B区-01-01",
                "updateTime": "2025-11-09 23:22:25"
            },
            {
                "id": 7,
                "warehouseId": 1,
                "warehouseName": "北京中心仓库",
                "materialId": 7,
                "materialCode": "MAT007",
                "materialName": "戴尔台式电脑",
                "category": "电子设备",
                "quantity": 22,
                "location": "B区-01-02",
                "updateTime": "2025-11-09 23:22:25"
            },
            {
                "id": 8,
                "warehouseId": 1,
                "warehouseName": "北京中心仓库",
                "materialId": 8,
                "materialCode": "MAT008",
                "materialName": "惠普激光打印机",
                "category": "电子设备",
                "quantity": 8,
                "location": "B区-02-01",
                "updateTime": "2025-11-09 23:22:25"
            },
            {
                "id": 9,
                "warehouseId": 1,
                "warehouseName": "北京中心仓库",
                "materialId": 9,
                "materialCode": "MAT009",
                "materialName": "佳能彩色打印机",
                "category": "电子设备",
                "quantity": 5,
                "location": "B区-02-02",
                "updateTime": "2025-11-09 23:22:25"
            },
            {
                "id": 10,
                "warehouseId": 1,
                "warehouseName": "北京中心仓库",
                "materialId": 10,
                "materialCode": "MAT010",
                "materialName": "投影仪",
                "category": "电子设备",
                "quantity": 6,
                "location": "B区-03-01",
                "updateTime": "2025-11-09 23:22:25"
            }
        ]
    }
}
```

### 5.2 搜索库存
**接口地址**: `GET /inventory/search`

**请求参数**:
| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| page | int | 否 | 页码，默认1 |
| size | int | 否 | 每页数量，默认10 |
| keyword | string | 否 | 关键词（搜索仓库名称、物资名称、物资编码） |
| warehouseId | long | 否 | 仓库ID |
| category | string | 否 | 物资分类 |
| minQuantity | int | 否 | 最小库存数量 |
| maxQuantity | int | 否 | 最大库存数量 |

**响应示例**:
```json
{
  "code": 200,
  "message": "查询成功",
  "data": {
    "total": 1,
    "list": [
      {
        "id": 1,
        "warehouseId": 1,
        "warehouseName": "北京中心仓库",
        "materialId": 1,
        "materialCode": "MAT001",
        "materialName": "实木办公桌",
        "category": "办公家具",
        "quantity": 45,
        "location": "A区-01-01",
        "updateTime": "2025-11-09 23:22:25"
      }
    ]
  }
}
```

---

## 6. 入库管理模块

### 6.1 获取入库单列表
**接口地址**: `GET /inbound`

**请求参数**:
| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| page | int | 否 | 页码，默认1 |
| size | int | 否 | 每页数量，默认10 |
| warehouseId | long | 否 | 仓库ID |
| status | int | 否 | 状态：0-待入库，1-已入库 |
| startDate | string | 否 | 开始日期 YYYY-MM-DD |
| endDate | string | 否 | 结束日期 YYYY-MM-DD |

**响应示例**:
```json
{
    "code": 200,
    "message": "查询成功",
    "data": {
        "total": 31,
        "list": [
            {
                "id": 31,
                "orderNo": "IN202411090001",
                "warehouseId": 1,
                "type": "调拨入库",
                "supplier": "上海分仓库",
                "totalAmount": 15000.00,
                "status": 0,
                "operator": "张三",
                "inboundTime": null,
                "remark": "从上海调拨物资",
                "createTime": "2024-11-09 09:00:00",
                "updateTime": "2025-11-09 23:23:30",
                "items": null
            },
            {
                "id": 30,
                "orderNo": "IN202411080003",
                "warehouseId": 3,
                "type": "退货入库",
                "supplier": "北京家具有限公司",
                "totalAmount": 2400.00,
                "status": 0,
                "operator": "王五",
                "inboundTime": null,
                "remark": "办公桌退货",
                "createTime": "2024-11-08 11:00:00",
                "updateTime": "2025-11-09 23:23:30",
                "items": null
            },
            {
                "id": 29,
                "orderNo": "IN202411080002",
                "warehouseId": 2,
                "type": "采购入库",
                "supplier": "金士顿",
                "totalAmount": 3300.00,
                "status": 0,
                "operator": "李四",
                "inboundTime": null,
                "remark": "U盘采购",
                "createTime": "2024-11-08 10:00:00",
                "updateTime": "2025-11-09 23:23:30",
                "items": null
            },
            {
                "id": 28,
                "orderNo": "IN202411080001",
                "warehouseId": 1,
                "type": "采购入库",
                "supplier": "华为技术",
                "totalAmount": 7000.00,
                "status": 0,
                "operator": "张三",
                "inboundTime": null,
                "remark": "路由器采购",
                "createTime": "2024-11-08 09:00:00",
                "updateTime": "2025-11-09 23:23:30",
                "items": null
            },
            {
                "id": 8,
                "orderNo": "IN202411050001",
                "warehouseId": 1,
                "type": "采购入库",
                "supplier": "晨光文具",
                "totalAmount": 18000.00,
                "status": 1,
                "operator": "张三",
                "inboundTime": "2024-11-05 11:00:00",
                "remark": "A4纸大批量采购",
                "createTime": "2024-11-05 08:00:00",
                "updateTime": "2025-11-09 23:23:30",
                "items": null
            },
            {
                "id": 7,
                "orderNo": "IN202411040001",
                "warehouseId": 1,
                "type": "采购入库",
                "supplier": "晨光文具",
                "totalAmount": 28500.00,
                "status": 1,
                "operator": "李四",
                "inboundTime": "2024-11-04 11:30:00",
                "remark": "办公用品补货",
                "createTime": "2024-11-04 08:30:00",
                "updateTime": "2025-11-09 23:23:30",
                "items": null
            },
            {
                "id": 14,
                "orderNo": "IN202411040002",
                "warehouseId": 2,
                "type": "采购入库",
                "supplier": "罗技",
                "totalAmount": 3825.00,
                "status": 1,
                "operator": "李四",
                "inboundTime": "2024-11-04 09:30:00",
                "remark": "鼠标键盘采购",
                "createTime": "2024-11-04 08:00:00",
                "updateTime": "2025-11-09 23:23:30",
                "items": null
            },
            {
                "id": 27,
                "orderNo": "IN202411040003",
                "warehouseId": 5,
                "type": "采购入库",
                "supplier": "晨光文具",
                "totalAmount": 32400.00,
                "status": 1,
                "operator": "孙七",
                "inboundTime": "2024-11-04 10:45:00",
                "remark": "办公用品采购",
                "createTime": "2024-11-04 08:00:00",
                "updateTime": "2025-11-09 23:23:30",
                "items": null
            },
            {
                "id": 6,
                "orderNo": "IN202411030001",
                "warehouseId": 1,
                "type": "采购入库",
                "supplier": "联想科技",
                "totalAmount": 33000.00,
                "status": 1,
                "operator": "张三",
                "inboundTime": "2024-11-03 14:00:00",
                "remark": "笔记本电脑补货",
                "createTime": "2024-11-03 09:30:00",
                "updateTime": "2025-11-09 23:23:30",
                "items": null
            },
            {
                "id": 13,
                "orderNo": "IN202411030002",
                "warehouseId": 2,
                "type": "采购入库",
                "supplier": "晨光文具",
                "totalAmount": 18900.00,
                "status": 1,
                "operator": "王五",
                "inboundTime": "2024-11-03 10:30:00",
                "remark": "办公用品补货",
                "createTime": "2024-11-03 08:30:00",
                "updateTime": "2025-11-09 23:23:30",
                "items": null
            }
        ]
    }
}
```

### 6.2 获取入库单详情
**接口地址**: `GET /inbound/{id}`

**路径参数**:
| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| id | long | 是 | 入库单ID |

**响应示例**:
```json
{
    "code": 200,
    "message": "查询成功",
    "data": {
        "id": 1,
        "orderNo": "IN202410250001",
        "warehouseId": 1,
        "type": "采购入库",
        "supplier": "北京家具有限公司",
        "totalAmount": 84000.00,
        "status": 1,
        "operator": "张三",
        "inboundTime": "2024-10-25 14:30:00",
        "remark": "办公家具采购",
        "createTime": "2024-10-25 09:00:00",
        "updateTime": "2025-11-09 23:23:30",
        "items": [
            {
                "id": 1,
                "material": {
                    "id": 1,
                    "code": "MAT001",
                    "name": "实木办公桌",
                    "category": "办公家具"
                },
                "orderId": 1,
                "quantity": 50,
                "price": 1200.00,
                "amount": 60000.00,
                "productionDate": "2024-01-01",
                "expiryDate": "2025-01-01",
                "remark": "A区-01货架",
                "createTime": "2024-10-25 09:00:00"
            },
            {
                "id": 2,
                "material": {
                    "id": 2,
                    "code": "MAT002",
                    "name": "人体工学椅",
                    "category": "办公家具"
                },
                "orderId": 1,
                "quantity": 30,
                "price": 800.00,
                "amount": 24000.00,
                "productionDate": "2024-01-01",
                "expiryDate": "2025-01-01",
                "remark": "A区-02货架",
                "createTime": "2024-10-25 09:00:00"
            }
        ]
    }
}
```

### 6.3 搜索入库单
**接口地址**: `GET /inbound/search`

**请求参数**:
| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| page | int | 否 | 页码，默认1 |
| size | int | 否 | 每页数量，默认10 |
| keyword | string | 否 | 关键词（搜索入库单号、操作员） |
| warehouseId | long | 否 | 仓库ID |
| type | string | 否 | 入库类型 |
| status | int | 否 | 状态 |
| startDate | string | 否 | 开始日期 YYYY-MM-DD |
| endDate | string | 否 | 结束日期 YYYY-MM-DD |

**响应示例**:
```json
{
  "code": 200,
  "message": "查询成功",
  "data": {
    "total": 1,
    "list": [
      {
        "id": 1,
        "orderNo": "IN202410250001",
        "warehouseId": 1,
        "type": "采购入库",
        "supplier": "北京家具有限公司",
        "totalAmount": 84000.00,
        "status": 1,
        "operator": "张三",
        "inboundTime": "2024-10-25 14:30:00",
        "remark": "办公家具采购",
        "createTime": "2024-10-25 09:00:00",
        "updateTime": "2025-11-09 23:23:30",
        "items": null
      }
    ]
  }
}
```

### 6.4 创建入库单
**接口地址**: `POST /inbound`

**请求体**:
```json
{
  "warehouseId": 1,
  "type": "采购入库",
  "operator": "张三",
  "remark": "正常采购入库",
  "items": [
    {
      "material": {
        "id": 1
      },
      "quantity": 30,
      "price": 500.00,
      "productionDate": "2024-01-01",
      "expiryDate": "2025-01-01",
      "remark": "A区-01货架"
    },
    {
      "material": {
        "id": 2
      },
      "quantity": 50,
      "price": 300.00,
      "productionDate": "2024-01-01",
      "expiryDate": "2025-01-01",
      "remark": "A区-02货架"
    }
  ]
}
```

**响应示例**:
```json
{
  "code": 200,
  "message": "创建成功",
  "data": {
    "id": 1,
    "orderNo": "IN20240115001"
  }
}
```

### 6.5 确认入库
**接口地址**: `PUT /inbound/{id}/confirm`

**路径参数**:

| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| id | long | 是 | 入库单ID |

**请求体**:
```json
{
  "operator": "张三",
  "remark": "入库完成"
}
```

**响应示例**:
```json
{
  "code": 200,
  "message": "确认入库成功"
}
```

### 6.6 删除入库单
**接口地址**: `DELETE /inbound/{id}`

**路径参数**:
| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| id | long | 是 | 入库单ID |

**响应示例**:
```json
{
  "code": 200,
  "message": "删除成功"
}
```

**注意事项**:
- 只能删除状态为"待入库"的入库单
- 已确认入库的单据不允许删除，只能取消

---

## 7. 出库管理模块

### 7.1 获取出库单列表
**接口地址**: `GET /outbound`

**请求参数**:
| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| page | int | 否 | 页码，默认1 |
| size | int | 否 | 每页数量，默认10 |
| warehouseId | long | 否 | 仓库ID |
| status | int | 否 | 状态：0-待出库，1-已出库 |
| startDate | string | 否 | 开始日期 YYYY-MM-DD |
| endDate | string | 否 | 结束日期 YYYY-MM-DD |

**响应示例**:
```json
{
    "code": 200,
    "message": "查询成功",
    "data": {
        "total": 35,
        "list": [
            {
                "id": 35,
                "orderNo": "OUT202411090003",
                "warehouseId": 3,
                "type": "调拨出库",
                "department": "成都分仓库",
                "recipient": "赵六",
                "status": 0,
                "operator": "王五",
                "outboundTime": null,
                "remark": "调拨物资到成都",
                "createTime": "2024-11-09 11:00:00",
                "updateTime": "2025-11-09 23:23:39",
                "items": null
            },
            {
                "id": 34,
                "orderNo": "OUT202411090002",
                "warehouseId": 2,
                "type": "销售出库",
                "department": "客户F",
                "recipient": "张二六",
                "status": 0,
                "operator": "李四",
                "outboundTime": null,
                "remark": "客户F采购办公用品",
                "createTime": "2024-11-09 10:00:00",
                "updateTime": "2025-11-09 23:23:39",
                "items": null
            },
            {
                "id": 33,
                "orderNo": "OUT202411090001",
                "warehouseId": 1,
                "type": "领用出库",
                "department": "技术部",
                "recipient": "施二五",
                "status": 0,
                "operator": "张三",
                "outboundTime": null,
                "remark": "技术部办公设备领用",
                "createTime": "2024-11-09 09:00:00",
                "updateTime": "2025-11-09 23:23:39",
                "items": null
            },
            {
                "id": 32,
                "orderNo": "OUT202411080002",
                "warehouseId": 5,
                "type": "领用出库",
                "department": "行政部",
                "recipient": "吕二四",
                "status": 1,
                "operator": "孙七",
                "outboundTime": "2024-11-08 10:00:00",
                "remark": "行政部办公用品领用",
                "createTime": "2024-11-08 09:00:00",
                "updateTime": "2025-11-09 23:23:39",
                "items": null
            },
            {
                "id": 8,
                "orderNo": "OUT202411080001",
                "warehouseId": 1,
                "type": "调拨出库",
                "department": "上海分仓库",
                "recipient": "李四",
                "status": 1,
                "operator": "张三",
                "outboundTime": "2024-11-08 09:30:00",
                "remark": "调拨物资到上海",
                "createTime": "2024-11-08 08:00:00",
                "updateTime": "2025-11-09 23:23:39",
                "items": null
            },
            {
                "id": 31,
                "orderNo": "OUT202411070003",
                "warehouseId": 5,
                "type": "领用出库",
                "department": "人事部",
                "recipient": "何二三",
                "status": 1,
                "operator": "孙七",
                "outboundTime": "2024-11-07 13:30:00",
                "remark": "人事部办公用品领用",
                "createTime": "2024-11-07 12:00:00",
                "updateTime": "2025-11-09 23:23:39",
                "items": null
            },
            {
                "id": 14,
                "orderNo": "OUT202411070002",
                "warehouseId": 2,
                "type": "领用出库",
                "department": "行政部",
                "recipient": "赵六一",
                "status": 1,
                "operator": "王五",
                "outboundTime": "2024-11-07 11:30:00",
                "remark": "行政部办公用品领用",
                "createTime": "2024-11-07 10:00:00",
                "updateTime": "2025-11-09 23:23:39",
                "items": null
            },
            {
                "id": 7,
                "orderNo": "OUT202411070001",
                "warehouseId": 1,
                "type": "领用出库",
                "department": "行政部",
                "recipient": "郑十",
                "status": 1,
                "operator": "李四",
                "outboundTime": "2024-11-07 11:00:00",
                "remark": "行政部办公用品领用",
                "createTime": "2024-11-07 09:00:00",
                "updateTime": "2025-11-09 23:23:39",
                "items": null
            },
            {
                "id": 30,
                "orderNo": "OUT202411060004",
                "warehouseId": 5,
                "type": "领用出库",
                "department": "财务部",
                "recipient": "许二二",
                "status": 1,
                "operator": "孙七",
                "outboundTime": "2024-11-06 14:30:00",
                "remark": "财务部办公用品领用",
                "createTime": "2024-11-06 13:00:00",
                "updateTime": "2025-11-09 23:23:39",
                "items": null
            },
            {
                "id": 20,
                "orderNo": "OUT202411060003",
                "warehouseId": 3,
                "type": "领用出库",
                "department": "行政部",
                "recipient": "陈十二",
                "status": 1,
                "operator": "赵六",
                "outboundTime": "2024-11-06 14:30:00",
                "remark": "行政部办公用品领用",
                "createTime": "2024-11-06 13:00:00",
                "updateTime": "2025-11-09 23:23:39",
                "items": null
            }
        ]
    }
}
```

### 7.2 获取出库单详情
**接口地址**: `GET /outbound/{id}`

**路径参数**:
| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| id | long | 是 | 出库单ID |

**响应示例**:
```json
{
    "code": 200,
    "message": "查询成功",
    "data": {
        "id": 1,
        "orderNo": "OUT202411010001",
        "warehouseId": 1,
        "type": "领用出库",
        "department": "技术部",
        "recipient": "张三",
        "status": 1,
        "operator": "李四",
        "outboundTime": "2024-11-01 10:00:00",
        "remark": "技术部办公设备领用",
        "createTime": "2024-11-01 09:00:00",
        "updateTime": "2025-11-09 23:23:39",
        "items": [
            {
                "id": 1,
                "orderId": 1,
                "material": {
                    "id": 6,
                    "code": "MAT006",
                    "name": "联想笔记本电脑",
                    "category": null,
                    "unit": null,
                    "specification": null,
                    "price": null,
                    "supplier": null,
                    "minStock": null,
                    "remark": null,
                    "createTime": null,
                    "updateTime": null
                },
                "quantity": 5,
                "remark": "技术部新员工电脑配置",
                "createTime": "2025-11-09 23:23:39"
            },
            {
                "id": 2,
                "orderId": 1,
                "material": {
                    "id": 11,
                    "code": "MAT011",
                    "name": "显示器",
                    "category": null,
                    "unit": null,
                    "specification": null,
                    "price": null,
                    "supplier": null,
                    "minStock": null,
                    "remark": null,
                    "createTime": null,
                    "updateTime": null
                },
                "quantity": 5,
                "remark": "技术部新员工显示器配置",
                "createTime": "2025-11-09 23:23:39"
            },
            {
                "id": 3,
                "orderId": 1,
                "material": {
                    "id": 26,
                    "code": "MAT026",
                    "name": "鼠标",
                    "category": null,
                    "unit": null,
                    "specification": null,
                    "price": null,
                    "supplier": null,
                    "minStock": null,
                    "remark": null,
                    "createTime": null,
                    "updateTime": null
                },
                "quantity": 10,
                "remark": "技术部鼠标领用",
                "createTime": "2025-11-09 23:23:39"
            },
            {
                "id": 4,
                "orderId": 1,
                "material": {
                    "id": 27,
                    "code": "MAT027",
                    "name": "键盘",
                    "category": null,
                    "unit": null,
                    "specification": null,
                    "price": null,
                    "supplier": null,
                    "minStock": null,
                    "remark": null,
                    "createTime": null,
                    "updateTime": null
                },
                "quantity": 5,
                "remark": "技术部键盘领用",
                "createTime": "2025-11-09 23:23:39"
            }
        ]
    }
}
```

### 7.3 搜索出库单
**接口地址**: `GET /outbound/search`

**请求参数**:
| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| page | int | 否 | 页码，默认1 |
| size | int | 否 | 每页数量，默认10 |
| keyword | string | 否 | 关键词（搜索出库单号、操作员、领用人） |
| warehouseId | long | 否 | 仓库ID |
| type | string | 否 | 出库类型 |
| department | string | 否 | 领用部门 |
| status | int | 否 | 状态 |
| startDate | string | 否 | 开始日期 YYYY-MM-DD |
| endDate | string | 否 | 结束日期 YYYY-MM-DD |

**响应示例**:
```json
{
  "code": 200,
  "message": "查询成功",
  "data": {
    "total": 1,
    "list": [
      {
        "id": 1,
        "orderNo": "OUT202411010001",
        "warehouseId": 1,
        "type": "领用出库",
        "department": "技术部",
        "recipient": "张三",
        "status": 1,
        "operator": "李四",
        "outboundTime": "2024-11-01 10:00:00",
        "remark": "技术部办公设备领用",
        "createTime": "2024-11-01 09:00:00",
        "updateTime": "2025-11-09 23:23:39",
        "items": null
      }
    ]
  }
}
```

### 7.4 创建出库单
**接口地址**: `POST /outbound`

**请求体**:
```json
{
  "warehouseId": 1,
  "type": "领用出库",
  "department": "行政部",
  "receiver": "李四",
  "operator": "张三",
  "remark": "办公用品领用",
 "items": [
    {
      "material": {
        "id": 1
      },
      "quantity": 10
    }
  ]
}
```

**响应示例**:
```json
{
  "code": 200,
  "message": "创建成功",
  "data": {
    "id": 1,
    "orderNo": "OUT20240116001"
  }
}
```

### 7.5 确认出库
**接口地址**: `PUT /outbound/{id}/confirm`

**路径参数**:
| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| id | long | 是 | 出库单ID |

**请求体**:
```json
{
  "operator": "张三",
  "remark": "出库完成"
}
```

**响应示例**:
```json
{
  "code": 200,
  "message": "确认出库成功"
}
```

### 7.6 删除出库单
**接口地址**: `DELETE /outbound/{id}`

**路径参数**:
| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| id | long | 是 | 出库单ID |

**响应示例**:
```json
{
  "code": 200,
  "message": "删除成功"
}
```

**注意事项**:
- 只能删除状态为"待出库"的出库单
- 已确认出库的单据不允许删除，只能取消

---

## 8. 数据字典

### 8.1 用户角色
- `user`: 普通用户
- `admin`: 管理员

### 8.2 用户状态
- `0`: 禁用
- `1`: 启用

### 8.3 仓库状态
- `0`: 停用
- `1`: 启用

### 8.4 入库类型
- `采购入库`: 从供应商采购的物资入库
- `退货入库`: 退回的物资入库
- `调拨入库`: 从其他仓库调入
- `其他入库`: 其他方式入库

### 8.5 出库类型
- `领用出库`: 部门领用物资
- `调拨出库`: 调拨至其他仓库
- `报废出库`: 物资报废
- `其他出库`: 其他方式出库

### 8.6 入库/出库单状态
- `0`: 待入库/待出库
- `1`: 已入库/已出库
- `2`: 已取消

---

## 9. 数据库表结构

### 9.1 用户表 (user)
| 字段名 | 类型 | 说明 |
|--------|------|------|
| id | bigint | 主键ID |
| username | varchar(50) | 用户名 |
| password | varchar(100) | 密码（加密存储） |
| real_name | varchar(50) | 真实姓名 |
| phone | varchar(20) | 手机号码 |
| email | varchar(100) | 邮箱地址 |
| role | varchar(20) | 角色 |
| status | tinyint | 状态 0-禁用 1-启用 |
| create_time | datetime | 创建时间 |
| update_time | datetime | 更新时间 |

### 9.2 仓库表 (warehouse)
| 字段名 | 类型 | 说明 |
|--------|------|------|
| id | bigint | 主键ID |
| name | varchar(100) | 仓库名称 |
| location | varchar(200) | 仓库位置 |
| capacity | int | 容量 |
| manager | varchar(50) | 管理员 |
| phone | varchar(20) | 联系电话 |
| status | tinyint | 状态 0-停用 1-启用 |
| create_time | datetime | 创建时间 |

### 9.3 物资表 (material)
| 字段名 | 类型 | 说明 |
|--------|------|------|
| id | bigint | 主键ID |
| code | varchar(50) | 物资编码 |
| name | varchar(100) | 物资名称 |
| category | varchar(50) | 物资分类 |
| unit | varchar(20) | 单位 |
| specification | varchar(200) | 规格 |
| price | decimal(10,2) | 单价 |
| create_time | datetime | 创建时间 |

### 9.4 库存表 (inventory)
| 字段名 | 类型 | 说明 |
|--------|------|------|
| id | bigint | 主键ID |
| warehouse_id | bigint | 仓库ID |
| material_id | bigint | 物资ID |
| quantity | int | 库存数量 |
| location | varchar(100) | 存放位置 |
| update_time | datetime | 更新时间 |

### 9.5 入库单主表 (inbound_order)
| 字段名 | 类型 | 说明 |
|--------|------|------|
| id | bigint | 主键ID |
| order_no | varchar(50) | 入库单号 |
| warehouse_id | bigint | 仓库ID |
| type | varchar(20) | 入库类型 |
| total_amount | decimal(10,2) | 总金额 |
| status | tinyint | 状态 |
| operator | varchar(50) | 操作员 |
| remark | varchar(500) | 备注 |
| create_time | datetime | 创建时间 |
| inbound_time | datetime | 入库时间 |

### 9.6 入库单明细表 (inbound_item)
| 字段名 | 类型 | 说明 |
|--------|------|------|
| id | bigint | 主键ID |
| order_id | bigint | 入库单ID |
| material_id | bigint | 物资ID |
| quantity | int | 数量 |
| price | decimal(10,2) | 单价 |
| amount | decimal(10,2) | 金额 |
| location | varchar(100) | 存放位置 |

### 9.7 出库单主表 (outbound_order)
| 字段名 | 类型 | 说明 |
|--------|------|------|
| id | bigint | 主键ID |
| order_no | varchar(50) | 出库单号 |
| warehouse_id | bigint | 仓库ID |
| type | varchar(20) | 出库类型 |
| department | varchar(100) | 领用部门 |
| receiver | varchar(50) | 领用人 |
| status | tinyint | 状态 |
| operator | varchar(50) | 操作员 |
| remark | varchar(500) | 备注 |
| create_time | datetime | 创建时间 |
| outbound_time | datetime | 出库时间 |

### 9.8 出库单明细表 (outbound_item)
| 字段名 | 类型 | 说明 |
|--------|------|------|
| id | bigint | 主键ID |
| order_id | bigint | 出库单ID |
| material_id | bigint | 物资ID |
| quantity | int | 数量 |
| location | varchar(100) | 存放位置 |

---

**文档版本**: v1.0  
**更新日期**: 2024-01-20
