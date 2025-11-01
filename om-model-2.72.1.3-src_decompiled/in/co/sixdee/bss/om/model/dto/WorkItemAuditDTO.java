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
public class WorkItemAuditDTO
implements Serializable {
    private static final long serialVersionUID = 1L;
    private String id;
    private String orderId;
    private String subOrderId;
    private String workItemName;
    private String workitemId;
    private String workItemStatus;
    private boolean commonWorkItem;
    private String executionId;
    private boolean inserted;

    public String getId() {
        return this.id;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public String getSubOrderId() {
        return this.subOrderId;
    }

    public String getWorkItemName() {
        return this.workItemName;
    }

    public String getWorkitemId() {
        return this.workitemId;
    }

    public String getWorkItemStatus() {
        return this.workItemStatus;
    }

    public boolean isCommonWorkItem() {
        return this.commonWorkItem;
    }

    public String getExecutionId() {
        return this.executionId;
    }

    public boolean isInserted() {
        return this.inserted;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public void setSubOrderId(String subOrderId) {
        this.subOrderId = subOrderId;
    }

    public void setWorkItemName(String workItemName) {
        this.workItemName = workItemName;
    }

    public void setWorkitemId(String workitemId) {
        this.workitemId = workitemId;
    }

    public void setWorkItemStatus(String workItemStatus) {
        this.workItemStatus = workItemStatus;
    }

    public void setCommonWorkItem(boolean commonWorkItem) {
        this.commonWorkItem = commonWorkItem;
    }

    public void setExecutionId(String executionId) {
        this.executionId = executionId;
    }

    public void setInserted(boolean inserted) {
        this.inserted = inserted;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof WorkItemAuditDTO)) {
            return false;
        }
        WorkItemAuditDTO other = (WorkItemAuditDTO)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.isCommonWorkItem() != other.isCommonWorkItem()) {
            return false;
        }
        if (this.isInserted() != other.isInserted()) {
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
        String this$subOrderId = this.getSubOrderId();
        String other$subOrderId = other.getSubOrderId();
        if (this$subOrderId == null ? other$subOrderId != null : !this$subOrderId.equals(other$subOrderId)) {
            return false;
        }
        String this$workItemName = this.getWorkItemName();
        String other$workItemName = other.getWorkItemName();
        if (this$workItemName == null ? other$workItemName != null : !this$workItemName.equals(other$workItemName)) {
            return false;
        }
        String this$workitemId = this.getWorkitemId();
        String other$workitemId = other.getWorkitemId();
        if (this$workitemId == null ? other$workitemId != null : !this$workitemId.equals(other$workitemId)) {
            return false;
        }
        String this$workItemStatus = this.getWorkItemStatus();
        String other$workItemStatus = other.getWorkItemStatus();
        if (this$workItemStatus == null ? other$workItemStatus != null : !this$workItemStatus.equals(other$workItemStatus)) {
            return false;
        }
        String this$executionId = this.getExecutionId();
        String other$executionId = other.getExecutionId();
        return !(this$executionId == null ? other$executionId != null : !this$executionId.equals(other$executionId));
    }

    protected boolean canEqual(Object other) {
        return other instanceof WorkItemAuditDTO;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        result = result * 59 + (this.isCommonWorkItem() ? 79 : 97);
        result = result * 59 + (this.isInserted() ? 79 : 97);
        String $id = this.getId();
        result = result * 59 + ($id == null ? 43 : $id.hashCode());
        String $orderId = this.getOrderId();
        result = result * 59 + ($orderId == null ? 43 : $orderId.hashCode());
        String $subOrderId = this.getSubOrderId();
        result = result * 59 + ($subOrderId == null ? 43 : $subOrderId.hashCode());
        String $workItemName = this.getWorkItemName();
        result = result * 59 + ($workItemName == null ? 43 : $workItemName.hashCode());
        String $workitemId = this.getWorkitemId();
        result = result * 59 + ($workitemId == null ? 43 : $workitemId.hashCode());
        String $workItemStatus = this.getWorkItemStatus();
        result = result * 59 + ($workItemStatus == null ? 43 : $workItemStatus.hashCode());
        String $executionId = this.getExecutionId();
        result = result * 59 + ($executionId == null ? 43 : $executionId.hashCode());
        return result;
    }

    public String toString() {
        return "WorkItemAuditDTO(id=" + this.getId() + ", orderId=" + this.getOrderId() + ", subOrderId=" + this.getSubOrderId() + ", workItemName=" + this.getWorkItemName() + ", workitemId=" + this.getWorkitemId() + ", workItemStatus=" + this.getWorkItemStatus() + ", commonWorkItem=" + this.isCommonWorkItem() + ", executionId=" + this.getExecutionId() + ", inserted=" + this.isInserted() + ")";
    }
}

