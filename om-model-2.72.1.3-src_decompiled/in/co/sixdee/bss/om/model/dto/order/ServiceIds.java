/*
 * Decompiled with CFR 0.152.
 */
package in.co.sixdee.bss.om.model.dto.order;

import java.io.Serializable;

public class ServiceIds
implements Serializable {
    private static final long serialVersionUID = 8464029857696902382L;
    private String serviceId;
    private String ocsServiceSeqId;
    private String subOrderId;
    private String chargingPattern;
    private String serviceSeqId;
    private String networkServiceId;
    private boolean invalid;
    private String failureReason;

    public String getServiceId() {
        return this.serviceId;
    }

    public String getOcsServiceSeqId() {
        return this.ocsServiceSeqId;
    }

    public String getSubOrderId() {
        return this.subOrderId;
    }

    public String getChargingPattern() {
        return this.chargingPattern;
    }

    public String getServiceSeqId() {
        return this.serviceSeqId;
    }

    public String getNetworkServiceId() {
        return this.networkServiceId;
    }

    public boolean isInvalid() {
        return this.invalid;
    }

    public String getFailureReason() {
        return this.failureReason;
    }

    public void setServiceId(String serviceId) {
        this.serviceId = serviceId;
    }

    public void setOcsServiceSeqId(String ocsServiceSeqId) {
        this.ocsServiceSeqId = ocsServiceSeqId;
    }

    public void setSubOrderId(String subOrderId) {
        this.subOrderId = subOrderId;
    }

    public void setChargingPattern(String chargingPattern) {
        this.chargingPattern = chargingPattern;
    }

    public void setServiceSeqId(String serviceSeqId) {
        this.serviceSeqId = serviceSeqId;
    }

    public void setNetworkServiceId(String networkServiceId) {
        this.networkServiceId = networkServiceId;
    }

    public void setInvalid(boolean invalid) {
        this.invalid = invalid;
    }

    public void setFailureReason(String failureReason) {
        this.failureReason = failureReason;
    }

    public String toString() {
        return "ServiceIds(serviceId=" + this.getServiceId() + ", ocsServiceSeqId=" + this.getOcsServiceSeqId() + ", subOrderId=" + this.getSubOrderId() + ", chargingPattern=" + this.getChargingPattern() + ", serviceSeqId=" + this.getServiceSeqId() + ", networkServiceId=" + this.getNetworkServiceId() + ", invalid=" + this.isInvalid() + ", failureReason=" + this.getFailureReason() + ")";
    }
}

