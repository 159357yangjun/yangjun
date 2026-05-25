package com.example.demo.state;

import com.example.demo.common.exception.BusinessException;
import com.example.demo.entity.WorkOrder;

public class CompletedState implements OrderState {
    @Override
    public String getStateName() { return "COMPLETED"; }

    @Override
    public void submit(WorkOrder order) {
        throw new BusinessException("工单已完成，无法操作");
    }

    @Override
    public void review(WorkOrder order) {
        throw new BusinessException("工单已完成，无法操作");
    }

    @Override
    public void approve(WorkOrder order, String comment) {
        throw new BusinessException("工单已完成，无法操作");
    }

    @Override
    public void reject(WorkOrder order, String comment) {
        throw new BusinessException("工单已完成，无法操作");
    }
}
