package com.shujuku.cangku.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shujuku.cangku.common.PageResult;
import com.shujuku.cangku.common.Result;
import com.shujuku.cangku.entity.Material;
import com.shujuku.cangku.service.MaterialService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 物资管理Controller
 */
@RestController
@Slf4j
@RequestMapping("/api/materials")
@RequiredArgsConstructor
public class MaterialController {

    private final MaterialService materialService;


    //获取物资总数
    @GetMapping("/all")
    public Result<Long> getAllMaterialsCount(){
        return Result.success(materialService.count());
    }

    @GetMapping
    public Result<PageResult<Material>> getMaterialList(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String category) {
        try {
            Page<Material> pageResult = materialService.getMaterialPage(page, size, name, category);
            PageResult<Material> data = new PageResult<>(pageResult.getTotal(), pageResult.getRecords());
            return Result.success("查询成功", data);
        } catch (Exception e) {
            log.error("查询物资列表失败", e);
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public Result<Material> getMaterialDetail(@PathVariable Long id) {
        try {
            Material material = materialService.getMaterialDetail(id);
            return Result.success("查询成功", material);
        } catch (Exception e) {
            log.error("查询物资详情失败", e);
            return Result.error(404, e.getMessage());
        }
    }

    @GetMapping("/search")
    public Result<PageResult<Material>> searchMaterial(
            @RequestParam(defaultValue ="1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice) {
        try {
            Page<Material> list = materialService.searchMaterial(page,size,name, category, minPrice, maxPrice);
            return Result.success("查询成功", new PageResult<>(list.getTotal(), list.getRecords()));
        } catch (Exception e) {
            log.error("搜索物资失败", e);
            return Result.error(e.getMessage());
        }
    }

    @PostMapping
    public Result<Map<String, Object>> addMaterial(@RequestBody Material material) {
        try {
            Long id = materialService.addMaterial(material);
            Map<String, Object> data = new HashMap<>();
            data.put("id", id);
            return Result.success("新增成功", data);
        } catch (Exception e) {
            log.error("新增物资失败", e);
            return Result.error(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public Result<Void> deleteMaterial(@PathVariable Long id) {
        try {
            materialService.deleteMaterial(id);
            return Result.success("删除成功");
        } catch (Exception e) {
            log.error("删除物资失败", e);
            return Result.error(e.getMessage());
        }
    }
}
