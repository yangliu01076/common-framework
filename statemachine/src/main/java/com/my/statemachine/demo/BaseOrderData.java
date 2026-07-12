package com.my.statemachine.demo;

import lombok.Data;

/**
 * @author duoyian
 * @date 2026/7/10
 */
@Data
public class BaseOrderData {

    private OrderEventTypeEnum eventTypeEnum;
    private String orderId;
    private String orderStatus;
    private String orderType;
    private String orderSource;
}
