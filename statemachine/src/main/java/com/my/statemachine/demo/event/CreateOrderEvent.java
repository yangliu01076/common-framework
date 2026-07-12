package com.my.statemachine.demo.event;

import com.my.statemachine.demo.OrderTrace;
import com.my.statemachine.demo.data.CreateOrderData;
import com.my.statemachine.demo.BaseOrderEvent;

/**
 * @author duoyian
 * @date 2026/7/10
 */
public class CreateOrderEvent extends BaseOrderEvent<CreateOrderData, OrderTrace> {
    @Override
    public CreateOrderData getEventData() {
        return null;
    }

    @Override
    public OrderTrace getEventTrace() {
        return null;
    }
}
