package com.shujuku.cangku.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shujuku.cangku.entity.InboundOrder;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;


@Mapper
public interface InboundOrderMapper extends BaseMapper<InboundOrder> {

    /**
     * 分页查询入库单列表（关联仓库表）
     *
     * @param page        分页对象
     * @param warehouseId 仓库ID
     * @param status      状态
     * @param startDate   开始日期
     * @param endDate     结束日期
     * @return 入库单列表
     */
    Page<InboundOrder> selectInboundOrderPage(Page<InboundOrder> page,
                                               @Param("warehouseId") Long warehouseId,
                                               @Param("status") Integer status,
                                               @Param("startDate") String startDate,
                                               @Param("endDate") String endDate);

    /**
     * 查询入库单详情（关联仓库表和明细表）
     *
     * @param id 入库单ID
     * @return 入库单详情
     */
    InboundOrder selectInboundOrderDetail(@Param("id") Long id);

    /**
     * 搜索入库单（关联仓库表）
     *
     * @param page 分页
     * @param keyword     关键词
     * @param warehouseId 仓库ID
     * @param type        入库类型
     * @param status      状态
     * @param startDate   开始日期
     * @param endDate     结束日期
     * @return 入库单列表
     */
    Page<InboundOrder> searchInboundOrder(Page<InboundOrder> page,
                                            @Param("keyword") String keyword,
                                           @Param("warehouseId") Long warehouseId,
                                           @Param("type") String type,
                                           @Param("status") Integer status,
                                           @Param("startDate") String startDate,
                                           @Param("endDate") String endDate);
}
