/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 *  io.swagger.annotations.ApiModelProperty
 */
package in.co.sixdee.bss.om.model.dto.order;

import in.co.sixdee.bss.om.model.dto.order.FnfMembers;
import in.co.sixdee.bss.om.model.dto.order.Subscription;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;
import java.util.List;

@ApiModel
public class GroupManagement
implements Serializable {
    private static final long serialVersionUID = 1L;
    private String accountId;
    private String groupId;
    private String groupName;
    private String networkType;
    private String status;
    private String serviceId;
    private String planId;
    private String fleetId;
    private String groupSeqId;
    private String deleteType;
    private String groupDesc;
    private String groupAccountId;
    private List<Subscription> subscriptions;
    private String memberSeqId;
    private String groupInitiatorMsisdn;
    private String groupPlanId;
    @ApiModelProperty(value="")
    private List<FnfMembers> members;
    private String charge;

    public String getAccountId() {
        return this.accountId;
    }

    public String getGroupId() {
        return this.groupId;
    }

    public String getGroupName() {
        return this.groupName;
    }

    public String getNetworkType() {
        return this.networkType;
    }

    public String getStatus() {
        return this.status;
    }

    public String getServiceId() {
        return this.serviceId;
    }

    public String getPlanId() {
        return this.planId;
    }

    public String getFleetId() {
        return this.fleetId;
    }

    public String getGroupSeqId() {
        return this.groupSeqId;
    }

    public String getDeleteType() {
        return this.deleteType;
    }

    public String getGroupDesc() {
        return this.groupDesc;
    }

    public String getGroupAccountId() {
        return this.groupAccountId;
    }

    public List<Subscription> getSubscriptions() {
        return this.subscriptions;
    }

    public String getMemberSeqId() {
        return this.memberSeqId;
    }

    public String getGroupInitiatorMsisdn() {
        return this.groupInitiatorMsisdn;
    }

    public String getGroupPlanId() {
        return this.groupPlanId;
    }

    public List<FnfMembers> getMembers() {
        return this.members;
    }

    public String getCharge() {
        return this.charge;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public void setNetworkType(String networkType) {
        this.networkType = networkType;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setServiceId(String serviceId) {
        this.serviceId = serviceId;
    }

    public void setPlanId(String planId) {
        this.planId = planId;
    }

    public void setFleetId(String fleetId) {
        this.fleetId = fleetId;
    }

    public void setGroupSeqId(String groupSeqId) {
        this.groupSeqId = groupSeqId;
    }

    public void setDeleteType(String deleteType) {
        this.deleteType = deleteType;
    }

    public void setGroupDesc(String groupDesc) {
        this.groupDesc = groupDesc;
    }

    public void setGroupAccountId(String groupAccountId) {
        this.groupAccountId = groupAccountId;
    }

    public void setSubscriptions(List<Subscription> subscriptions) {
        this.subscriptions = subscriptions;
    }

    public void setMemberSeqId(String memberSeqId) {
        this.memberSeqId = memberSeqId;
    }

    public void setGroupInitiatorMsisdn(String groupInitiatorMsisdn) {
        this.groupInitiatorMsisdn = groupInitiatorMsisdn;
    }

    public void setGroupPlanId(String groupPlanId) {
        this.groupPlanId = groupPlanId;
    }

    public void setMembers(List<FnfMembers> members) {
        this.members = members;
    }

    public void setCharge(String charge) {
        this.charge = charge;
    }

    public String toString() {
        return "GroupManagement(accountId=" + this.getAccountId() + ", groupId=" + this.getGroupId() + ", groupName=" + this.getGroupName() + ", networkType=" + this.getNetworkType() + ", status=" + this.getStatus() + ", serviceId=" + this.getServiceId() + ", planId=" + this.getPlanId() + ", fleetId=" + this.getFleetId() + ", groupSeqId=" + this.getGroupSeqId() + ", deleteType=" + this.getDeleteType() + ", groupDesc=" + this.getGroupDesc() + ", groupAccountId=" + this.getGroupAccountId() + ", subscriptions=" + this.getSubscriptions() + ", memberSeqId=" + this.getMemberSeqId() + ", groupInitiatorMsisdn=" + this.getGroupInitiatorMsisdn() + ", groupPlanId=" + this.getGroupPlanId() + ", members=" + this.getMembers() + ", charge=" + this.getCharge() + ")";
    }
}

