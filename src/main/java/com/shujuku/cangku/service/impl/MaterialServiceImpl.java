package com.shujuku.cangku.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.shujuku.cangku.entity.Inventory;
import com.shujuku.cangku.entity.Material;
import com.shujuku.cangku.mapper.InventoryMapper;
import com.shujuku.cangku.mapper.MaterialMapper;
import com.shujuku.cangku.service.MaterialService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 物资Service实现类
 */
@Service
@RequiredArgsConstructor
public class MaterialServiceImpl extends ServiceImpl<MaterialMapper, Material> implements MaterialService {

    private final InventoryMapper inventoryMapper;


    @Override
    public Page<Material> getMaterialPage(Integer page, Integer size, String name, String category) {
        Page<Material> pageParam = new Page<>(page, size);
        QueryWrapper<Material> wrapper = new QueryWrapper<>();
        
        if (StringUtils.hasText(name)) {
            wrapper.like("name", name);
        }
        
        if (StringUtils.hasText(category)) {
            wrapper.eq("category", category);
        }
        
        wrapper.orderByDesc("create_time");
        return baseMapper.selectPage(pageParam, wrapper);
    }

    @Override
    public Material getMaterialDetail(Long id) {
        Material material = baseMapper.selectById(id);
        if (material == null) {
            throw new RuntimeException("物资不存在");
        }
        return material;
    }

    @Override
    public Page<Material> searchMaterial(Integer page,Integer size, String keyword, String category, BigDecimal minPrice, BigDecimal maxPrice) {
        QueryWrapper<Material> wrapper = new QueryWrapper<>();
        Page<Material> pageParam = new Page<>(page, size);
        if (StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like("code", keyword)
                    .or().like("name", keyword));
        }
        
        if (StringUtils.hasText(category)) {
            wrapper.eq("category", category);
        }
        
        if (minPrice != null) {
            wrapper.ge("price", minPrice);
        }
        
        if (maxPrice != null) {
            wrapper.le("price", maxPrice);
        }
        
        wrapper.orderByDesc("create_time");
        return baseMapper.selectPage(pageParam,wrapper);
    }

    @Override
    public Long addMaterial(Material material) {
        // 检查物资编码是否已存在
        QueryWrapper<Material> wrapper = new QueryWrapper<>();
        wrapper.eq("code", material.getCode());
        if (baseMapper.selectCount(wrapper) > 0) {
            throw new RuntimeException("物资编码已存在");
        }
        
        material.setCreateTime(LocalDateTime.now());
        baseMapper.insert(material);
        return material.getId();
    }

    @Override
    public void deleteMaterial(Long id) {
        Material material = baseMapper.selectById(id);
        if (material == null) {
            throw new RuntimeException("物资不存在");
        }
        
        // 检查该物资是否有库存记录
        Inventory inv = inventoryMapper.selectOne(
                Wrappers.<Inventory>lambdaQuery()
                        .eq(Inventory::getMaterialId, id));
        if (inv != null && inv.getQuantity() != 0) {
            throw new RuntimeException("该物资库存不为 0，无法删除");
        }
        baseMapper.deleteById(id);
    }
}
