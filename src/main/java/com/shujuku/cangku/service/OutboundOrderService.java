package com.shujuku.cangku.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.shujuku.cangku.entity.OutboundOrder;

import java.util.List;

/**
 * 出库单Service接口
 */
public interface OutboundOrderService extends IService<OutboundOrder> {

    /**
     * 分页查询出库单列表
     *
     * @param page        页码
     * @param size        每页数量
     * @param warehouseId 仓库ID
     * @param status      状态
     * @param startDate   开始日期
     * @param endDate     结束日期
     * @return 分页结果
     */
    Page<OutboundOrder> getOutboundOrderPage(Integer page, Integer size, Long warehouseId, 
                                              Integer status, String startDate, String endDate);

    /**
     * 获取出库单详情（包含明细）
     *
     * @param id 出库单ID
     * @return 出库单详情
     */
    OutboundOrder getOutboundOrderDetail(Long id);

    /**
     * 搜索出库单
     *
     * @param page        页数
     * @param size          大小
     * @param keyword     关键词
     * @param warehouseId 仓库ID
     * @param type        出库类型
     * @param department  领用部门
     * @param status      状态
     * @param startDate   开始日期
     * @param endDate     结束日期
     * @return 出库单列表
     */
    Page<OutboundOrder> searchOutboundOrder(Integer page,Integer size, String keyword, Long warehouseId, String type,
                                             String department, Integer status, String startDate, String endDate);

    /**
     * 创建出库单
     *
     * @param outboundOrder 出库单信息（包含明细）
     * @return 出库单ID和单号
     */
    OutboundOrder createOutboundOrder(OutboundOrder outboundOrder);

    /**
     * 确认出库
     *
     * @param id       出库单ID
     * @param operator 操作员
     * @param remark   备注
     */
    void confirmOutbound(Long id, String operator, String remark);

    /**
     * 删除出库单
     *
     * @param id 出库单ID
     */
    void deleteOutboundOrder(Long id);
}
