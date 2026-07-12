package com.my.statemachine.demo;

import lombok.Data;

/**
 * @author duoyian
 * @date 2026/7/10
 */
@Data
public class OrderTrace {
    private String traceId;
    private String traceType;
    private String traceStatus;
    private String traceMessage;
}
