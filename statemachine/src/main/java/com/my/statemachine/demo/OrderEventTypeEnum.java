package com.my.statemachine.demo;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author duoyian
 * @date 2026/7/10
 */
@Getter
@AllArgsConstructor
public enum OrderEventTypeEnum {
    CREATE("创建"),
    PAY("支付"),
    CANCEL("取消"),
    CONFIRM("确认"),
    FINISH("完成"),
    REFUND("退款"),
    CLOSE("关闭");

    private final String desc;
}
