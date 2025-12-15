package com.shujuku.cangku.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 出库单明细表实体类
 */
@Data
public class OutboundItem {
    /**
     * 主键ID
     */
    private Long id;

    /**
     * 出库单ID
     */
    private Long orderId;

    /**
     * 物资对象
     */
    private Material material;

    /**
     * 出库数量
     */
    private Integer quantity;

    /**
     * 备注
     */
    private String remark;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
}
