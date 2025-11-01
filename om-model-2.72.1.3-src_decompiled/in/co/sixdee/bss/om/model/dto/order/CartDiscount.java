/*
 * Decompiled with CFR 0.152.
 */
package in.co.sixdee.bss.om.model.dto.order;

import java.io.Serializable;

public class CartDiscount
implements Serializable {
    private static final long serialVersionUID = 1L;
    private String attachmentLevel;
    private String chargeCategory;
    private String chargeCode;
    private String chargeId;
    private String chargeType;
    private String discountDescription;
    private String discountLevel;
    private String discountName;
    private String discountType;
    private String discountValue;
    private String endDate;
    private String nextChargeDate;
    private String startDate;
    private String status;
    private String subscriptionId;

    public String getAttachmentLevel() {
        return this.attachmentLevel;
    }

    public String getChargeCategory() {
        return this.chargeCategory;
    }

    public String getChargeCode() {
        return this.chargeCode;
    }

    public String getChargeId() {
        return this.chargeId;
    }

    public String getChargeType() {
        return this.chargeType;
    }

    public String getDiscountDescription() {
        return this.discountDescription;
    }

    public String getDiscountLevel() {
        return this.discountLevel;
    }

    public String getDiscountName() {
        return this.discountName;
    }

    public String getDiscountType() {
        return this.discountType;
    }

    public String getDiscountValue() {
        return this.discountValue;
    }

    public String getEndDate() {
        return this.endDate;
    }

    public String getNextChargeDate() {
        return this.nextChargeDate;
    }

    public String getStartDate() {
        return this.startDate;
    }

    public String getStatus() {
        return this.status;
    }

    public String getSubscriptionId() {
        return this.subscriptionId;
    }

    public void setAttachmentLevel(String attachmentLevel) {
        this.attachmentLevel = attachmentLevel;
    }

    public void setChargeCategory(String chargeCategory) {
        this.chargeCategory = chargeCategory;
    }

    public void setChargeCode(String chargeCode) {
        this.chargeCode = chargeCode;
    }

    public void setChargeId(String chargeId) {
        this.chargeId = chargeId;
    }

    public void setChargeType(String chargeType) {
        this.chargeType = chargeType;
    }

    public void setDiscountDescription(String discountDescription) {
        this.discountDescription = discountDescription;
    }

    public void setDiscountLevel(String discountLevel) {
        this.discountLevel = discountLevel;
    }

    public void setDiscountName(String discountName) {
        this.discountName = discountName;
    }

    public void setDiscountType(String discountType) {
        this.discountType = discountType;
    }

    public void setDiscountValue(String discountValue) {
        this.discountValue = discountValue;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public void setNextChargeDate(String nextChargeDate) {
        this.nextChargeDate = nextChargeDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setSubscriptionId(String subscriptionId) {
        this.subscriptionId = subscriptionId;
    }

    public String toString() {
        return "CartDiscount(attachmentLevel=" + this.getAttachmentLevel() + ", chargeCategory=" + this.getChargeCategory() + ", chargeCode=" + this.getChargeCode() + ", chargeId=" + this.getChargeId() + ", chargeType=" + this.getChargeType() + ", discountDescription=" + this.getDiscountDescription() + ", discountLevel=" + this.getDiscountLevel() + ", discountName=" + this.getDiscountName() + ", discountType=" + this.getDiscountType() + ", discountValue=" + this.getDiscountValue() + ", endDate=" + this.getEndDate() + ", nextChargeDate=" + this.getNextChargeDate() + ", startDate=" + this.getStartDate() + ", status=" + this.getStatus() + ", subscriptionId=" + this.getSubscriptionId() + ")";
    }
}

