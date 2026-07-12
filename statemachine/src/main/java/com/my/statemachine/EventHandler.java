package com.my.statemachine;

/**
 * @author duoyian
 * @date 2026/7/10
 */
public interface EventHandler<D,T,TEvent extends Event<D,T>> {
    void handle(TEvent var1);

    boolean requireLock();

    String getType();
}
