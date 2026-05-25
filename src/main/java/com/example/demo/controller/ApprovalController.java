package com.example.demo.controller;

import com.example.demo.annotation.RequireLogin;
import com.example.demo.annotation.RequireRole;
import com.example.demo.common.Constants;
import com.example.demo.common.Result;
import com.example.demo.dto.ApprovalDTO;
import com.example.demo.entity.ApprovalRecord;
import com.example.demo.service.ApprovalService;
import com.example.demo.service.OperationLogService;
import com.example.demo.service.WorkOrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//完整一段业务
@RestController
@RequestMapping("/api/auditor/approvals")//设置接口地址前缀
@Tag(name = "审批管理")
public class ApprovalController {
    private final ApprovalService approvalService;
    private final WorkOrderService workOrderService;
    private final OperationLogService operationLogService;

    public ApprovalController(ApprovalService approvalService, WorkOrderService workOrderService, OperationLogService operationLogService) {
        this.approvalService = approvalService;
        this.workOrderService = workOrderService;
        this.operationLogService = operationLogService;
    }

    @PostMapping
    @RequireLogin
    @RequireRole({"ADMIN", "AUDITOR"})
    @Operation(summary = "审批工单")
    //ApprovalDTO类接收前端传的json数据，配置信息
    public Result<ApprovalRecord> approve(@RequestBody ApprovalDTO dto, HttpServletRequest request) {
        Long approverId = (Long) request.getAttribute("userId");//获取当前登录用户的ID
        String username = (String) request.getAttribute("username");//获取当前登录用户的用户名
//        获取当前登录用户的ID和用户名
        if (Constants.ACTION_APPROVE.equals(dto.getAction())) {//前后端比较
            workOrderService.approveOrder(dto.getOrderId(), approverId, dto.getComment());//审批通过
        } else if (Constants.ACTION_REJECT.equals(dto.getAction())) {
            workOrderService.rejectOrder(dto.getOrderId(), approverId, dto.getComment());//审批拒绝
        } else {
            return Result.error("无效的审批操作");
        }
//创建审批记录
        ApprovalRecord record = new ApprovalRecord();
        record.setOrderId(dto.getOrderId());//设置工单ID
        record.setApproverId(approverId);//设置审批人ID
        record.setAction(dto.getAction());//设置审批操作
        record.setComment(dto.getComment());//设置审批意见
        approvalService.createRecord(record);//保存审批记录

        operationLogService.log(approverId, username, dto.getAction() + "_ORDER", "审批", "审批工单: " + dto.getOrderId() + " 操作: " + dto.getAction(), request.getRemoteAddr());//记录操作日志
        return Result.success(record);
    }

    @GetMapping("/{orderId}")//查询审批记录
    @RequireLogin//登录验证
    @Operation(summary = "查询审批记录")
    //获取URL参数
    public Result<List<ApprovalRecord>> records(@PathVariable Long orderId) {
        return Result.success(approvalService.findByOrderId(orderId));
    }
}
