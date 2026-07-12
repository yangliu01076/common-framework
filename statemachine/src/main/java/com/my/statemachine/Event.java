package com.my.statemachine;

/**
 * @author duoyian
 * @date 2026/7/10
 */
public interface Event<D, T> {
    String getEventType();

    String getEventReferenceID();

    D getEventData();

    T getEventTrace();

    String getLock();
}
