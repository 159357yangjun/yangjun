package com.example.demo.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.entity.OperationLog;
import com.example.demo.mapper.OperationLogMapper;
import com.example.demo.vo.PageResult;
import org.springframework.stereotype.Service;

@Service
public class OperationLogService extends ServiceImpl<OperationLogMapper, OperationLog> {

    public void log(Long userId, String username, String action, String module, String detail, String ip) {
        OperationLog log = new OperationLog();
        log.setUserId(userId);
        log.setUsername(username);
        log.setAction(action);
        log.setModule(module);
        log.setDetail(detail);
        log.setIp(ip);
        save(log);
    }

    public PageResult<OperationLog> listLogs(int page, int pageSize) {
        Page<OperationLog> pageParam = new Page<>(page, pageSize);
        IPage<OperationLog> result = page(pageParam);
        return new PageResult<>(result.getRecords(), result.getTotal(), page, pageSize);
    }
}
