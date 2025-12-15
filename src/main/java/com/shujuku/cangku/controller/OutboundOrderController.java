package com.shujuku.cangku.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shujuku.cangku.common.PageResult;
import com.shujuku.cangku.common.Result;
import com.shujuku.cangku.entity.OutboundOrder;
import com.shujuku.cangku.service.OutboundOrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


@RestController
@Slf4j
@RequestMapping("/api/outbound")
@RequiredArgsConstructor
public class OutboundOrderController {

    private final OutboundOrderService outboundOrderService;

    @GetMapping
    public Result<PageResult<OutboundOrder>> getOutboundOrderList(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) Long warehouseId,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate) {
        try {
            Page<OutboundOrder> pageResult = outboundOrderService.getOutboundOrderPage(
                    page, size, warehouseId, status, startDate, endDate);
            PageResult<OutboundOrder> data = new PageResult<>(pageResult.getTotal(), pageResult.getRecords());
            return Result.success("查询成功", data);
        } catch (Exception e) {
            log.error("查询出库单列表失败", e);
            return Result.error(e.getMessage());
        }
    }


    @GetMapping("/{id}")
    public Result<OutboundOrder> getOutboundOrderDetail(@PathVariable Long id) {
        try {
            OutboundOrder order = outboundOrderService.getOutboundOrderDetail(id);
            return Result.success("查询成功", order);
        } catch (Exception e) {
            log.error("查询出库单详情失败", e);
            return Result.error(404, e.getMessage());
        }
    }

    @GetMapping("/search")
    public Result<PageResult<OutboundOrder>> searchOutboundOrder(
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer size,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Long warehouseId,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String department,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate) {
        try {
            Page<OutboundOrder> list = outboundOrderService.searchOutboundOrder(
                   page,size, keyword, warehouseId, type, department, status, startDate, endDate);
            return Result.success("查询成功", new PageResult<>(list.getTotal(), list.getRecords()));
        } catch (Exception e) {
            log.error("搜索出库单失败", e);
            return Result.error(e.getMessage());
        }
    }


    @PostMapping
    public Result<Map<String, Object>> createOutboundOrder(@RequestBody OutboundOrder outboundOrder) {
        try {
            OutboundOrder order = outboundOrderService.createOutboundOrder(outboundOrder);
            Map<String, Object> data = new HashMap<>();
            data.put("id", order.getId());
            data.put("orderNo", order.getOrderNo());
            return Result.success("创建成功", data);
        } catch (Exception e) {
            log.error("创建出库单失败", e);
            return Result.error(e.getMessage());
        }
    }


    @PutMapping("/{id}/confirm")
    public Result<Void> confirmOutbound(@PathVariable Long id, @RequestBody Map<String, String> params) {
        try {
            String operator = params.get("operator");
            String remark = params.get("remark");
            outboundOrderService.confirmOutbound(id, operator, remark);
            return Result.success("确认出库成功");
        } catch (Exception e) {
            log.error("确认出库失败", e);
            return Result.error(e.getMessage());
        }
    }


    @DeleteMapping("/{id}")
    public Result<Void> deleteOutboundOrder(@PathVariable Long id) {
        try {
            outboundOrderService.deleteOutboundOrder(id);
            return Result.success("删除成功");
        } catch (Exception e) {
            log.error("删除出库单失败", e);
            return Result.error(e.getMessage());
        }
    }
}
