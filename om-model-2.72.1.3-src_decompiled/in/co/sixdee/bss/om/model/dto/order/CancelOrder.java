/*
 * Decompiled with CFR 0.152.
 */
package in.co.sixdee.bss.om.model.dto.order;

import java.io.Serializable;

public class CancelOrder
implements Serializable {
    private static final long serialVersionUID = -1206253656641799515L;
    private String orderId;
    private String comments;

    public String getOrderId() {
        return this.orderId;
    }

    public String getComments() {
        return this.comments;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public String toString() {
        return "CancelOrder(orderId=" + this.getOrderId() + ", comments=" + this.getComments() + ")";
    }
}

