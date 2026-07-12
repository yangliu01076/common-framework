package com.my.statemachine.exception;

/**
 * @author duoyian
 * @date 2026/7/10
 */
public final class SameConditionException extends StateMachineException {
    private static final long serialVersionUID = 67492023592638114L;

    public SameConditionException(String message) {
        super(message);
    }
}
