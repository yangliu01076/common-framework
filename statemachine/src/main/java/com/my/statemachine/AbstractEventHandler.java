package com.my.statemachine;

import com.my.common.util.JsonUtils;
import com.my.statemachine.exception.FailConditionException;
import com.my.statemachine.exception.SameConditionException;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

/**
 * @author duoyian
 * @date 2026/7/10
 */
public abstract class AbstractEventHandler<D,T,TEvent extends Event<D,T>> implements EventHandler<D,T,TEvent> {
    public AbstractEventHandler() {
    }

    public void handle(TEvent event) {
        this.prepareEvent(event);
        this.guard(event);
        this.handleInternal(event);
    }

    protected abstract TEvent prepareEvent(TEvent var1);

    protected List<String> acceptStatus(TEvent event) {
        return Collections.singletonList("*");
    }

    protected abstract String eventStatus(TEvent var1);

    protected void guard(TEvent event) {
        String status = this.eventStatus(event);
        List<String> options = this.acceptStatus(event);
        if (options != null) {
            Optional<String> match = options.stream().filter((option) -> {
                return "*".equals(option) || option.equals(status);
            }).findFirst();
            if (!match.isPresent()) {
                if (this.isExpectedStatus(event, status)) {
                    throw new SameConditionException("[" + this.getClass().getSimpleName() + "]事件当前状态" + status + "已到达目标状态");
                }

                throw new FailConditionException("[" + this.getClass().getSimpleName() + "]事件当前状态" + status + "不符合事件前置状态"
                        + JsonUtils.toJson(options));
            }
        }

    }

    protected boolean isExpectedStatus(TEvent event, String status) {
        return false;
    }

    public boolean requireLock() {
        return true;
    }

    protected abstract void handleInternal(TEvent event);
}
