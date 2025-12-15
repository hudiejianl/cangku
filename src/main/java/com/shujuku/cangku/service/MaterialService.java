package com.shujuku.cangku.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.shujuku.cangku.entity.Material;

import java.math.BigDecimal;
import java.util.List;


public interface MaterialService extends IService<Material> {

    /**
     * 分页查询物资列表
     *
     * @param page     页码
     * @param size     每页数量
     * @param name     物资名称（模糊查询）
     * @param category 物资分类
     * @return 分页结果
     */
    Page<Material> getMaterialPage(Integer page, Integer size, String name, String category);

    /**
     * 根据ID获取物资详情
     *
     * @param id 物资ID
     * @return 物资详情
     */
    Material getMaterialDetail(Long id);

    /**
     * 搜索物资
     *
     * @param page 页面
     * @param size 大小
     * @param keyword  关键词
     * @param category 物资分类
     * @param minPrice 最低价格
     * @param maxPrice 最高价格
     * @return 物资列表
     */
    Page<Material> searchMaterial(Integer page,Integer size, String keyword, String category, BigDecimal minPrice, BigDecimal maxPrice);

    /**
     * 新增物资
     *
     * @param material 物资信息
     * @return 物资ID
     */
    Long addMaterial(Material material);

    /**
     * 删除物资
     *
     * @param id 物资ID
     */
    void deleteMaterial(Long id);
}
