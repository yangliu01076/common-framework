package com.my.statemachine.exception;

/**
 * @author duoyian
 * @date 2026/7/10
 */
public class BusinessException extends RuntimeException {
    private static final long serialVersionUID = 6297290685693951812L;

    public BusinessException(String message) {
        super(message);
    }
}
