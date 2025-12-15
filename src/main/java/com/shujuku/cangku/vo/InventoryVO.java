package com.shujuku.cangku.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 库存视图对象（包含关联查询的扩展字段）
 */
@Data
public class InventoryVO {
    /**
     * 主键ID
     */
    private Long id;

    /**
     * 仓库ID
     */
    private Long warehouseId;

    /**
     * 仓库名称（扩展字段）
     */
    private String warehouseName;

    /**
     * 物资ID
     */
    private Long materialId;

    /**
     * 物资编码（扩展字段）
     */
    private String materialCode;

    /**
     * 物资名称（扩展字段）
     */
    private String materialName;

    /**
     * 物资分类（扩展字段）
     */
    private String category;

    /**
     * 库存数量
     */
    private Integer quantity;

    /**
     * 存放位置
     */
    private String location;

    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;
}
