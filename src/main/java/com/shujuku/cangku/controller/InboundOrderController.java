package com.shujuku.cangku.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shujuku.cangku.common.PageResult;
import com.shujuku.cangku.common.Result;
import com.shujuku.cangku.entity.InboundOrder;
import com.shujuku.cangku.service.InboundOrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@Slf4j
@RequestMapping("/api/inbound")
@RequiredArgsConstructor
public class InboundOrderController {

    private final InboundOrderService inboundOrderService;

    @GetMapping
    public Result<PageResult<InboundOrder>> getInboundOrderList(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) Long warehouseId,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate) {
        try {
            Page<InboundOrder> pageResult = inboundOrderService.getInboundOrderPage(
                    page, size, warehouseId, status, startDate, endDate);
            PageResult<InboundOrder> data = new PageResult<>(pageResult.getTotal(), pageResult.getRecords());
            return Result.success("查询成功", data);
        } catch (Exception e) {
            log.error("查询入库单列表失败", e);
            return Result.error(e.getMessage());
        }
    }


    @GetMapping("/{id}")
    public Result<InboundOrder> getInboundOrderDetail(@PathVariable Long id) {
        try {
            InboundOrder order = inboundOrderService.getInboundOrderDetail(id);
            return Result.success("查询成功", order);
        } catch (Exception e) {
            log.error("查询入库单详情失败", e);
            return Result.error(404, e.getMessage());
        }
    }

    @GetMapping("/search")
    public Result<PageResult<InboundOrder>> searchInboundOrder(
            @RequestParam Integer page,
            @RequestParam Integer size,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Long warehouseId,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate) {
        try {
            Page<InboundOrder> list = inboundOrderService.searchInboundOrder(
                   page,size, keyword, warehouseId, type, status, startDate, endDate);
            return Result.success("查询成功", new PageResult<>(list.getTotal(), list.getRecords()));
        } catch (Exception e) {
            log.error("搜索入库单失败", e);
            return Result.error(e.getMessage());
        }
    }


    @PostMapping
    public Result<Map<String, Object>> createInboundOrder(@RequestBody InboundOrder inboundOrder) {
        try {
            InboundOrder order = inboundOrderService.createInboundOrder(inboundOrder);
            Map<String, Object> data = new HashMap<>();
            data.put("id", order.getId());
            data.put("orderNo", order.getOrderNo());
            return Result.success("创建成功", data);
        } catch (Exception e) {
            log.error("创建入库单失败", e);
            return Result.error(e.getMessage());
        }
    }

    @PutMapping("/{id}/confirm")
    public Result<Void> confirmInbound(@PathVariable Long id, @RequestBody Map<String, String> params) {
        try {
            String operator = params.get("operator");
            String remark = params.get("remark");
            inboundOrderService.confirmInbound(id, operator, remark);
            return Result.success("确认入库成功");
        } catch (Exception e) {
            log.error("确认入库失败", e);
            return Result.error(e.getMessage());
        }
    }


    @DeleteMapping("/{id}")
    public Result<Void> deleteInboundOrder(@PathVariable Long id) {
        try {
            inboundOrderService.deleteInboundOrder(id);
            return Result.success("删除成功");
        } catch (Exception e) {
            log.error("删除入库单失败", e);
            return Result.error(e.getMessage());
        }
    }
}
