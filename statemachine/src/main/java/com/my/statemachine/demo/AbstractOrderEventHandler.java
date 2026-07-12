package com.my.statemachine.demo;

import com.my.common.util.JsonUtils;
import com.my.statemachine.AbstractEventHandler;
import com.my.statemachine.EventHandlerRegister;
import com.my.statemachine.exception.FailConditionException;
import com.my.statemachine.exception.IgnoreFailConditionException;

import java.util.List;


/**
 * @author duoyian
 * @date 2026/7/10
 */
public abstract class AbstractOrderEventHandler
    <D extends BaseOrderData>
        extends AbstractEventHandler<D, OrderTrace, BaseOrderEvent<D,OrderTrace>> {

    private EventHandlerRegister<D,OrderTrace,BaseOrderEvent<D,OrderTrace>> eventHandlerRegister;

    @Override
    protected BaseOrderEvent<D,OrderTrace> prepareEvent(BaseOrderEvent<D,OrderTrace> event) {
        String orderId = event.getOrderId();
        OrderTrace trace = new OrderTrace();
        trace.setTraceId(orderId);
        return event;
    }

    public void guard(BaseOrderEvent<D,OrderTrace> event) {
        String status = eventStatus(event);
        List<String> notSupportStatus = notSupportStatus(event);
        List<String> ignoreStatus = ignoreStatus(event);
        List<String> acceptStatus = acceptStatus(event);
        if (notSupportStatus.contains(status)) {
            throw new FailConditionException("[" + this.getClass().getSimpleName() + "]事件当前状态" + status + "不支持"
                    + JsonUtils.toJson(event));
        }
        if (ignoreStatus.contains(status)) {
            throw new IgnoreFailConditionException("[" + this.getClass().getSimpleName() + "]事件当前状态" + status + "忽略"
                    + JsonUtils.toJson(event));
        }
        if (acceptStatus.contains(status)) {
            return;
        }
        throw new FailConditionException("[" + this.getClass().getSimpleName() + "]事件当前状态" + status + "不符合事件前置状态"
                + JsonUtils.toJson(acceptStatus));
    }

    protected abstract List<String> notSupportStatus(BaseOrderEvent<D,OrderTrace> event);
    protected abstract List<String> ignoreStatus(BaseOrderEvent<D,OrderTrace> event);
    protected abstract List<String> acceptStatus(BaseOrderEvent<D,OrderTrace> event);
    @Override
    protected String eventStatus(BaseOrderEvent<D,OrderTrace> event) {
        return event.getData().getEventTypeEnum().name();
    }
}
