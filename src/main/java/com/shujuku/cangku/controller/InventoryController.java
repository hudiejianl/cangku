package com.shujuku.cangku.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shujuku.cangku.common.PageResult;
import com.shujuku.cangku.common.Result;
import com.shujuku.cangku.service.InventoryService;
import com.shujuku.cangku.vo.InventoryVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;



@RestController
@Slf4j
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;


    @GetMapping
    public Result<PageResult<InventoryVO>> getInventoryList(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) Long warehouseId,
            @RequestParam(required = false) Long materialId) {
        try {
            Page<InventoryVO> pageResult = inventoryService.getInventoryPage(page, size, warehouseId, materialId);
            PageResult<InventoryVO> data = new PageResult<>(pageResult.getTotal(), pageResult.getRecords());
            return Result.success("查询成功", data);
        } catch (Exception e) {
            log.error("查询库存列表失败", e);
            return Result.error(e.getMessage());
        }
    }


    @GetMapping("/search")
    public Result<PageResult<InventoryVO>> searchInventory(
            @RequestParam Integer page,
            @RequestParam Integer size,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Long warehouseId,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Integer minQuantity,
            @RequestParam(required = false) Integer maxQuantity) {
        try {
            Page<InventoryVO> list = inventoryService.searchInventory(page,size ,keyword, warehouseId, category, minQuantity, maxQuantity);
            return Result.success("查询成功", new PageResult<>(list.getTotal(), list.getRecords()));
        } catch (Exception e) {
            log.error("搜索库存失败", e);
            return Result.error(e.getMessage());
        }
    }
}
