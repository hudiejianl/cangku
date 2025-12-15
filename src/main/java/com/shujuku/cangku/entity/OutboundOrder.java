package com.shujuku.cangku.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 出库单主表实体类
 */
@Data
public class OutboundOrder {
    /**
     * 主键ID
     */
    private Long id;

    /**
     * 出库单号
     */
    private String orderNo;

    /**
     * 仓库ID
     */
    private Long warehouseId;

    /**
     * 出库类型：销售出库、领用出库、调拨出库等
     */
    private String type;

    /**
     * 领用部门
     */
    private String department;

    /**
     * 领用人
     */
    private String recipient;

    /**
     * 状态：0-待出库，1-已出库
     */
    private Integer status;

    /**
     * 操作员
     */
    private String operator;

    /**
     * 出库时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime outboundTime;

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
     * 出库单明细列表（非数据库字段）
     */
    @TableField(exist = false)   // 关键
    private List<OutboundItem> items;
}
