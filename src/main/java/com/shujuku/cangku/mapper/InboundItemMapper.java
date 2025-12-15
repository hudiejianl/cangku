package com.shujuku.cangku.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.shujuku.cangku.entity.InboundItem;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface InboundItemMapper extends BaseMapper<InboundItem> {

    /**
     * 根据入库单ID查询明细列表（关联物资表）
     *
     * @param orderId 入库单ID
     * @return 明细列表
     */
    List<InboundItem> selectByOrderId(@Param("orderId") Long orderId);

    /**
     * 批量插入入库单明细
     *
     * @param items 明细列表
     * @return 影响行数
     */
    int batchInsert(@Param("items") List<InboundItem> items);
}
