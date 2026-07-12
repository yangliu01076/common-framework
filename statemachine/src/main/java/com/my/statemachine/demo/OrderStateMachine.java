package com.my.statemachine.demo;

import com.my.common.util.lock.DistributeLock;
import com.my.statemachine.AbstractStateMachine;
import com.my.statemachine.EventHandler;
import com.my.statemachine.demo.handler.CreateOrderHandler;
import com.my.statemachine.exception.BusinessException;
import com.my.statemachine.exception.LockException;
//import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.ConcurrentHashMap;


/**
 * @author duoyian
 * @date 2026/7/10
 */
//@Slf4j
public class OrderStateMachine
    <D extends BaseOrderData>
        extends AbstractStateMachine<D, OrderTrace, BaseOrderEvent<D, OrderTrace>> {

    private DistributeLock lock;

    @Override
    protected void initEventHandlers() {
        eventHandlerMap = new ConcurrentHashMap<>();
        eventHandlerMap.put(OrderEventTypeEnum.CREATE.name(), (EventHandler) new CreateOrderHandler());
        lock = new DistributeLock();
    }

    public OrderStateMachine() {
        this.initEventHandlers();
    }


    @Override
    protected void preHandle(BaseOrderEvent<D, OrderTrace> event) {

    }

    @Override
    protected void postHandle(BaseOrderEvent<D, OrderTrace> event) {

    }

    @Override
    protected void transitionWithLock(BaseOrderEvent<D, OrderTrace> event, EventHandler<D, OrderTrace, BaseOrderEvent<D, OrderTrace>> handler) {
        if (handler.requireLock()) {
            try {
                if (lock.lock(event.getLock())) {
                    handler.handle(event);
                } else {
                    throw new LockException("获取锁失败");
                }
            } catch (Exception e) {
                throw new BusinessException("状态机业务异常");
            } finally {
                lock.unlock(event.getLock());
            }
        }
    }

//    @Override
//    protected void preHandle(E event) {
//        event.checkEvent();
//    }
//
//    @Override
//    protected void postHandle(E event) {
//        // 打点记录
//    }
//
//    @Override
//    protected void transitionWithLock(E event,
//                                      EventHandler<D, OrderTrace, E> handler) {
//        if (handler.requireLock()) {
//           try {
//               if (lock.lock(event.getLock())) {
//                   handler.handle(event);
//               } else {
//                   throw new LockException("获取锁失败");
//               }
//           } catch (Exception e) {
//               throw new BusinessException("状态机业务异常");
//           } finally {
//               lock.unlock(event.getLock());
//           }
//        }
//    }
}
