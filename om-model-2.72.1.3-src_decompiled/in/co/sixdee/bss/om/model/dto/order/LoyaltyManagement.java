/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 */
package in.co.sixdee.bss.om.model.dto.order;

import in.co.sixdee.bss.om.model.dto.order.Dataset;
import io.swagger.annotations.ApiModel;
import java.io.Serializable;
import java.util.List;

@ApiModel
public class LoyaltyManagement
implements Serializable {
    private static final long serialVersionUID = 2057323250765031450L;
    private String customerId;
    private String loyaltyId;
    private String earnType;
    private String quantity;
    private String description;
    private String bpartyNumber;
    private String points;
    private String transferType;
    private String burnType;
    private String loyaltyProductId;
    private List<Dataset> dataset;
    private String redemptionEnabled;
    private String transferEnabled;
    private String redemptionType;
    private String amount;
    private String unit;
    private String profileId;
    private String comment;
    private String resourceUnit;
    private String resourceName;
    private String autoEnrollment;

    public String getCustomerId() {
        return this.customerId;
    }

    public String getLoyaltyId() {
        return this.loyaltyId;
    }

    public String getEarnType() {
        return this.earnType;
    }

    public String getQuantity() {
        return this.quantity;
    }

    public String getDescription() {
        return this.description;
    }

    public String getBpartyNumber() {
        return this.bpartyNumber;
    }

    public String getPoints() {
        return this.points;
    }

    public String getTransferType() {
        return this.transferType;
    }

    public String getBurnType() {
        return this.burnType;
    }

    public String getLoyaltyProductId() {
        return this.loyaltyProductId;
    }

    public List<Dataset> getDataset() {
        return this.dataset;
    }

    public String getRedemptionEnabled() {
        return this.redemptionEnabled;
    }

    public String getTransferEnabled() {
        return this.transferEnabled;
    }

    public String getRedemptionType() {
        return this.redemptionType;
    }

    public String getAmount() {
        return this.amount;
    }

    public String getUnit() {
        return this.unit;
    }

    public String getProfileId() {
        return this.profileId;
    }

    public String getComment() {
        return this.comment;
    }

    public String getResourceUnit() {
        return this.resourceUnit;
    }

    public String getResourceName() {
        return this.resourceName;
    }

    public String getAutoEnrollment() {
        return this.autoEnrollment;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public void setLoyaltyId(String loyaltyId) {
        this.loyaltyId = loyaltyId;
    }

    public void setEarnType(String earnType) {
        this.earnType = earnType;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setBpartyNumber(String bpartyNumber) {
        this.bpartyNumber = bpartyNumber;
    }

    public void setPoints(String points) {
        this.points = points;
    }

    public void setTransferType(String transferType) {
        this.transferType = transferType;
    }

    public void setBurnType(String burnType) {
        this.burnType = burnType;
    }

    public void setLoyaltyProductId(String loyaltyProductId) {
        this.loyaltyProductId = loyaltyProductId;
    }

    public void setDataset(List<Dataset> dataset) {
        this.dataset = dataset;
    }

    public void setRedemptionEnabled(String redemptionEnabled) {
        this.redemptionEnabled = redemptionEnabled;
    }

    public void setTransferEnabled(String transferEnabled) {
        this.transferEnabled = transferEnabled;
    }

    public void setRedemptionType(String redemptionType) {
        this.redemptionType = redemptionType;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public void setProfileId(String profileId) {
        this.profileId = profileId;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public void setResourceUnit(String resourceUnit) {
        this.resourceUnit = resourceUnit;
    }

    public void setResourceName(String resourceName) {
        this.resourceName = resourceName;
    }

    public void setAutoEnrollment(String autoEnrollment) {
        this.autoEnrollment = autoEnrollment;
    }

    public String toString() {
        return "LoyaltyManagement(customerId=" + this.getCustomerId() + ", loyaltyId=" + this.getLoyaltyId() + ", earnType=" + this.getEarnType() + ", quantity=" + this.getQuantity() + ", description=" + this.getDescription() + ", bpartyNumber=" + this.getBpartyNumber() + ", points=" + this.getPoints() + ", transferType=" + this.getTransferType() + ", burnType=" + this.getBurnType() + ", loyaltyProductId=" + this.getLoyaltyProductId() + ", dataset=" + this.getDataset() + ", redemptionEnabled=" + this.getRedemptionEnabled() + ", transferEnabled=" + this.getTransferEnabled() + ", redemptionType=" + this.getRedemptionType() + ", amount=" + this.getAmount() + ", unit=" + this.getUnit() + ", profileId=" + this.getProfileId() + ", comment=" + this.getComment() + ", resourceUnit=" + this.getResourceUnit() + ", resourceName=" + this.getResourceName() + ", autoEnrollment=" + this.getAutoEnrollment() + ")";
    }
}

