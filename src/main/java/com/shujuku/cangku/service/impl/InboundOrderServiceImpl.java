package com.shujuku.cangku.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.shujuku.cangku.entity.InboundItem;
import com.shujuku.cangku.entity.InboundOrder;
import com.shujuku.cangku.mapper.InboundItemMapper;
import com.shujuku.cangku.mapper.InboundOrderMapper;
import com.shujuku.cangku.service.InboundOrderService;
import com.shujuku.cangku.util.OrderNoUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 入库单Service实现类
 */
@Service
@RequiredArgsConstructor
public class InboundOrderServiceImpl extends ServiceImpl<InboundOrderMapper, InboundOrder> implements InboundOrderService {

    private final InboundItemMapper inboundItemMapper;

    @Override
    public Page<InboundOrder> getInboundOrderPage(Integer page, Integer size, Long warehouseId, 
                                                   Integer status, String startDate, String endDate) {
        Page<InboundOrder> pageParam = new Page<>(page, size);
        return baseMapper.selectInboundOrderPage(pageParam, warehouseId, status, startDate, endDate);
    }

    @Override
    public InboundOrder getInboundOrderDetail(Long id) {
        InboundOrder order = baseMapper.selectInboundOrderDetail(id);
        if (order == null) {
            throw new RuntimeException("入库单不存在");
        }
        return order;
    }

    @Override
    public Page<InboundOrder> searchInboundOrder(Integer page,Integer size, String keyword, Long warehouseId, String type,
                                                  Integer status, String startDate, String endDate) {
        Page<InboundOrder> pageParam = new Page<>(page, size);
        return baseMapper.searchInboundOrder(pageParam,keyword, warehouseId, type, status, startDate, endDate);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public InboundOrder createInboundOrder(InboundOrder inboundOrder) {
        // 1. 生成入库单号
        String orderNo = OrderNoUtil.generateInboundOrderNo();
        inboundOrder.setOrderNo(orderNo);
        
        // 2. 计算总金额
        BigDecimal totalAmount = BigDecimal.ZERO;
        List<InboundItem> items = inboundOrder.getItems();
        if (items != null && !items.isEmpty()) {
            for (InboundItem item : items) {
                BigDecimal amount = item.getPrice().multiply(new BigDecimal(item.getQuantity()));
                item.setAmount(amount);
                totalAmount = totalAmount.add(amount);
            }
        }
        inboundOrder.setTotalAmount(totalAmount);
        
        // 3. 设置状态和时间
        inboundOrder.setStatus(0); // 待入库
        inboundOrder.setCreateTime(LocalDateTime.now());
        
        // 4. 插入入库单主表
        baseMapper.insert(inboundOrder);
        
        // 5. 批量插入明细表
        if (items != null && !items.isEmpty()) {
            for (InboundItem item : items) {
                item.setOrderId(inboundOrder.getId());
            }
            inboundItemMapper.batchInsert(items);
        }
        
        return inboundOrder;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void confirmInbound(Long id, String operator, String remark) {
        // 1. 查询入库单
        InboundOrder order = baseMapper.selectById(id);
        if (order == null) {
            throw new RuntimeException("入库单不存在");
        }
        if (order.getStatus() != 0) {
            throw new RuntimeException("只能确认待入库的单据");
        }
        
        // 2. 更新入库单状态
        order.setStatus(1); // 已入库
        order.setInboundTime(LocalDateTime.now());
        if (operator != null) {
            order.setOperator(operator);
        }
        if (remark != null) {
            order.setRemark(remark);
        }
        baseMapper.updateById(order);
        
        // 3. TODO: 更新库存（增加库存数量）
        // 查询入库单明细，更新对应仓库的库存

    }

    @Override
    public void deleteInboundOrder(Long id) {
        InboundOrder order = baseMapper.selectById(id);
        if (order == null) {
            throw new RuntimeException("入库单不存在");
        }
        
        if (order.getStatus() != 0) {
            throw new RuntimeException("只能删除待入库的单据");
        }
        
        // 删除入库单
        baseMapper.deleteById(id);
    }
}
