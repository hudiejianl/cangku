package com.shujuku.cangku.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.shujuku.cangku.entity.OutboundItem;
import com.shujuku.cangku.entity.OutboundOrder;
import com.shujuku.cangku.mapper.OutboundItemMapper;
import com.shujuku.cangku.mapper.OutboundOrderMapper;
import com.shujuku.cangku.service.OutboundOrderService;
import com.shujuku.cangku.util.OrderNoUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 出库单Service实现类
 */
@Service
@RequiredArgsConstructor
public class OutboundOrderServiceImpl extends ServiceImpl<OutboundOrderMapper, OutboundOrder> implements OutboundOrderService {

    private final OutboundItemMapper outboundItemMapper;

    @Override
    public Page<OutboundOrder> getOutboundOrderPage(Integer page, Integer size, Long warehouseId, 
                                                     Integer status, String startDate, String endDate) {
        Page<OutboundOrder> pageParam = new Page<>(page, size);
        return baseMapper.selectOutboundOrderPage(pageParam, warehouseId, status, startDate, endDate);
    }

    @Override
    public OutboundOrder getOutboundOrderDetail(Long id) {
        OutboundOrder order = baseMapper.selectOutboundOrderDetail(id);
        if (order == null) {
            throw new RuntimeException("出库单不存在");
        }
        return order;
    }

    @Override
    public Page<OutboundOrder> searchOutboundOrder(Integer page,Integer size, String keyword, Long warehouseId, String type,
                                                    String department, Integer status, String startDate, String endDate) {
        Page<OutboundOrder> pageParam = new Page<>(page, size);
        return baseMapper.searchOutboundOrder(pageParam,keyword, warehouseId, type, department, status, startDate, endDate);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public OutboundOrder createOutboundOrder(OutboundOrder outboundOrder) {
        // 1. 生成出库单号
        String orderNo = OrderNoUtil.generateOutboundOrderNo();
        outboundOrder.setOrderNo(orderNo);
        
        // 2. 设置状态和时间
        outboundOrder.setStatus(0); // 待出库
        outboundOrder.setCreateTime(LocalDateTime.now());
        
        // 3. 插入出库单主表
        baseMapper.insert(outboundOrder);
        
        // 4. 批量插入明细表
        List<OutboundItem> items = outboundOrder.getItems();
        if (items != null && !items.isEmpty()) {
            for (OutboundItem item : items) {
                item.setOrderId(outboundOrder.getId());
            }
            outboundItemMapper.batchInsert(items);
        }
        
        return outboundOrder;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void confirmOutbound(Long id, String operator, String remark) {
        // 1. 查询出库单
        OutboundOrder order = baseMapper.selectById(id);
        if (order == null) {
            throw new RuntimeException("出库单不存在");
        }
        
        if (order.getStatus() != 0) {
            throw new RuntimeException("只能确认待出库的单据");
        }
        
        // 2. 更新出库单状态
        order.setStatus(1); // 已出库
        order.setOutboundTime(LocalDateTime.now());
        if (operator != null) {
            order.setOperator(operator);
        }
        if (remark != null) {
            order.setRemark(remark);
        }
        baseMapper.updateById(order);
        
        // 3. TODO: 更新库存（减少库存数量）
        // 查询出库单明细，更新对应仓库的库存
    }

    @Override
    public void deleteOutboundOrder(Long id) {
        OutboundOrder order = baseMapper.selectById(id);
        if (order == null) {
            throw new RuntimeException("出库单不存在");
        }
        
        if (order.getStatus() != 0) {
            throw new RuntimeException("只能删除待出库的单据");
        }
        
        // 删除出库单（明细表通过数据库级联删除或手动删除）
        baseMapper.deleteById(id);
    }
}
