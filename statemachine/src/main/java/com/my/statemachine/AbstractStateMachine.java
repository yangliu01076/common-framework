package com.my.statemachine;

import com.my.statemachine.exception.StateMachineException;
//import lombok.extern.slf4j.Slf4j;

import java.util.Map;


/**
 * @author duoyian
 * @date 2026/7/10
 */
//@Slf4j
public abstract class AbstractStateMachine<D,T,TEvent extends Event<D,T>> implements StateMachine<D,T,TEvent>, EventHandlerRegister<D,T,TEvent> {
    protected Map<String, EventHandler<D,T,TEvent>> eventHandlerMap;

    public AbstractStateMachine() {
    }

    protected abstract void initEventHandlers();

    public void transition(TEvent event) {
        EventHandler<D, T, TEvent> handler = this.eventHandlerMap.get(event.getEventType());
        if (null == handler) {
            throw new StateMachineException(String.format("未提供事件类型处理器: %s", event.getEventType()));
        } else {
            this.preHandle(event);

            try {
                if (handler.requireLock()) {
                    this.transitionWithLock(event, handler);
                } else {
                    handler.handle(event);
                }
            } finally {
                this.postHandle(event);
            }

        }
    }

    protected abstract void preHandle(TEvent event);

    protected abstract void postHandle(TEvent event);

    protected abstract void transitionWithLock(TEvent event, EventHandler<D,T,TEvent> handler);

    public void register(EventHandler<D,T,TEvent> handler) {
        eventHandlerMap.put(handler.getType(), handler);
    }

    public Map<String, EventHandler<D, T, TEvent>> getEventHandlerMap() {
        return eventHandlerMap;
    }
}
