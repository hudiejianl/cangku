# Mapper配置说明

## 1. 已生成的Mapper文件

### 1.1 Mapper接口 (8个)

| Mapper接口 | 说明 | 操作方式 |
|-----------|------|---------|
| UserMapper | 用户Mapper | MyBatis-Plus单表操作 |
| WarehouseMapper | 仓库Mapper | MyBatis-Plus单表操作 |
| MaterialMapper | 物资Mapper | MyBatis-Plus单表操作 |
| InventoryMapper | 库存Mapper | MyBatis-Plus + XML多表查询 |
| InboundOrderMapper | 入库单Mapper | MyBatis-Plus + XML多表查询 |
| InboundItemMapper | 入库单明细Mapper | MyBatis-Plus + XML批量操作 |
| OutboundOrderMapper | 出库单Mapper | MyBatis-Plus + XML多表查询 |
| OutboundItemMapper | 出库单明细Mapper | MyBatis-Plus + XML批量操作 |

### 1.2 XML映射文件 (5个)

| XML文件 | 对应Mapper | 主要功能 |
|--------|-----------|---------|
| InventoryMapper.xml | InventoryMapper | 库存分页查询、搜索（关联仓库和物资表） |
| InboundOrderMapper.xml | InboundOrderMapper | 入库单分页查询、详情查询、搜索（关联仓库表和明细表） |
| InboundItemMapper.xml | InboundItemMapper | 入库单明细查询、批量插入（关联物资表） |
| OutboundOrderMapper.xml | OutboundOrderMapper | 出库单分页查询、详情查询、搜索（关联仓库表和明细表） |
| OutboundItemMapper.xml | OutboundItemMapper | 出库单明细查询、批量插入（关联物资表） |

## 2. 设计说明

### 2.1 MyBatis-Plus使用场景
以下Mapper**仅**使用MyBatis-Plus的BaseMapper，无需XML文件：
- **UserMapper**: 用户表单表CRUD
- **WarehouseMapper**: 仓库表单表CRUD
- **MaterialMapper**: 物资表单表CRUD

**示例用法**:
```java
// 插入
userMapper.insert(user);

// 根据ID查询
User user = userMapper.selectById(1L);

// 条件查询
QueryWrapper<User> wrapper = new QueryWrapper<>();
wrapper.eq("username", "zhangsan");
User user = userMapper.selectOne(wrapper);

// 分页查询
Page<Warehouse> page = new Page<>(1, 10);
QueryWrapper<Warehouse> wrapper = new QueryWrapper<>();
wrapper.like("name", "仓库");
Page<Warehouse> result = warehouseMapper.selectPage(page, wrapper);

// 更新
userMapper.updateById(user);

// 删除
userMapper.deleteById(1L);
```

### 2.2 XML映射使用场景
以下Mapper使用XML进行多表关联查询：

#### InventoryMapper
- `selectInventoryPage`: 分页查询库存，关联warehouse和material表
- `searchInventory`: 搜索库存，支持关键词、分类、数量范围等条件

#### InboundOrderMapper
- `selectInboundOrderPage`: 分页查询入库单，关联warehouse表
- `selectInboundOrderDetail`: 查询入库单详情，关联warehouse、inbound_item、material表
- `searchInboundOrder`: 搜索入库单，支持多条件组合查询

#### InboundItemMapper
- `selectByOrderId`: 根据入库单ID查询明细，关联material表
- `batchInsert`: 批量插入入库单明细

#### OutboundOrderMapper
- `selectOutboundOrderPage`: 分页查询出库单，关联warehouse表
- `selectOutboundOrderDetail`: 查询出库单详情，关联warehouse、outbound_item、material表
- `searchOutboundOrder`: 搜索出库单，支持多条件组合查询

#### OutboundItemMapper
- `selectByOrderId`: 根据出库单ID查询明细，关联material表
- `batchInsert`: 批量插入出库单明细

## 3. 依赖配置

### 3.1 添加Maven依赖

在`pom.xml`中添加以下依赖：

```xml
<!-- MyBatis-Plus -->
<dependency>
    <groupId>com.baomidou</groupId>
    <artifactId>mybatis-plus-boot-starter</artifactId>
    <version>3.5.5</version>
</dependency>

<!-- MySQL驱动 -->
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
    <scope>runtime</scope>
</dependency>
```

### 3.2 配置application.yml

在`src/main/resources/application.yml`中添加配置：

```yaml
spring:
  datasource:
    driver-class-name: com.mysql.cj.jdbc.Driver
    url: jdbc:mysql://localhost:3306/cangku?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai
    username: root
    password: your_password

mybatis-plus:
  # 配置Mapper XML文件位置
  mapper-locations: classpath:mapper/*.xml
  # 配置实体类别名包路径
  type-aliases-package: com.shujuku.cangku.entity
  # 全局配置
  global-config:
    db-config:
      # 主键类型：AUTO-数据库自增，ASSIGN_ID-雪花算法
      id-type: AUTO
      # 逻辑删除字段名
      logic-delete-field: deleted
      # 逻辑删除值
      logic-delete-value: 1
      # 逻辑未删除值
      logic-not-delete-value: 0
  # 配置
  configuration:
    # 驼峰命名转换
    map-underscore-to-camel-case: true
    # 日志输出
    log-impl: org.apache.ibatis.logging.stdout.StdOutImpl
```

### 3.3 配置Mapper扫描

在启动类`CangkuApplication.java`中添加`@MapperScan`注解：

```java
package com.shujuku.cangku;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.shujuku.cangku.mapper")
public class CangkuApplication {
    public static void main(String[] args) {
        SpringApplication.run(CangkuApplication.class, args);
    }
}
```

## 4. 使用示例

### 4.1 单表操作（MyBatis-Plus）

```java
@Service
public class UserService {
    @Autowired
    private UserMapper userMapper;

    // 新增用户
    public void addUser(User user) {
        userMapper.insert(user);
    }

    // 根据用户名查询
    public User getUserByUsername(String username) {
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("username", username);
        return userMapper.selectOne(wrapper);
    }

    // 分页查询
    public Page<User> getUserPage(int pageNum, int pageSize) {
        Page<User> page = new Page<>(pageNum, pageSize);
        return userMapper.selectPage(page, null);
    }
}
```

### 4.2 多表查询（XML映射）

```java
@Service
public class InventoryService {
    @Autowired
    private InventoryMapper inventoryMapper;

    // 分页查询库存
    public Page<Inventory> getInventoryPage(int pageNum, int pageSize, Long warehouseId, Long materialId) {
        Page<Inventory> page = new Page<>(pageNum, pageSize);
        return inventoryMapper.selectInventoryPage(page, warehouseId, materialId);
    }

    // 搜索库存
    public List<Inventory> searchInventory(String keyword, Long warehouseId, String category, 
                                           Integer minQuantity, Integer maxQuantity) {
        return inventoryMapper.searchInventory(keyword, warehouseId, category, minQuantity, maxQuantity);
    }
}
```

### 4.3 关联查询（入库单详情）

```java
@Service
public class InboundOrderService {
    @Autowired
    private InboundOrderMapper inboundOrderMapper;
    @Autowired
    private InboundItemMapper inboundItemMapper;

    // 查询入库单详情（包含明细）
    public InboundOrder getInboundOrderDetail(Long id) {
        return inboundOrderMapper.selectInboundOrderDetail(id);
    }

    // 创建入库单（事务）
    @Transactional
    public void createInboundOrder(InboundOrder order) {
        // 1. 插入主表
        inboundOrderMapper.insert(order);
        
        // 2. 批量插入明细
        List<InboundItem> items = order.getItems();
        items.forEach(item -> item.setOrderId(order.getId()));
        inboundItemMapper.batchInsert(items);
    }
}
```

## 5. 注意事项

### 5.1 实体类注解
为了让MyBatis-Plus正确映射，需要在实体类上添加注解：

```java
@Data
@TableName("user")  // 指定表名
public class User {
    @TableId(type = IdType.AUTO)  // 主键自增
    private Long id;
    
    private String username;
    
    @TableField("real_name")  // 字段名映射（如果开启驼峰转换可省略）
    private String realName;
    
    @TableLogic  // 逻辑删除字段
    private Integer deleted;
}
```

### 5.2 分页插件配置
创建MyBatis-Plus配置类：

```java
@Configuration
public class MybatisPlusConfig {
    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
        // 分页插件
        interceptor.addInnerInterceptor(new PaginationInnerInterceptor(DbType.MYSQL));
        return interceptor;
    }
}
```

### 5.3 XML文件位置
- XML文件必须放在`src/main/resources/mapper/`目录下
- 文件名建议与Mapper接口名一致
- namespace必须是Mapper接口的全限定名

### 5.4 SQL注意事项
- 使用`&lt;`和`&gt;`代替`<`和`>`
- 使用`<![CDATA[]]>`包裹复杂SQL
- 参数使用`#{}`而不是`${}`防止SQL注入

## 6. 项目结构

```
src/main/
├── java/com/shujuku/cangku/
│   └── mapper/
│       ├── UserMapper.java
│       ├── WarehouseMapper.java
│       ├── MaterialMapper.java
│       ├── InventoryMapper.java
│       ├── InboundOrderMapper.java
│       ├── InboundItemMapper.java
│       ├── OutboundOrderMapper.java
│       └── OutboundItemMapper.java
└── resources/
    └── mapper/
        ├── InventoryMapper.xml
        ├── InboundOrderMapper.xml
        ├── InboundItemMapper.xml
        ├── OutboundOrderMapper.xml
        └── OutboundItemMapper.xml
```

## 7. 测试建议

### 7.1 单元测试
```java
@SpringBootTest
class UserMapperTest {
    @Autowired
    private UserMapper userMapper;

    @Test
    void testInsert() {
        User user = new User();
        user.setUsername("test");
        user.setPassword("123456");
        userMapper.insert(user);
        assertNotNull(user.getId());
    }
}
```

### 7.2 SQL日志
在`application.yml`中开启SQL日志：
```yaml
mybatis-plus:
  configuration:
    log-impl: org.apache.ibatis.logging.stdout.StdOutImpl
```

---

**生成时间**: 2024-01-20  
**对应文档**: API文档-精简版.md
