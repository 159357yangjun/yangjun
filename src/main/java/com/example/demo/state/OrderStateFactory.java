package com.example.demo.state;

import com.example.demo.common.Constants;
import com.example.demo.common.exception.BusinessException;
import java.util.Map;
import java.util.HashMap;

// 工单状态工厂类：根据状态字符串获取对应的状态对象（工厂模式）
public class OrderStateFactory {
    // 存放所有工单状态的集合，key=状态名，value=状态实例
    private static final Map<String, OrderState> STATE_MAP = new HashMap<>();

    // 静态代码块：项目启动时就把所有状态加载到map里
    static {
        STATE_MAP.put(Constants.ORDER_PENDING, new PendingState());
        STATE_MAP.put(Constants.ORDER_REVIEWING, new ReviewingState());
        STATE_MAP.put(Constants.ORDER_COMPLETED, new CompletedState());
        STATE_MAP.put(Constants.ORDER_REJECTED, new RejectedState());
    }

    // 根据状态字符串获取对应的状态对象
    public static OrderState getState(String status) {
        // 从map中获取状态
        OrderState state = STATE_MAP.get(status);
        // 如果状态不存在，抛出异常
        if (state == null) {
            throw new BusinessException("未知工单状态: " + status);
        }
        // 返回对应的状态对象
        return state;
    }
}