package com.shujuku.cangku.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.shujuku.cangku.entity.InboundOrder;
import com.shujuku.cangku.entity.Inventory;
import com.shujuku.cangku.entity.Warehouse;
import com.shujuku.cangku.mapper.InboundItemMapper;
import com.shujuku.cangku.mapper.InboundOrderMapper;
import com.shujuku.cangku.mapper.InventoryMapper;
import com.shujuku.cangku.mapper.WarehouseMapper;
import com.shujuku.cangku.service.WarehouseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 仓库Service实现类
 */
@Service
@RequiredArgsConstructor
public class WarehouseServiceImpl extends ServiceImpl<WarehouseMapper, Warehouse> implements WarehouseService {

    private final InboundOrderMapper inboundOrderMapper;
    private final InventoryMapper inventoryMapper;

    @Override
    public Page<Warehouse> getWarehousePage(Integer page, Integer size, String name) {
        Page<Warehouse> pageParam = new Page<>(page, size);
        QueryWrapper<Warehouse> wrapper = new QueryWrapper<>();
        
        if (StringUtils.hasText(name)) {
            wrapper.like("name", name);
        }
        
        wrapper.orderByDesc("create_time");
        return baseMapper.selectPage(pageParam, wrapper);
    }

    @Override
    public Warehouse getWarehouseDetail(Long id) {
        Warehouse warehouse = baseMapper.selectById(id);
        if (warehouse == null) {
            throw new RuntimeException("仓库不存在");
        }
        return warehouse;
    }

    @Override
    public Page<Warehouse> searchWarehouse(Integer page,Integer size,String keyword, Integer status, String location) {
        QueryWrapper<Warehouse> wrapper = new QueryWrapper<>();
        Page<Warehouse> pageParam = new Page<>(page, size);
        if (StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like("name", keyword)
                    .or().like("address", keyword)
                    .or().like("manager", keyword));
        }
        
        if (status != null) {
            wrapper.eq("status", status);
        }
        
        if (StringUtils.hasText(location)) {
            wrapper.like("address", location);
        }
        
        wrapper.orderByDesc("create_time");
        return baseMapper.selectPage(pageParam,wrapper);
    }

    @Override
    public Long addWarehouse(Warehouse warehouse) {
        warehouse.setCreateTime(LocalDateTime.now());
        warehouse.setStatus(1); // 默认启用
        baseMapper.insert(warehouse);
        return warehouse.getId();
    }

    @Override
    public void updateWarehouse(Long id, Warehouse warehouse) {
        Warehouse existWarehouse = baseMapper.selectById(id);
        if (existWarehouse == null) {
            throw new RuntimeException("仓库不存在");
        }
        
        warehouse.setId(id);
        baseMapper.updateById(warehouse);
    }

    @Override
    public void deleteWarehouse(Long id) {
        Warehouse warehouse = baseMapper.selectById(id);
        if (warehouse == null) {
            throw new RuntimeException("仓库不存在");
        }
        
        // TODO: 检查是否有库存记录
        long count = inboundOrderMapper.selectCount(
                Wrappers.<InboundOrder>lambdaQuery()
                        .eq(InboundOrder::getWarehouseId, id));
        if (count > 0) {
            throw new RuntimeException("该仓库已存在入库单据，无法删除");
        }
        // TODO: 检查是否有未完成的入库/出库单
        count = inventoryMapper.selectCount(
                Wrappers.<Inventory>lambdaQuery()
                        .eq(Inventory::getWarehouseId, id));
        if (count > 0) {
            throw new RuntimeException("该仓库下仍有库存记录，无法删除");
        }
        baseMapper.deleteById(id);
    }
}
