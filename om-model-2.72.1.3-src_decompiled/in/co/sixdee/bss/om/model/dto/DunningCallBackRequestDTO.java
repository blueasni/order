/*
 * Decompiled with CFR 0.152.
 */
package in.co.sixdee.bss.om.model.dto;

import java.io.Serializable;

public class DunningCallBackRequestDTO
implements Serializable {
    private static final long serialVersionUID = -3280356495772067148L;
    private String orderId;
    private String status;
    private String reason;

    public String getOrderId() {
        return this.orderId;
    }

    public String getStatus() {
        return this.status;
    }

    public String getReason() {
        return this.reason;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof DunningCallBackRequestDTO)) {
            return false;
        }
        DunningCallBackRequestDTO other = (DunningCallBackRequestDTO)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$orderId = this.getOrderId();
        String other$orderId = other.getOrderId();
        if (this$orderId == null ? other$orderId != null : !this$orderId.equals(other$orderId)) {
            return false;
        }
        String this$status = this.getStatus();
        String other$status = other.getStatus();
        if (this$status == null ? other$status != null : !this$status.equals(other$status)) {
            return false;
        }
        String this$reason = this.getReason();
        String other$reason = other.getReason();
        return !(this$reason == null ? other$reason != null : !this$reason.equals(other$reason));
    }

    protected boolean canEqual(Object other) {
        return other instanceof DunningCallBackRequestDTO;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $orderId = this.getOrderId();
        result = result * 59 + ($orderId == null ? 43 : $orderId.hashCode());
        String $status = this.getStatus();
        result = result * 59 + ($status == null ? 43 : $status.hashCode());
        String $reason = this.getReason();
        result = result * 59 + ($reason == null ? 43 : $reason.hashCode());
        return result;
    }

    public String toString() {
        return "DunningCallBackRequestDTO(orderId=" + this.getOrderId() + ", status=" + this.getStatus() + ", reason=" + this.getReason() + ")";
    }
}

