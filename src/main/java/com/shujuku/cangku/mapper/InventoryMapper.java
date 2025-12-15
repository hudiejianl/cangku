package com.shujuku.cangku.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shujuku.cangku.entity.Inventory;
import com.shujuku.cangku.vo.InventoryVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;


@Mapper
public interface InventoryMapper extends BaseMapper<Inventory> {



    /**
     * 分页查询库存列表（关联仓库和物资表）
     *
     * @param page        分页对象
     * @param warehouseId 仓库ID
     * @param materialId  物资ID
     * @return 库存列表
     */
    Page<InventoryVO> selectInventoryPage(Page<InventoryVO> page,
                                          @Param("warehouseId") Long warehouseId,
                                          @Param("materialId") Long materialId);

    /**
     * 搜索库存（关联仓库和物资表）
     *
     * @param page 分页查询
     * @param keyword     关键词
     * @param warehouseId 仓库ID
     * @param category    物资分类
     * @param minQuantity 最小库存数量
     * @param maxQuantity 最大库存数量
     * @return 库存列表
     */
    Page<InventoryVO> searchInventory(Page<InventoryVO> page,
            @Param("keyword") String keyword,
                                       @Param("warehouseId") Long warehouseId,
                                       @Param("category") String category,
                                       @Param("minQuantity") Integer minQuantity,
                                       @Param("maxQuantity") Integer maxQuantity);
}
