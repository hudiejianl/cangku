package com.shujuku.cangku.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 入库单主表实体类
 */
@Data
public class InboundOrder {
    /**
     * 主键ID
     */
    private Long id;

    /**
     * 入库单号
     */
    private String orderNo;

    /**
     * 仓库ID
     */
    private Long warehouseId;

    /**
     * 入库类型：采购入库、退货入库、调拨入库等
     */
    private String type;

    /**
     * 供应商
     */
    private String supplier;

    /**
     * 总金额
     */
    private BigDecimal totalAmount;

    /**
     * 状态：0-待入库，1-已入库
     */
    private Integer status;

    /**
     * 操作员
     */
    private String operator;

    /**
     * 入库时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime inboundTime;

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

    /**
     * 入库单明细列表（非数据库字段）
     */
    @TableField(exist = false)   // 告诉 MP 这不是数据库列
    private List<InboundItem> items;
}
