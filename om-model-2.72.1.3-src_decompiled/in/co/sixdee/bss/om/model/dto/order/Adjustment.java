/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 */
package in.co.sixdee.bss.om.model.dto.order;

import io.swagger.annotations.ApiModel;
import java.io.Serializable;

@ApiModel
public class Adjustment
implements Serializable {
    private static final long serialVersionUID = 1L;
    private String amount;
    private String negativeCredit;
    private String reason;
    private String adjustmentType;
    private String adjustAction;
    private String serviceId;
    private String adjustmentAmount;
    private String applyImmediate;
    private String category;
    private String categoryReferenceId;
    private String chargeCode;
    private String comments;
    private String requestDate;
    private String adjustmentReason;
    private String taxApplicable;

    public String getAmount() {
        return this.amount;
    }

    public String getNegativeCredit() {
        return this.negativeCredit;
    }

    public String getReason() {
        return this.reason;
    }

    public String getAdjustmentType() {
        return this.adjustmentType;
    }

    public String getAdjustAction() {
        return this.adjustAction;
    }

    public String getServiceId() {
        return this.serviceId;
    }

    public String getAdjustmentAmount() {
        return this.adjustmentAmount;
    }

    public String getApplyImmediate() {
        return this.applyImmediate;
    }

    public String getCategory() {
        return this.category;
    }

    public String getCategoryReferenceId() {
        return this.categoryReferenceId;
    }

    public String getChargeCode() {
        return this.chargeCode;
    }

    public String getComments() {
        return this.comments;
    }

    public String getRequestDate() {
        return this.requestDate;
    }

    public String getAdjustmentReason() {
        return this.adjustmentReason;
    }

    public String getTaxApplicable() {
        return this.taxApplicable;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public void setNegativeCredit(String negativeCredit) {
        this.negativeCredit = negativeCredit;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public void setAdjustmentType(String adjustmentType) {
        this.adjustmentType = adjustmentType;
    }

    public void setAdjustAction(String adjustAction) {
        this.adjustAction = adjustAction;
    }

    public void setServiceId(String serviceId) {
        this.serviceId = serviceId;
    }

    public void setAdjustmentAmount(String adjustmentAmount) {
        this.adjustmentAmount = adjustmentAmount;
    }

    public void setApplyImmediate(String applyImmediate) {
        this.applyImmediate = applyImmediate;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setCategoryReferenceId(String categoryReferenceId) {
        this.categoryReferenceId = categoryReferenceId;
    }

    public void setChargeCode(String chargeCode) {
        this.chargeCode = chargeCode;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public void setRequestDate(String requestDate) {
        this.requestDate = requestDate;
    }

    public void setAdjustmentReason(String adjustmentReason) {
        this.adjustmentReason = adjustmentReason;
    }

    public void setTaxApplicable(String taxApplicable) {
        this.taxApplicable = taxApplicable;
    }

    public String toString() {
        return "Adjustment(amount=" + this.getAmount() + ", negativeCredit=" + this.getNegativeCredit() + ", reason=" + this.getReason() + ", adjustmentType=" + this.getAdjustmentType() + ", adjustAction=" + this.getAdjustAction() + ", serviceId=" + this.getServiceId() + ", adjustmentAmount=" + this.getAdjustmentAmount() + ", applyImmediate=" + this.getApplyImmediate() + ", category=" + this.getCategory() + ", categoryReferenceId=" + this.getCategoryReferenceId() + ", chargeCode=" + this.getChargeCode() + ", comments=" + this.getComments() + ", requestDate=" + this.getRequestDate() + ", adjustmentReason=" + this.getAdjustmentReason() + ", taxApplicable=" + this.getTaxApplicable() + ")";
    }
}

