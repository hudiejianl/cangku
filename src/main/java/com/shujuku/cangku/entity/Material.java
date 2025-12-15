package com.shujuku.cangku.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 物资实体类
 */
@Data
public class Material {
    /**
     * 主键ID
     */
    private Long id;

    /**
     * 物资编码
     */
    private String code;

    /**
     * 物资名称
     */
    private String name;

    /**
     * 物资分类
     */
    private String category;

    /**
     * 单位
     */
    private String unit;

    /**
     * 规格
     */
    private String specification;

    /**
     * 单价
     */
    private BigDecimal price;

    /**
     * 供应商
     */
    private String supplier;

    /**
     * 最低库存预警值
     */
    private Integer minStock;

    /**
     * 备注
     */
    private String remark;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;
}
