package com.shujuku.cangku.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.shujuku.cangku.entity.Inventory;
import com.shujuku.cangku.vo.InventoryVO;

import java.util.List;

/**
 * 库存Service接口
 */
public interface InventoryService extends IService<Inventory> {

    /**
     * 分页查询库存列表
     *
     * @param page        页码
     * @param size        每页数量
     * @param warehouseId 仓库ID
     * @param materialId  物资ID
     * @return 分页结果
     */
    Page<InventoryVO> getInventoryPage(Integer page, Integer size, Long warehouseId, Long materialId);

    /**
     * 搜索库存
     *
     * @param page 页码
     * @param size
     * @param keyword     关键词
     * @param warehouseId 仓库ID
     * @param category    物资分类
     * @param minQuantity 最小库存数量
     * @param maxQuantity 最大库存数量
     * @return 库存列表
     */
    Page<InventoryVO> searchInventory(Integer page,Integer size,String keyword, Long warehouseId, String category,
                                       Integer minQuantity, Integer maxQuantity);
}
