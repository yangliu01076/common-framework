package com.my.statemachine;

import com.my.statemachine.Event;
import com.my.statemachine.EventHandler;

/**
 * @author duoyian
 * @date 2026/7/10
 */
public interface EventHandlerRegister<D, T, E extends Event<D, T>> {
    void register(EventHandler<D, T, E> handler);
}
