package com.shujuku.cangku.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.shujuku.cangku.entity.Warehouse;

import java.util.List;

/**
 * 仓库Service接口
 */
public interface WarehouseService extends IService<Warehouse> {

    /**
     * 分页查询仓库列表
     *
     * @param page 页码
     * @param size 每页数量
     * @param name 仓库名称（模糊查询）
     * @return 分页结果
     */
    Page<Warehouse> getWarehousePage(Integer page, Integer size, String name);

    /**
     * 根据ID获取仓库详情
     *
     * @param id 仓库ID
     * @return 仓库详情
     */
    Warehouse getWarehouseDetail(Long id);

    /**
     * 搜索仓库
     *
     * @param page
     * @param size
     * @param keyword  关键词
     * @param status   状态
     * @param location 位置
     * @return 仓库列表
     */
    Page<Warehouse> searchWarehouse(Integer page,Integer size,String keyword, Integer status, String location);

    /**
     * 新增仓库
     *
     * @param warehouse 仓库信息
     * @return 仓库ID
     */
    Long addWarehouse(Warehouse warehouse);

    /**
     * 修改仓库信息
     *
     * @param id        仓库ID
     * @param warehouse 仓库信息
     */
    void updateWarehouse(Long id, Warehouse warehouse);

    /**
     * 删除仓库
     *
     * @param id 仓库ID
     */
    void deleteWarehouse(Long id);
}
