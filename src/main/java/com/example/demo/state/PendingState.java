package com.example.demo.state;

import com.example.demo.common.exception.BusinessException;
import com.example.demo.entity.WorkOrder;

public class PendingState implements OrderState {
    @Override
    public String getStateName() { return "PENDING"; }

    @Override
    public void submit(WorkOrder order) {
        throw new BusinessException("工单已提交，无需重复提交");
    }

    @Override
    public void review(WorkOrder order) {
        order.setStatus("REVIEWING");
    }

    @Override
    public void approve(WorkOrder order, String comment) {
        throw new BusinessException("待处理工单需先进入审核状态");
    }

    @Override
    public void reject(WorkOrder order, String comment) {
        throw new BusinessException("待处理工单需先进入审核状态");
    }
}
