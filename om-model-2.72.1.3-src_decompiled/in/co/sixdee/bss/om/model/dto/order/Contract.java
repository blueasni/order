/*
 * Decompiled with CFR 0.152.
 */
package in.co.sixdee.bss.om.model.dto.order;

import in.co.sixdee.bss.om.model.dto.order.Charge;
import java.io.Serializable;
import java.util.List;

public class Contract
implements Serializable {
    private static final long serialVersionUID = -333243850982514939L;
    private List<Charge> contractCharges;
    private String contractDesc;
    private String autoMethod;
    private String contractType;
    private String contractPlanId;
    private String contractName;
    private String activationDate;
    private String expiryDate;
    private String linkedPlanId;
    private String totalContractAmount;
    private String contractPeriod;
    private String contractFrequency;
    private String contractPlanName;
    private String accountId;
    private String contractId;
    private boolean waveOffFlag;
    private String serviceId;

    public String toString() {
        return "Contract(contractCharges=" + this.getContractCharges() + ", contractDesc=" + this.getContractDesc() + ", autoMethod=" + this.getAutoMethod() + ", contractType=" + this.getContractType() + ", contractPlanId=" + this.getContractPlanId() + ", contractName=" + this.getContractName() + ", activationDate=" + this.getActivationDate() + ", expiryDate=" + this.getExpiryDate() + ", linkedPlanId=" + this.getLinkedPlanId() + ", totalContractAmount=" + this.getTotalContractAmount() + ", contractPeriod=" + this.getContractPeriod() + ", contractFrequency=" + this.getContractFrequency() + ", contractPlanName=" + this.getContractPlanName() + ", accountId=" + this.getAccountId() + ", contractId=" + this.getContractId() + ", waveOffFlag=" + this.isWaveOffFlag() + ", serviceId=" + this.getServiceId() + ")";
    }

    public List<Charge> getContractCharges() {
        return this.contractCharges;
    }

    public String getContractDesc() {
        return this.contractDesc;
    }

    public String getAutoMethod() {
        return this.autoMethod;
    }

    public String getContractType() {
        return this.contractType;
    }

    public String getContractPlanId() {
        return this.contractPlanId;
    }

    public String getContractName() {
        return this.contractName;
    }

    public String getActivationDate() {
        return this.activationDate;
    }

    public String getExpiryDate() {
        return this.expiryDate;
    }

    public String getLinkedPlanId() {
        return this.linkedPlanId;
    }

    public String getTotalContractAmount() {
        return this.totalContractAmount;
    }

    public String getContractPeriod() {
        return this.contractPeriod;
    }

    public String getContractFrequency() {
        return this.contractFrequency;
    }

    public String getContractPlanName() {
        return this.contractPlanName;
    }

    public String getAccountId() {
        return this.accountId;
    }

    public String getContractId() {
        return this.contractId;
    }

    public boolean isWaveOffFlag() {
        return this.waveOffFlag;
    }

    public String getServiceId() {
        return this.serviceId;
    }

    public void setContractCharges(List<Charge> contractCharges) {
        this.contractCharges = contractCharges;
    }

    public void setContractDesc(String contractDesc) {
        this.contractDesc = contractDesc;
    }

    public void setAutoMethod(String autoMethod) {
        this.autoMethod = autoMethod;
    }

    public void setContractType(String contractType) {
        this.contractType = contractType;
    }

    public void setContractPlanId(String contractPlanId) {
        this.contractPlanId = contractPlanId;
    }

    public void setContractName(String contractName) {
        this.contractName = contractName;
    }

    public void setActivationDate(String activationDate) {
        this.activationDate = activationDate;
    }

    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate;
    }

    public void setLinkedPlanId(String linkedPlanId) {
        this.linkedPlanId = linkedPlanId;
    }

    public void setTotalContractAmount(String totalContractAmount) {
        this.totalContractAmount = totalContractAmount;
    }

    public void setContractPeriod(String contractPeriod) {
        this.contractPeriod = contractPeriod;
    }

    public void setContractFrequency(String contractFrequency) {
        this.contractFrequency = contractFrequency;
    }

    public void setContractPlanName(String contractPlanName) {
        this.contractPlanName = contractPlanName;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public void setContractId(String contractId) {
        this.contractId = contractId;
    }

    public void setWaveOffFlag(boolean waveOffFlag) {
        this.waveOffFlag = waveOffFlag;
    }

    public void setServiceId(String serviceId) {
        this.serviceId = serviceId;
    }
}

