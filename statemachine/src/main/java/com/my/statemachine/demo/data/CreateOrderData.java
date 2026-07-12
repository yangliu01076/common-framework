package com.my.statemachine.demo.data;

import com.my.statemachine.demo.BaseOrderData;
import com.my.statemachine.demo.OrderEventTypeEnum;

/**
 * @author duoyian
 * @date 2026/7/10
 */
public class CreateOrderData extends BaseOrderData {
    public CreateOrderData(String orderId) {
        super();
        this.setEventTypeEnum(OrderEventTypeEnum.CREATE);
        this.setOrderId(orderId);
        this.setOrderStatus("CREATED");
        this.setOrderType("NORMAL");
        this.setOrderSource("WEB");
    }
}
