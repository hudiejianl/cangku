package com.shujuku.cangku.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shujuku.cangku.common.PageResult;
import com.shujuku.cangku.common.Result;
import com.shujuku.cangku.entity.Warehouse;
import com.shujuku.cangku.service.WarehouseService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


@RestController
@Slf4j
@RequestMapping("/api/warehouses")
@RequiredArgsConstructor
public class WarehouseController {

    private final WarehouseService warehouseService;

    //获取仓库总数
    @GetMapping("/all")
    public Result<Long> getAlWareHouseCount(){
        return Result.success(warehouseService.count());
    }

    @GetMapping
    public Result<PageResult<Warehouse>> getWarehouseList(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String name) {
        try {
            Page<Warehouse> pageResult = warehouseService.getWarehousePage(page, size, name);
            PageResult<Warehouse> data = new PageResult<>(pageResult.getTotal(), pageResult.getRecords());
            return Result.success("查询成功", data);
        } catch (Exception e) {
            log.error("查询仓库列表失败", e);
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public Result<Warehouse> getWarehouseDetail(@PathVariable Long id) {
        try {
            Warehouse warehouse = warehouseService.getWarehouseDetail(id);
            return Result.success("查询成功", warehouse);
        } catch (Exception e) {
            log.error("查询仓库详情失败", e);
            return Result.error(404, e.getMessage());
        }
    }

    @GetMapping("/search")
    public Result<PageResult<Warehouse>> searchWarehouse(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) String location) {
        try {
            log.info("name:{}, status:{}, location:{}", name, status, location);
            Page<Warehouse> list = warehouseService.searchWarehouse(page,size,name, status, location);
            return Result.success("查询成功", new PageResult<>(list.getTotal(), list.getRecords()));
        } catch (Exception e) {
            log.error("搜索仓库失败", e);
            return Result.error(e.getMessage());
        }
    }

    @PostMapping
    public Result<Map<String, Object>> addWarehouse(@RequestBody Warehouse warehouse) {
        try {
            Long id = warehouseService.addWarehouse(warehouse);
            Map<String, Object> data = new HashMap<>();
            data.put("id", id);
            return Result.success("新增成功", data);
        } catch (Exception e) {
            log.error("新增仓库失败", e);
            return Result.error(e.getMessage());
        }
    }


    @PutMapping("/{id}")
    public Result<Void> updateWarehouse(@PathVariable Long id, @RequestBody Warehouse warehouse) {
        try {
            warehouseService.updateWarehouse(id, warehouse);
            return Result.success("修改成功");
        } catch (Exception e) {
            log.error("修改仓库失败", e);
            return Result.error(e.getMessage());
        }
    }


    @DeleteMapping("/{id}")
    public Result<Void> deleteWarehouse(@PathVariable Long id) {
        try {
            warehouseService.deleteWarehouse(id);
            return Result.success("删除成功");
        } catch (Exception e) {
            log.error("删除仓库失败", e);
            return Result.error(e.getMessage());
        }
    }
}
