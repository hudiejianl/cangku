package com.shujuku.cangku.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shujuku.cangku.entity.OutboundOrder;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;


@Mapper
public interface OutboundOrderMapper extends BaseMapper<OutboundOrder> {

    /**
     * 分页查询出库单列表（关联仓库表）
     *
     * @param page        分页对象
     * @param warehouseId 仓库ID
     * @param status      状态
     * @param startDate   开始日期
     * @param endDate     结束日期
     * @return 出库单列表
     */
    Page<OutboundOrder> selectOutboundOrderPage(Page<OutboundOrder> page,
                                                 @Param("warehouseId") Long warehouseId,
                                                 @Param("status") Integer status,
                                                 @Param("startDate") String startDate,
                                                 @Param("endDate") String endDate);

    /**
     * 查询出库单详情（关联仓库表和明细表）
     *
     * @param id 出库单ID
     * @return 出库单详情
     */
    OutboundOrder selectOutboundOrderDetail(@Param("id") Long id);

    /**
     * 搜索出库单（关联仓库表）
     *
     * @param keyword     关键词
     * @param warehouseId 仓库ID
     * @param type        出库类型
     * @param department  领用部门
     * @param status      状态
     * @param startDate   开始日期
     * @param endDate     结束日期
     * @return 出库单列表
     */
    Page<OutboundOrder> searchOutboundOrder(Page<OutboundOrder> page,
                                            @Param("keyword") String keyword,
                                             @Param("warehouseId") Long warehouseId,
                                             @Param("type") String type,
                                             @Param("department") String department,
                                             @Param("status") Integer status,
                                             @Param("startDate") String startDate,
                                             @Param("endDate") String endDate);
}
