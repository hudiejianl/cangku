package com.shujuku.cangku.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.shujuku.cangku.entity.OutboundItem;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;


@Mapper
public interface OutboundItemMapper extends BaseMapper<OutboundItem> {

    /**
     * 根据出库单ID查询明细列表（关联物资表）
     *
     * @param orderId 出库单ID
     * @return 明细列表
     */
    List<OutboundItem> selectByOrderId(@Param("orderId") Long orderId);

    /**
     * 批量插入出库单明细
     *
     * @param items 明细列表
     * @return 影响行数
     */
    int batchInsert(@Param("items") List<OutboundItem> items);
}
