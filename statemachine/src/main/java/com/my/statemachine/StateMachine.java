package com.my.statemachine;

/**
 * @author duoyian
 * @date 2026/7/10
 */
public interface StateMachine<D, T, TEvent extends Event<D, T>> {
    void transition(TEvent event);
}
