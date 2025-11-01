/*
 * Decompiled with CFR 0.152.
 */
package in.co.sixdee.bss.common.core;

import java.io.Serializable;

public class PendingOrders
implements Serializable {
    private static final long serialVersionUID = 1L;
    private String orderId;
    private String orderType;
    private String orderState;

    public String getOrderId() {
        return this.orderId;
    }

    public String getOrderType() {
        return this.orderType;
    }

    public String getOrderState() {
        return this.orderState;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public void setOrderType(String orderType) {
        this.orderType = orderType;
    }

    public void setOrderState(String orderState) {
        this.orderState = orderState;
    }

    public PendingOrders() {
    }

    public PendingOrders(String orderId, String orderType, String orderState) {
        this.orderId = orderId;
        this.orderType = orderType;
        this.orderState = orderState;
    }
}

