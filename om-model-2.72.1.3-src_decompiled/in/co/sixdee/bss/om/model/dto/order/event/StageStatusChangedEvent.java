/*
 * Decompiled with CFR 0.152.
 */
package in.co.sixdee.bss.om.model.dto.order.event;

import java.io.Serializable;

public class StageStatusChangedEvent
implements Serializable {
    private static final long serialVersionUID = 8631681487902308899L;
    private Boolean isCommonTask;
    private String subOrderId;
    private String orderId;
    private String stageId;
    private String stageName;
    private String stageStatus;
    private String errorCode;
    private String errorDesc;
    private String stageExecutionOrder;
    private String stageDescription;
    private String stageCode;
    private String system;
    private boolean rollbacked;

    public Boolean getIsCommonTask() {
        return this.isCommonTask;
    }

    public String getSubOrderId() {
        return this.subOrderId;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public String getStageId() {
        return this.stageId;
    }

    public String getStageName() {
        return this.stageName;
    }

    public String getStageStatus() {
        return this.stageStatus;
    }

    public String getErrorCode() {
        return this.errorCode;
    }

    public String getErrorDesc() {
        return this.errorDesc;
    }

    public String getStageExecutionOrder() {
        return this.stageExecutionOrder;
    }

    public String getStageDescription() {
        return this.stageDescription;
    }

    public String getStageCode() {
        return this.stageCode;
    }

    public String getSystem() {
        return this.system;
    }

    public boolean isRollbacked() {
        return this.rollbacked;
    }

    public void setIsCommonTask(Boolean isCommonTask) {
        this.isCommonTask = isCommonTask;
    }

    public void setSubOrderId(String subOrderId) {
        this.subOrderId = subOrderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public void setStageId(String stageId) {
        this.stageId = stageId;
    }

    public void setStageName(String stageName) {
        this.stageName = stageName;
    }

    public void setStageStatus(String stageStatus) {
        this.stageStatus = stageStatus;
    }

    public void setErrorCode(String errorCode) {
        this.errorCode = errorCode;
    }

    public void setErrorDesc(String errorDesc) {
        this.errorDesc = errorDesc;
    }

    public void setStageExecutionOrder(String stageExecutionOrder) {
        this.stageExecutionOrder = stageExecutionOrder;
    }

    public void setStageDescription(String stageDescription) {
        this.stageDescription = stageDescription;
    }

    public void setStageCode(String stageCode) {
        this.stageCode = stageCode;
    }

    public void setSystem(String system) {
        this.system = system;
    }

    public void setRollbacked(boolean rollbacked) {
        this.rollbacked = rollbacked;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof StageStatusChangedEvent)) {
            return false;
        }
        StageStatusChangedEvent other = (StageStatusChangedEvent)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.isRollbacked() != other.isRollbacked()) {
            return false;
        }
        Boolean this$isCommonTask = this.getIsCommonTask();
        Boolean other$isCommonTask = other.getIsCommonTask();
        if (this$isCommonTask == null ? other$isCommonTask != null : !((Object)this$isCommonTask).equals(other$isCommonTask)) {
            return false;
        }
        String this$subOrderId = this.getSubOrderId();
        String other$subOrderId = other.getSubOrderId();
        if (this$subOrderId == null ? other$subOrderId != null : !this$subOrderId.equals(other$subOrderId)) {
            return false;
        }
        String this$orderId = this.getOrderId();
        String other$orderId = other.getOrderId();
        if (this$orderId == null ? other$orderId != null : !this$orderId.equals(other$orderId)) {
            return false;
        }
        String this$stageId = this.getStageId();
        String other$stageId = other.getStageId();
        if (this$stageId == null ? other$stageId != null : !this$stageId.equals(other$stageId)) {
            return false;
        }
        String this$stageName = this.getStageName();
        String other$stageName = other.getStageName();
        if (this$stageName == null ? other$stageName != null : !this$stageName.equals(other$stageName)) {
            return false;
        }
        String this$stageStatus = this.getStageStatus();
        String other$stageStatus = other.getStageStatus();
        if (this$stageStatus == null ? other$stageStatus != null : !this$stageStatus.equals(other$stageStatus)) {
            return false;
        }
        String this$errorCode = this.getErrorCode();
        String other$errorCode = other.getErrorCode();
        if (this$errorCode == null ? other$errorCode != null : !this$errorCode.equals(other$errorCode)) {
            return false;
        }
        String this$errorDesc = this.getErrorDesc();
        String other$errorDesc = other.getErrorDesc();
        if (this$errorDesc == null ? other$errorDesc != null : !this$errorDesc.equals(other$errorDesc)) {
            return false;
        }
        String this$stageExecutionOrder = this.getStageExecutionOrder();
        String other$stageExecutionOrder = other.getStageExecutionOrder();
        if (this$stageExecutionOrder == null ? other$stageExecutionOrder != null : !this$stageExecutionOrder.equals(other$stageExecutionOrder)) {
            return false;
        }
        String this$stageDescription = this.getStageDescription();
        String other$stageDescription = other.getStageDescription();
        if (this$stageDescription == null ? other$stageDescription != null : !this$stageDescription.equals(other$stageDescription)) {
            return false;
        }
        String this$stageCode = this.getStageCode();
        String other$stageCode = other.getStageCode();
        if (this$stageCode == null ? other$stageCode != null : !this$stageCode.equals(other$stageCode)) {
            return false;
        }
        String this$system = this.getSystem();
        String other$system = other.getSystem();
        return !(this$system == null ? other$system != null : !this$system.equals(other$system));
    }

    protected boolean canEqual(Object other) {
        return other instanceof StageStatusChangedEvent;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        result = result * 59 + (this.isRollbacked() ? 79 : 97);
        Boolean $isCommonTask = this.getIsCommonTask();
        result = result * 59 + ($isCommonTask == null ? 43 : ((Object)$isCommonTask).hashCode());
        String $subOrderId = this.getSubOrderId();
        result = result * 59 + ($subOrderId == null ? 43 : $subOrderId.hashCode());
        String $orderId = this.getOrderId();
        result = result * 59 + ($orderId == null ? 43 : $orderId.hashCode());
        String $stageId = this.getStageId();
        result = result * 59 + ($stageId == null ? 43 : $stageId.hashCode());
        String $stageName = this.getStageName();
        result = result * 59 + ($stageName == null ? 43 : $stageName.hashCode());
        String $stageStatus = this.getStageStatus();
        result = result * 59 + ($stageStatus == null ? 43 : $stageStatus.hashCode());
        String $errorCode = this.getErrorCode();
        result = result * 59 + ($errorCode == null ? 43 : $errorCode.hashCode());
        String $errorDesc = this.getErrorDesc();
        result = result * 59 + ($errorDesc == null ? 43 : $errorDesc.hashCode());
        String $stageExecutionOrder = this.getStageExecutionOrder();
        result = result * 59 + ($stageExecutionOrder == null ? 43 : $stageExecutionOrder.hashCode());
        String $stageDescription = this.getStageDescription();
        result = result * 59 + ($stageDescription == null ? 43 : $stageDescription.hashCode());
        String $stageCode = this.getStageCode();
        result = result * 59 + ($stageCode == null ? 43 : $stageCode.hashCode());
        String $system = this.getSystem();
        result = result * 59 + ($system == null ? 43 : $system.hashCode());
        return result;
    }

    public String toString() {
        return "StageStatusChangedEvent(isCommonTask=" + this.getIsCommonTask() + ", subOrderId=" + this.getSubOrderId() + ", orderId=" + this.getOrderId() + ", stageId=" + this.getStageId() + ", stageName=" + this.getStageName() + ", stageStatus=" + this.getStageStatus() + ", errorCode=" + this.getErrorCode() + ", errorDesc=" + this.getErrorDesc() + ", stageExecutionOrder=" + this.getStageExecutionOrder() + ", stageDescription=" + this.getStageDescription() + ", stageCode=" + this.getStageCode() + ", system=" + this.getSystem() + ", rollbacked=" + this.isRollbacked() + ")";
    }
}

