package com.my.statemachine.exception;

/**
 * @author duoyian
 * @date 2026/7/10
 */
public class FailConditionException extends StateMachineException {
    private static final long serialVersionUID = -342514147723433496L;

    public FailConditionException(String message) {
        super(message);
    }
}
