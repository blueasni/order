/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package in.co.sixdee.bss.om.model.dto;

import java.io.Serializable;
import java.util.Date;
import lombok.Generated;

@Generated
public class SubOrderStageDTO
implements Serializable {
    private static final long serialVersionUID = 1L;
    private String id;
    private String subOrderId;
    private String name;
    private String stageCode;
    private String description;
    private String state;
    private String stateReason;
    private Date completionDate;
    private Date createDate;
    private Date lastUpdateDate;
    private boolean isInserted;
    private transient boolean dynamic;
    private String createdBy;
    private boolean commonStage;
    private String linkedActivity;
    private boolean retryEnable;
    private boolean skipEnable;
    private Integer executionOrder;
    private String linkedActivityType;
    private boolean rollbackStatus;

    public String getId() {
        return this.id;
    }

    public String getSubOrderId() {
        return this.subOrderId;
    }

    public String getName() {
        return this.name;
    }

    public String getStageCode() {
        return this.stageCode;
    }

    public String getDescription() {
        return this.description;
    }

    public String getState() {
        return this.state;
    }

    public String getStateReason() {
        return this.stateReason;
    }

    public Date getCompletionDate() {
        return this.completionDate;
    }

    public Date getCreateDate() {
        return this.createDate;
    }

    public Date getLastUpdateDate() {
        return this.lastUpdateDate;
    }

    public boolean isInserted() {
        return this.isInserted;
    }

    public boolean isDynamic() {
        return this.dynamic;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public boolean isCommonStage() {
        return this.commonStage;
    }

    public String getLinkedActivity() {
        return this.linkedActivity;
    }

    public boolean isRetryEnable() {
        return this.retryEnable;
    }

    public boolean isSkipEnable() {
        return this.skipEnable;
    }

    public Integer getExecutionOrder() {
        return this.executionOrder;
    }

    public String getLinkedActivityType() {
        return this.linkedActivityType;
    }

    public boolean isRollbackStatus() {
        return this.rollbackStatus;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setSubOrderId(String subOrderId) {
        this.subOrderId = subOrderId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setStageCode(String stageCode) {
        this.stageCode = stageCode;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setState(String state) {
        this.state = state;
    }

    public void setStateReason(String stateReason) {
        this.stateReason = stateReason;
    }

    public void setCompletionDate(Date completionDate) {
        this.completionDate = completionDate;
    }

    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }

    public void setLastUpdateDate(Date lastUpdateDate) {
        this.lastUpdateDate = lastUpdateDate;
    }

    public void setInserted(boolean isInserted) {
        this.isInserted = isInserted;
    }

    public void setDynamic(boolean dynamic) {
        this.dynamic = dynamic;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public void setCommonStage(boolean commonStage) {
        this.commonStage = commonStage;
    }

    public void setLinkedActivity(String linkedActivity) {
        this.linkedActivity = linkedActivity;
    }

    public void setRetryEnable(boolean retryEnable) {
        this.retryEnable = retryEnable;
    }

    public void setSkipEnable(boolean skipEnable) {
        this.skipEnable = skipEnable;
    }

    public void setExecutionOrder(Integer executionOrder) {
        this.executionOrder = executionOrder;
    }

    public void setLinkedActivityType(String linkedActivityType) {
        this.linkedActivityType = linkedActivityType;
    }

    public void setRollbackStatus(boolean rollbackStatus) {
        this.rollbackStatus = rollbackStatus;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof SubOrderStageDTO)) {
            return false;
        }
        SubOrderStageDTO other = (SubOrderStageDTO)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.isInserted() != other.isInserted()) {
            return false;
        }
        if (this.isCommonStage() != other.isCommonStage()) {
            return false;
        }
        if (this.isRetryEnable() != other.isRetryEnable()) {
            return false;
        }
        if (this.isSkipEnable() != other.isSkipEnable()) {
            return false;
        }
        if (this.isRollbackStatus() != other.isRollbackStatus()) {
            return false;
        }
        Integer this$executionOrder = this.getExecutionOrder();
        Integer other$executionOrder = other.getExecutionOrder();
        if (this$executionOrder == null ? other$executionOrder != null : !((Object)this$executionOrder).equals(other$executionOrder)) {
            return false;
        }
        String this$id = this.getId();
        String other$id = other.getId();
        if (this$id == null ? other$id != null : !this$id.equals(other$id)) {
            return false;
        }
        String this$subOrderId = this.getSubOrderId();
        String other$subOrderId = other.getSubOrderId();
        if (this$subOrderId == null ? other$subOrderId != null : !this$subOrderId.equals(other$subOrderId)) {
            return false;
        }
        String this$name = this.getName();
        String other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) {
            return false;
        }
        String this$stageCode = this.getStageCode();
        String other$stageCode = other.getStageCode();
        if (this$stageCode == null ? other$stageCode != null : !this$stageCode.equals(other$stageCode)) {
            return false;
        }
        String this$description = this.getDescription();
        String other$description = other.getDescription();
        if (this$description == null ? other$description != null : !this$description.equals(other$description)) {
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
        Date this$completionDate = this.getCompletionDate();
        Date other$completionDate = other.getCompletionDate();
        if (this$completionDate == null ? other$completionDate != null : !((Object)this$completionDate).equals(other$completionDate)) {
            return false;
        }
        Date this$createDate = this.getCreateDate();
        Date other$createDate = other.getCreateDate();
        if (this$createDate == null ? other$createDate != null : !((Object)this$createDate).equals(other$createDate)) {
            return false;
        }
        Date this$lastUpdateDate = this.getLastUpdateDate();
        Date other$lastUpdateDate = other.getLastUpdateDate();
        if (this$lastUpdateDate == null ? other$lastUpdateDate != null : !((Object)this$lastUpdateDate).equals(other$lastUpdateDate)) {
            return false;
        }
        String this$createdBy = this.getCreatedBy();
        String other$createdBy = other.getCreatedBy();
        if (this$createdBy == null ? other$createdBy != null : !this$createdBy.equals(other$createdBy)) {
            return false;
        }
        String this$linkedActivity = this.getLinkedActivity();
        String other$linkedActivity = other.getLinkedActivity();
        if (this$linkedActivity == null ? other$linkedActivity != null : !this$linkedActivity.equals(other$linkedActivity)) {
            return false;
        }
        String this$linkedActivityType = this.getLinkedActivityType();
        String other$linkedActivityType = other.getLinkedActivityType();
        return !(this$linkedActivityType == null ? other$linkedActivityType != null : !this$linkedActivityType.equals(other$linkedActivityType));
    }

    protected boolean canEqual(Object other) {
        return other instanceof SubOrderStageDTO;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        result = result * 59 + (this.isInserted() ? 79 : 97);
        result = result * 59 + (this.isCommonStage() ? 79 : 97);
        result = result * 59 + (this.isRetryEnable() ? 79 : 97);
        result = result * 59 + (this.isSkipEnable() ? 79 : 97);
        result = result * 59 + (this.isRollbackStatus() ? 79 : 97);
        Integer $executionOrder = this.getExecutionOrder();
        result = result * 59 + ($executionOrder == null ? 43 : ((Object)$executionOrder).hashCode());
        String $id = this.getId();
        result = result * 59 + ($id == null ? 43 : $id.hashCode());
        String $subOrderId = this.getSubOrderId();
        result = result * 59 + ($subOrderId == null ? 43 : $subOrderId.hashCode());
        String $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        String $stageCode = this.getStageCode();
        result = result * 59 + ($stageCode == null ? 43 : $stageCode.hashCode());
        String $description = this.getDescription();
        result = result * 59 + ($description == null ? 43 : $description.hashCode());
        String $state = this.getState();
        result = result * 59 + ($state == null ? 43 : $state.hashCode());
        String $stateReason = this.getStateReason();
        result = result * 59 + ($stateReason == null ? 43 : $stateReason.hashCode());
        Date $completionDate = this.getCompletionDate();
        result = result * 59 + ($completionDate == null ? 43 : ((Object)$completionDate).hashCode());
        Date $createDate = this.getCreateDate();
        result = result * 59 + ($createDate == null ? 43 : ((Object)$createDate).hashCode());
        Date $lastUpdateDate = this.getLastUpdateDate();
        result = result * 59 + ($lastUpdateDate == null ? 43 : ((Object)$lastUpdateDate).hashCode());
        String $createdBy = this.getCreatedBy();
        result = result * 59 + ($createdBy == null ? 43 : $createdBy.hashCode());
        String $linkedActivity = this.getLinkedActivity();
        result = result * 59 + ($linkedActivity == null ? 43 : $linkedActivity.hashCode());
        String $linkedActivityType = this.getLinkedActivityType();
        result = result * 59 + ($linkedActivityType == null ? 43 : $linkedActivityType.hashCode());
        return result;
    }

    public String toString() {
        return "SubOrderStageDTO(id=" + this.getId() + ", subOrderId=" + this.getSubOrderId() + ", name=" + this.getName() + ", stageCode=" + this.getStageCode() + ", description=" + this.getDescription() + ", state=" + this.getState() + ", stateReason=" + this.getStateReason() + ", completionDate=" + this.getCompletionDate() + ", createDate=" + this.getCreateDate() + ", lastUpdateDate=" + this.getLastUpdateDate() + ", isInserted=" + this.isInserted() + ", dynamic=" + this.isDynamic() + ", createdBy=" + this.getCreatedBy() + ", commonStage=" + this.isCommonStage() + ", linkedActivity=" + this.getLinkedActivity() + ", retryEnable=" + this.isRetryEnable() + ", skipEnable=" + this.isSkipEnable() + ", executionOrder=" + this.getExecutionOrder() + ", linkedActivityType=" + this.getLinkedActivityType() + ", rollbackStatus=" + this.isRollbackStatus() + ")";
    }
}

