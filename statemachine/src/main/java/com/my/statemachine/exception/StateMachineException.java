package com.my.statemachine.exception;

/**
 * @author duoyian
 * @date 2026/7/10
 */
public class StateMachineException extends RuntimeException {
    private static final long serialVersionUID = 2135372534373355893L;

    public StateMachineException(String message) {
        super(message);
    }
}
