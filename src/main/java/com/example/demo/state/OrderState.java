package com.example.demo.state;

import com.example.demo.entity.WorkOrder;

public interface OrderState {
    String getStateName();
    void submit(WorkOrder order);
    void review(WorkOrder order);
    void approve(WorkOrder order, String comment);
    void reject(WorkOrder order, String comment);
}
