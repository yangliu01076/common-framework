package com.my.statemachine.exception;

/**
 * @author duoyian
 * @date 2026/7/10
 */
public class IgnoreFailConditionException extends StateMachineException {
    private static final long serialVersionUID = 8216242540390130635L;

    public IgnoreFailConditionException(String message) {
        super(message);
    }
}
