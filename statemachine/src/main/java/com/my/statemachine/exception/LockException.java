package com.my.statemachine.exception;

/**
 * @author duoyian
 * @date 2026/7/10
 */
public class LockException extends StateMachineException {
    private static final long serialVersionUID = -6774016137320887971L;

    public LockException(String message) {
        super(message);
    }
}
