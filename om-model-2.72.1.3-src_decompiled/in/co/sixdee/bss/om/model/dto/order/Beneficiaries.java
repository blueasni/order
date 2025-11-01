/*
 * Decompiled with CFR 0.152.
 */
package in.co.sixdee.bss.om.model.dto.order;

import java.io.Serializable;

public class Beneficiaries
implements Serializable {
    private static final long serialVersionUID = 1L;
    private String msisdn;
    private String quota;
    private String beneficiaryMsisdn;
    private String groupSeqId;
    private String ocsServiceSeqId;

    public String getMsisdn() {
        return this.msisdn;
    }

    public String getQuota() {
        return this.quota;
    }

    public String getBeneficiaryMsisdn() {
        return this.beneficiaryMsisdn;
    }

    public String getGroupSeqId() {
        return this.groupSeqId;
    }

    public String getOcsServiceSeqId() {
        return this.ocsServiceSeqId;
    }

    public void setMsisdn(String msisdn) {
        this.msisdn = msisdn;
    }

    public void setQuota(String quota) {
        this.quota = quota;
    }

    public void setBeneficiaryMsisdn(String beneficiaryMsisdn) {
        this.beneficiaryMsisdn = beneficiaryMsisdn;
    }

    public void setGroupSeqId(String groupSeqId) {
        this.groupSeqId = groupSeqId;
    }

    public void setOcsServiceSeqId(String ocsServiceSeqId) {
        this.ocsServiceSeqId = ocsServiceSeqId;
    }

    public String toString() {
        return "Beneficiaries(msisdn=" + this.getMsisdn() + ", quota=" + this.getQuota() + ", beneficiaryMsisdn=" + this.getBeneficiaryMsisdn() + ", groupSeqId=" + this.getGroupSeqId() + ", ocsServiceSeqId=" + this.getOcsServiceSeqId() + ")";
    }
}

