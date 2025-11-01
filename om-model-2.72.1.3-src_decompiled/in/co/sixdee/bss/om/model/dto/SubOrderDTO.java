/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package in.co.sixdee.bss.om.model.dto;

import java.io.Serializable;
import lombok.Generated;

@Generated
public class SubOrderDTO
implements Serializable {
    private static final long serialVersionUID = 1L;
    private String id;
    private String orderId;
    private String action;
    private String state;
    private String stateReason;
    private String serviceId;
    private Integer quantity;

    public String getId() {
        return this.id;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public String getAction() {
        return this.action;
    }

    public String getState() {
        return this.state;
    }

    public String getStateReason() {
        return this.stateReason;
    }

    public String getServiceId() {
        return this.serviceId;
    }

    public Integer getQuantity() {
        return this.quantity;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public void setState(String state) {
        this.state = state;
    }

    public void setStateReason(String stateReason) {
        this.stateReason = stateReason;
    }

    public void setServiceId(String serviceId) {
        this.serviceId = serviceId;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof SubOrderDTO)) {
            return false;
        }
        SubOrderDTO other = (SubOrderDTO)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Integer this$quantity = this.getQuantity();
        Integer other$quantity = other.getQuantity();
        if (this$quantity == null ? other$quantity != null : !((Object)this$quantity).equals(other$quantity)) {
            return false;
        }
        String this$id = this.getId();
        String other$id = other.getId();
        if (this$id == null ? other$id != null : !this$id.equals(other$id)) {
            return false;
        }
        String this$orderId = this.getOrderId();
        String other$orderId = other.getOrderId();
        if (this$orderId == null ? other$orderId != null : !this$orderId.equals(other$orderId)) {
            return false;
        }
        String this$action = this.getAction();
        String other$action = other.getAction();
        if (this$action == null ? other$action != null : !this$action.equals(other$action)) {
            return false;
        }
        String this$state = this.getState();
        String other$state = other.getState();
        if (this$state == null ? other$state != null : !this$state.equals(other$state)) {
            return false;
        }
        String this$stateReason = this.getStateReason();
        String other$stateReason = other.getStateReason();
        if (this$stateReason == null ? other$stateReason != null : !this$stateReason.equals(other$stateReason)) {
            return false;
        }
        String this$serviceId = this.getServiceId();
        String other$serviceId = other.getServiceId();
        return !(this$serviceId == null ? other$serviceId != null : !this$serviceId.equals(other$serviceId));
    }

    protected boolean canEqual(Object other) {
        return other instanceof SubOrderDTO;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Integer $quantity = this.getQuantity();
        result = result * 59 + ($quantity == null ? 43 : ((Object)$quantity).hashCode());
        String $id = this.getId();
        result = result * 59 + ($id == null ? 43 : $id.hashCode());
        String $orderId = this.getOrderId();
        result = result * 59 + ($orderId == null ? 43 : $orderId.hashCode());
        String $action = this.getAction();
        result = result * 59 + ($action == null ? 43 : $action.hashCode());
        String $state = this.getState();
        result = result * 59 + ($state == null ? 43 : $state.hashCode());
        String $stateReason = this.getStateReason();
        result = result * 59 + ($stateReason == null ? 43 : $stateReason.hashCode());
        String $serviceId = this.getServiceId();
        result = result * 59 + ($serviceId == null ? 43 : $serviceId.hashCode());
        return result;
    }

    public String toString() {
        return "SubOrderDTO(id=" + this.getId() + ", orderId=" + this.getOrderId() + ", action=" + this.getAction() + ", state=" + this.getState() + ", stateReason=" + this.getStateReason() + ", serviceId=" + this.getServiceId() + ", quantity=" + this.getQuantity() + ")";
    }
}

