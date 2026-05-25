package com.example.demo.state;

import com.example.demo.common.exception.BusinessException;
import com.example.demo.entity.WorkOrder;

public class RejectedState implements OrderState {
    @Override
    public String getStateName() { return "REJECTED"; }

    @Override
    public void submit(WorkOrder order) {
        order.setStatus("PENDING");
    }

    @Override
    public void review(WorkOrder order) {
        throw new BusinessException("已驳回工单需重新提交后再审核");
    }

    @Override
    public void approve(WorkOrder order, String comment) {
        throw new BusinessException("已驳回工单需重新提交后再审核");
    }

    @Override
    public void reject(WorkOrder order, String comment) {
        throw new BusinessException("工单已驳回，无需重复驳回");
    }
}
