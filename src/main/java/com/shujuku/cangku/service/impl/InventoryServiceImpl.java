package com.shujuku.cangku.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.shujuku.cangku.entity.Inventory;
import com.shujuku.cangku.mapper.InventoryMapper;
import com.shujuku.cangku.service.InventoryService;
import com.shujuku.cangku.vo.InventoryVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 库存Service实现类
 */
@Service
@RequiredArgsConstructor
public class InventoryServiceImpl extends ServiceImpl<InventoryMapper, Inventory> implements InventoryService {

    @Override
    public Page<InventoryVO> getInventoryPage(Integer page, Integer size, Long warehouseId, Long materialId) {
        Page<InventoryVO> pageParam = new Page<>(page, size);
        return baseMapper.selectInventoryPage(pageParam, warehouseId, materialId);
    }

    @Override
    public Page<InventoryVO> searchInventory(Integer page,Integer size,String keyword, Long warehouseId, String category,
                                             Integer minQuantity, Integer maxQuantity) {
        Page<InventoryVO> pageParam = new Page<>(page, size);
        return baseMapper.searchInventory(pageParam,keyword, warehouseId, category, minQuantity, maxQuantity);
    }
}
