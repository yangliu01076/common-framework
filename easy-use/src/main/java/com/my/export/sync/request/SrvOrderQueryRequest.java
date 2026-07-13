package com.my.export.sync.request;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * @author duoyian
 * @date 2026/7/13
 */
@Data
public class SrvOrderQueryRequest implements Serializable {
    private static final long serialVersionUID = 2591803590129231729L;

    /**
     * 商家id
     */
    private Long mallId;

    /**
     * 订单号
     */
    private String orderSn;

    /**
     * 商品ID
     */
    private Long goodsId;

    /**
     * 服务单号
     */
    private String srvOrderSn;

    /**
     * 服务类型
     */
    private String serviceType;

    /**
     * 服务商编码
     */
    private String providerCode;

    /**
     * 服务状态
     */
    private Integer bizStatus;

    /**
     * 创建开始时间
     */
    private Long startCreateTime;

    /**
     * 创建结束时间
     */
    private Long endCreateTime;

    /**
     * 页码
     */
    private Integer pageNo;

    /**
     * 分页大小
     */
    private Integer pageSize;

    /**
     * 售后状态
     */
    private Integer callbackStatus;

    /**
     * 服务商code列表
     */
    private List<String> providerCodeList;

    /**
     * 排序类型
     */
    private Integer sortType;

    /**
     * 服务商商家id
     */
    private Long serviceSubMallId;

    /**
     * 服务商品订单号
     */
    private String serviceSubOrderSn;
}