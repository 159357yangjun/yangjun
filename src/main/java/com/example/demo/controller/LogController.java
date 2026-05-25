package com.example.demo.controller;

import com.example.demo.annotation.RequireLogin;
import com.example.demo.annotation.RequireRole;
import com.example.demo.common.Result;
import com.example.demo.entity.OperationLog;
import com.example.demo.service.OperationLogService;
import com.example.demo.vo.PageResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/logs")
@Tag(name = "操作日志")
public class LogController {
    private final OperationLogService operationLogService;

    public LogController(OperationLogService operationLogService) {
        this.operationLogService = operationLogService;
    }

    @GetMapping
    @RequireLogin
    @RequireRole({"ADMIN"})
    @Operation(summary = "查询操作日志")
    public Result<PageResult<OperationLog>> list(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "20") int pageSize) {
        return Result.success(operationLogService.listLogs(page, pageSize));
    }
}
