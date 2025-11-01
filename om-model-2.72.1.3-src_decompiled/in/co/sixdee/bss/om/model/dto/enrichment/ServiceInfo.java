/*
 * Decompiled with CFR 0.152.
 */
package in.co.sixdee.bss.om.model.dto.enrichment;

public class ServiceInfo {
    private String serviceId;
    private String serviceSeqId;
    private String ocsSeqId;
    private String bPartyServiceId;
    private String bPartyServiceSeqId;
    private String bPartyOcsSeqId;
    private String chargingPattern;
    private String accountId;
    private String networkServiceId;
    private String shortCodeIdentification;

    public String getServiceId() {
        return this.serviceId;
    }

    public String getServiceSeqId() {
        return this.serviceSeqId;
    }

    public String getOcsSeqId() {
        return this.ocsSeqId;
    }

    public String getBPartyServiceId() {
        return this.bPartyServiceId;
    }

    public String getBPartyServiceSeqId() {
        return this.bPartyServiceSeqId;
    }

    public String getBPartyOcsSeqId() {
        return this.bPartyOcsSeqId;
    }

    public String getChargingPattern() {
        return this.chargingPattern;
    }

    public String getAccountId() {
        return this.accountId;
    }

    public String getNetworkServiceId() {
        return this.networkServiceId;
    }

    public String getShortCodeIdentification() {
        return this.shortCodeIdentification;
    }

    public void setServiceId(String serviceId) {
        this.serviceId = serviceId;
    }

    public void setServiceSeqId(String serviceSeqId) {
        this.serviceSeqId = serviceSeqId;
    }

    public void setOcsSeqId(String ocsSeqId) {
        this.ocsSeqId = ocsSeqId;
    }

    public void setBPartyServiceId(String bPartyServiceId) {
        this.bPartyServiceId = bPartyServiceId;
    }

    public void setBPartyServiceSeqId(String bPartyServiceSeqId) {
        this.bPartyServiceSeqId = bPartyServiceSeqId;
    }

    public void setBPartyOcsSeqId(String bPartyOcsSeqId) {
        this.bPartyOcsSeqId = bPartyOcsSeqId;
    }

    public void setChargingPattern(String chargingPattern) {
        this.chargingPattern = chargingPattern;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public void setNetworkServiceId(String networkServiceId) {
        this.networkServiceId = networkServiceId;
    }

    public void setShortCodeIdentification(String shortCodeIdentification) {
        this.shortCodeIdentification = shortCodeIdentification;
    }
}

