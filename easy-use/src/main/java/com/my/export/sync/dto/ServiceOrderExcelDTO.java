package com.my.export.sync.dto;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * @author duoyian
 * @date 2026/7/13
 */
@Data
public class ServiceOrderExcelDTO implements Serializable {

    private static final long serialVersionUID = -3424862233015189156L;

    @ExcelProperty("服务单号")
    private String serviceOrderSn;                                  // 服务单号

    @ExcelProperty("订单号")
    private String orderSn;                                         // 订单号

    @ExcelProperty("服务商名称")
    private String providerName;                                    // 服务商名称

    @ExcelProperty("服务状态")
    private String bizStatus;                                       // 服务状态

    @ExcelProperty("服务单创建时间")
    private String gmtCreate;                                       // 服务单创建时间

    @ExcelProperty("状态更新时间")
    private String gmtUpdate;                                       // 状态更新时间

}
