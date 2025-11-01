/*
 * Decompiled with CFR 0.152.
 */
package in.co.sixdee.bss.om.model.dto.enrichment;

public class AccountInfo {
    private String accountId;
    private String chargingPattern;
    private String networkType;

    public String getAccountId() {
        return this.accountId;
    }

    public String getChargingPattern() {
        return this.chargingPattern;
    }

    public String getNetworkType() {
        return this.networkType;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public void setChargingPattern(String chargingPattern) {
        this.chargingPattern = chargingPattern;
    }

    public void setNetworkType(String networkType) {
        this.networkType = networkType;
    }
}

