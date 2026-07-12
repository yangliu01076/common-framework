package com.my.statemachine.demo;

import com.my.statemachine.Event;
import lombok.Data;

/**
 * @author duoyian
 * @date 2026/7/10
 */
@Data
public class BaseOrderEvent<D extends BaseOrderData, T extends OrderTrace> implements Event<D, T> {

    private D data;
    private T trace;
    private String eventType;
    private String eventReferenceID;
    private String lock;
    private String orderId;

    @Override
    public String getEventType() {
        return data.getEventTypeEnum().name();
    }

    @Override
    public D getEventData() {
        return data;
    }

    @Override
    public T getEventTrace() {
        return trace;
    }

    public String getLock() {
        return this.lock = data.getOrderId() + ":" + lock;
    }

    public void checkEvent(){

    }
}
