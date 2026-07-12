package com.my;

import com.my.statemachine.demo.BaseOrderData;
import com.my.statemachine.demo.BaseOrderEvent;
import com.my.statemachine.demo.OrderStateMachine;
import com.my.statemachine.demo.OrderTrace;
import com.my.statemachine.demo.data.CreateOrderData;
import com.my.statemachine.demo.event.CreateOrderEvent;

/**
 * @author duoyian
 * @date 2026/7/10
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        OrderStateMachine<BaseOrderData> orderStateMachine = new OrderStateMachine<>();
        BaseOrderEvent<BaseOrderData, OrderTrace> event = new BaseOrderEvent<>();
        CreateOrderData createOrderData = new CreateOrderData("123");
        event.setData(createOrderData);
        OrderTrace orderTrace = new OrderTrace();
        event.setTrace(orderTrace);
        orderStateMachine.transition(event);

    }
}