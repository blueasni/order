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
public class Fnf
implements Serializable {
    private static final long serialVersionUID = 1L;
    private String serviceId;
    private String accountType;
    private String fnfTariffPlan;
    private String fnfGroupId;
    private String fnfGroupType;
    private String fnfSeqId;
    private String chargeForUpdate;
    @ApiModelProperty(value="")
    private List<FnfMembers> fnfMembers;
    @ApiModelProperty(value="")
    private List<Subscription> subscriptions;

    public String getServiceId() {
        return this.serviceId;
    }

    public String getAccountType() {
        return this.accountType;
    }

    public String getFnfTariffPlan() {
        return this.fnfTariffPlan;
    }

    public String getFnfGroupId() {
        return this.fnfGroupId;
    }

    public String getFnfGroupType() {
        return this.fnfGroupType;
    }

    public String getFnfSeqId() {
        return this.fnfSeqId;
    }

    public String getChargeForUpdate() {
        return this.chargeForUpdate;
    }

    public List<FnfMembers> getFnfMembers() {
        return this.fnfMembers;
    }

    public List<Subscription> getSubscriptions() {
        return this.subscriptions;
    }

    public void setServiceId(String serviceId) {
        this.serviceId = serviceId;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public void setFnfTariffPlan(String fnfTariffPlan) {
        this.fnfTariffPlan = fnfTariffPlan;
    }

    public void setFnfGroupId(String fnfGroupId) {
        this.fnfGroupId = fnfGroupId;
    }

    public void setFnfGroupType(String fnfGroupType) {
        this.fnfGroupType = fnfGroupType;
    }

    public void setFnfSeqId(String fnfSeqId) {
        this.fnfSeqId = fnfSeqId;
    }

    public void setChargeForUpdate(String chargeForUpdate) {
        this.chargeForUpdate = chargeForUpdate;
    }

    public void setFnfMembers(List<FnfMembers> fnfMembers) {
        this.fnfMembers = fnfMembers;
    }

    public void setSubscriptions(List<Subscription> subscriptions) {
        this.subscriptions = subscriptions;
    }

    public String toString() {
        return "Fnf(serviceId=" + this.getServiceId() + ", accountType=" + this.getAccountType() + ", fnfTariffPlan=" + this.getFnfTariffPlan() + ", fnfGroupId=" + this.getFnfGroupId() + ", fnfGroupType=" + this.getFnfGroupType() + ", fnfSeqId=" + this.getFnfSeqId() + ", chargeForUpdate=" + this.getChargeForUpdate() + ", fnfMembers=" + this.getFnfMembers() + ", subscriptions=" + this.getSubscriptions() + ")";
    }
}

