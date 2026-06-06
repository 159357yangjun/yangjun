package com.example.demo.controller;

import com.example.demo.annotation.PreventDuplicate;
import com.example.demo.annotation.RequireLogin;
import com.example.demo.common.Result;
import com.example.demo.dto.AiAnalysisDTO;
import com.example.demo.entity.WorkOrder;
import com.example.demo.service.AiSimulateService;
import com.example.demo.service.OperationLogService;
import com.example.demo.service.WorkOrderService;
import com.example.demo.vo.AiAnalysisVO;
import com.example.demo.vo.OrderStatsVO;
import com.example.demo.vo.PageResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@Tag(name = "工单管理")
public class WorkOrderController {
    private final WorkOrderService workOrderService;
    private final OperationLogService operationLogService;
    private final AiSimulateService aiSimulateService;

    public WorkOrderController(WorkOrderService workOrderService, OperationLogService operationLogService, AiSimulateService aiSimulateService) {
        this.workOrderService = workOrderService;
        this.operationLogService = operationLogService;
        this.aiSimulateService = aiSimulateService;
    }

    @PostMapping
    @RequireLogin
    @PreventDuplicate
    @Operation(summary = "创建工单")
    public Result<WorkOrder> create(@RequestBody WorkOrder order, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        String username = (String) request.getAttribute("username");
        order.setCreatorId(userId);
        WorkOrder created = workOrderService.createOrder(order);
        operationLogService.log(userId, username, "CREATE_ORDER", "工单", "创建工单: " + order.getTitle(), request.getRemoteAddr());
        return Result.success(created);
    }

    @GetMapping
    @RequireLogin
    @Operation(summary = "查询工单列表")
    public Result<PageResult<WorkOrder>> list(
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) Long creatorId,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int pageSize,
            HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        String role = (String) request.getAttribute("role");
        return Result.success(workOrderService.listOrders(type, status, creatorId, page, pageSize, userId, role));
    }

    @GetMapping("/{id}")
    @RequireLogin
    @Operation(summary = "查询工单详情")
    public Result<WorkOrder> detail(@PathVariable Long id, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        String role = (String) request.getAttribute("role");
        return Result.success(workOrderService.findById(id, userId, role));
    }

    @PutMapping("/{id}")
    @RequireLogin
    @Operation(summary = "更新工单")
    public Result<WorkOrder> update(@PathVariable Long id, @RequestBody WorkOrder order, HttpServletRequest request) {
        order.setId(id);
        Long userId = (Long) request.getAttribute("userId");
        String username = (String) request.getAttribute("username");
        String role = (String) request.getAttribute("role");
        WorkOrder updated = workOrderService.updateOrder(order, userId, role);
        operationLogService.log(userId, username, "UPDATE_ORDER", "工单", "更新工单: " + id, request.getRemoteAddr());
        return Result.success(updated);
    }

    @DeleteMapping("/{id}")
    @RequireLogin
    @Operation(summary = "删除工单")
    public Result<Void> delete(@PathVariable Long id, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        String username = (String) request.getAttribute("username");
        String role = (String) request.getAttribute("role");
        workOrderService.deleteOrder(id, userId, role);
        operationLogService.log(userId, username, "DELETE_ORDER", "工单", "删除工单: " + id, request.getRemoteAddr());
        return Result.success();
    }

    @PutMapping("/{id}/review")
    @RequireLogin
    @Operation(summary = "提交审核")
    public Result<Void> review(@PathVariable Long id, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        String username = (String) request.getAttribute("username");
        String role = (String) request.getAttribute("role");
        workOrderService.reviewOrder(id, userId, role);
        operationLogService.log(userId, username, "REVIEW_ORDER", "工单", "提交审核工单: " + id, request.getRemoteAddr());
        return Result.success();
    }

    @PutMapping("/{id}/resubmit")
    @RequireLogin
    @Operation(summary = "重新提交")
    public Result<Void> resubmit(@PathVariable Long id, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        String username = (String) request.getAttribute("username");
        String role = (String) request.getAttribute("role");
        workOrderService.resubmitOrder(id, userId, role);
        operationLogService.log(userId, username, "RESUBMIT_ORDER", "工单", "重新提交工单: " + id, request.getRemoteAddr());
        return Result.success();
    }

    @GetMapping("/stats")
    @RequireLogin
    @Operation(summary = "工单统计")
    public Result<OrderStatsVO> stats() {
        return Result.success(workOrderService.getStats());
    }

    @PostMapping("/ai-analysis")
    @Operation(summary = "AI分析工单")
    public Result<AiAnalysisVO> aiAnalysis(@RequestBody AiAnalysisDTO dto) {
        return Result.success(aiSimulateService.generateAnalysis(dto));
    }
}
