/*
 * Decompiled with CFR 0.152.
 */
package in.co.sixdee.bss.om.model.dto.enrichment;

public class InvalidPlan {
    private String planId;
    private String validationFailureReason;

    public String getPlanId() {
        return this.planId;
    }

    public String getValidationFailureReason() {
        return this.validationFailureReason;
    }

    public void setPlanId(String planId) {
        this.planId = planId;
    }

    public void setValidationFailureReason(String validationFailureReason) {
        this.validationFailureReason = validationFailureReason;
    }
}

