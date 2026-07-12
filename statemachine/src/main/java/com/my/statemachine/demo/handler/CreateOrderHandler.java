package com.my.statemachine.demo.handler;

import com.my.statemachine.EventHandler;
import com.my.statemachine.demo.*;
import com.my.statemachine.demo.data.CreateOrderData;
import com.my.statemachine.demo.event.CreateOrderEvent;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author duoyian
 * @date 2026/7/10
 */
public class CreateOrderHandler extends AbstractOrderEventHandler<CreateOrderData> {



    @Override
    public String getType() {
        return OrderEventTypeEnum.CREATE.name();
    }


    @Override
    protected void handleInternal(BaseOrderEvent<CreateOrderData, OrderTrace> event) {

    }

    @Override
    protected List<String> notSupportStatus(BaseOrderEvent<CreateOrderData, OrderTrace> event) {
        return null;
    }

    @Override
    protected List<String> ignoreStatus(BaseOrderEvent<CreateOrderData, OrderTrace> event) {
        return null;
    }

    @Override
    protected List<String> acceptStatus(BaseOrderEvent<CreateOrderData, OrderTrace> event) {
        return null;
    }
}
