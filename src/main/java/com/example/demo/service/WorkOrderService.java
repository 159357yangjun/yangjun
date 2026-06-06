package com.example.demo.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.common.Constants;
import com.example.demo.common.exception.BusinessException;
import com.example.demo.entity.WorkOrder;
import com.example.demo.mapper.WorkOrderMapper;
import com.example.demo.state.OrderStateFactory;
import com.example.demo.vo.OrderStatsVO;
import com.example.demo.vo.PageResult;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class WorkOrderService extends ServiceImpl<WorkOrderMapper, WorkOrder> {

    public WorkOrder createOrder(WorkOrder order) {
        order.setStatus(Constants.ORDER_PENDING);
        save(order);
        return baseMapper.findDetailById(order.getId());
    }

    private void checkAccess(WorkOrder order, Long userId, String role) {
        if (!"ADMIN".equals(role) && !"AUDITOR".equals(role) && !order.getCreatorId().equals(userId)) {
            throw new BusinessException(403, "权限不足，无法操作此工单");
        }
    }

    public WorkOrder findById(Long id, Long userId, String role) {
        WorkOrder order = baseMapper.findDetailById(id);
        if (order == null) {
            throw new BusinessException("工单不存在");
        }
        checkAccess(order, userId, role);
        return order;
    }

    public WorkOrder findById(Long id) {
        WorkOrder order = baseMapper.findDetailById(id);
        if (order == null) {
            throw new BusinessException("工单不存在");
        }
        return order;
    }

    public PageResult<WorkOrder> listOrders(String type, String status, Long creatorId, int page, int pageSize, Long currentUserId, String role) {
        Page<WorkOrder> pageParam = new Page<>(page, pageSize);
        // If not admin/auditor, only show own orders
        if (!"ADMIN".equals(role) && !"AUDITOR".equals(role)) {
            creatorId = currentUserId;
        }
        IPage<WorkOrder> result = baseMapper.selectPageWithNames(pageParam, type, status, creatorId);
        return new PageResult<>(result.getRecords(), result.getTotal(), page, pageSize);
    }

    public WorkOrder updateOrder(WorkOrder order, Long userId, String role) {
        WorkOrder existing = getById(order.getId());
        checkAccess(existing, userId, role);
        updateById(order);
        return baseMapper.findDetailById(order.getId());
    }

    public void deleteOrder(Long id, Long userId, String role) {
        WorkOrder existing = getById(id);
        checkAccess(existing, userId, role);
        removeById(id);
    }

    public void reviewOrder(Long id, Long userId, String role) {
        WorkOrder order = getById(id);
        checkAccess(order, userId, role);
        OrderStateFactory.getState(order.getStatus()).review(order);
        updateById(order);
    }

    public void approveOrder(Long id, Long approverId, String comment) {
        WorkOrder order = getById(id);
        OrderStateFactory.getState(order.getStatus()).approve(order, comment);
        order.setAssigneeId(approverId);
        updateById(order);
    }

    public void rejectOrder(Long id, Long approverId, String comment) {
        WorkOrder order = getById(id);
        OrderStateFactory.getState(order.getStatus()).reject(order, comment);
        order.setAssigneeId(approverId);
        updateById(order);
    }

    public void resubmitOrder(Long id, Long userId, String role) {
        WorkOrder order = getById(id);
        checkAccess(order, userId, role);
        OrderStateFactory.getState(order.getStatus()).submit(order);
        updateById(order);
    }

    public OrderStatsVO getStats() {
        List<Map<String, Object>> typeStats = baseMapper.countByType();
        List<Map<String, Object>> statusStats = baseMapper.countByStatus();
        int total = typeStats.stream().mapToInt(m -> ((Number) m.get("cnt")).intValue()).sum();
        OrderStatsVO vo = new OrderStatsVO();
        vo.setTotal(total);
        vo.setTypeStats(typeStats);
        vo.setStatusStats(statusStats);
        return vo;
    }
}
