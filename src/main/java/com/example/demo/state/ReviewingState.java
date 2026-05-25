package com.example.demo.state;

import com.example.demo.common.exception.BusinessException;
import com.example.demo.entity.WorkOrder;

public class ReviewingState implements OrderState {
    @Override
    public String getStateName() { return "REVIEWING"; }

    @Override
    public void submit(WorkOrder order) {
        throw new BusinessException("工单审核中，无法重复提交");
    }

    @Override
    public void review(WorkOrder order) {
        throw new BusinessException("工单已在审核中");
    }

    @Override
    public void approve(WorkOrder order, String comment) {
        order.setStatus("COMPLETED");
    }

    @Override
    public void reject(WorkOrder order, String comment) {
        order.setStatus("REJECTED");
    }
}
