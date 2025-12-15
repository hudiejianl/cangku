package com.shujuku.cangku.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.shujuku.cangku.entity.InboundOrder;

import java.util.List;

/**
 * 入库单Service接口
 */
public interface InboundOrderService extends IService<InboundOrder> {

    /**
     * 分页查询入库单列表
     *
     * @param page        页码
     * @param size        每页数量
     * @param warehouseId 仓库ID
     * @param status      状态
     * @param startDate   开始日期
     * @param endDate     结束日期
     * @return 分页结果
     */
    Page<InboundOrder> getInboundOrderPage(Integer page, Integer size, Long warehouseId, 
                                            Integer status, String startDate, String endDate);

    /**
     * 获取入库单详情（包含明细）
     *
     * @param id 入库单ID
     * @return 入库单详情
     */
    InboundOrder getInboundOrderDetail(Long id);

    /**
     * 搜索入库单
     *
     * @param page      页码
     * @param size      大小
     * @param keyword     关键词
     * @param warehouseId 仓库ID
     * @param type        入库类型
     * @param status      状态
     * @param startDate   开始日期
     * @param endDate     结束日期
     * @return 入库单列表
     */
    Page<InboundOrder> searchInboundOrder(Integer page,Integer size, String keyword, Long warehouseId, String type,
                                           Integer status, String startDate, String endDate);

    /**
     * 创建入库单
     *
     * @param inboundOrder 入库单信息（包含明细）
     * @return 入库单ID和单号
     */
    InboundOrder createInboundOrder(InboundOrder inboundOrder);

    /**
     * 确认入库
     *
     * @param id       入库单ID
     * @param operator 操作员
     * @param remark   备注
     */
    void confirmInbound(Long id, String operator, String remark);

    /**
     * 删除入库单
     *
     * @param id 入库单ID
     */
    void deleteInboundOrder(Long id);
}
