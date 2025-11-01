/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 */
package in.co.sixdee.bss.om.model.dto.order;

import io.swagger.annotations.ApiModel;
import java.io.Serializable;

@ApiModel(description="ProductPriceOffering reference. An amount, usually of money, that is asked for or allowed when a ProductOffering is bought, rented, or leased")
public class ProductOfferingPriceRef
implements Serializable {
    private static final long serialVersionUID = 5498537323870152641L;
    private String id;
    private String href;
    private String name;
    private String baseType;
    private String schemaLocation;
    private String type;
    private String referredType;
    private String chargeCategory;
    private String chargeRecurranceType;
    private String proRationFlag;
    private String chargeVersion;
    private String chargeFrequency;
    private String chargeFactor;
    private String chargeType;
    private String chargeCode;
    private String billingChargeType;
    private String upcPriceCategory;

    public String getId() {
        return this.id;
    }

    public String getHref() {
        return this.href;
    }

    public String getName() {
        return this.name;
    }

    public String getBaseType() {
        return this.baseType;
    }

    public String getSchemaLocation() {
        return this.schemaLocation;
    }

    public String getType() {
        return this.type;
    }

    public String getReferredType() {
        return this.referredType;
    }

    public String getChargeCategory() {
        return this.chargeCategory;
    }

    public String getChargeRecurranceType() {
        return this.chargeRecurranceType;
    }

    public String getProRationFlag() {
        return this.proRationFlag;
    }

    public String getChargeVersion() {
        return this.chargeVersion;
    }

    public String getChargeFrequency() {
        return this.chargeFrequency;
    }

    public String getChargeFactor() {
        return this.chargeFactor;
    }

    public String getChargeType() {
        return this.chargeType;
    }

    public String getChargeCode() {
        return this.chargeCode;
    }

    public String getBillingChargeType() {
        return this.billingChargeType;
    }

    public String getUpcPriceCategory() {
        return this.upcPriceCategory;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setHref(String href) {
        this.href = href;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBaseType(String baseType) {
        this.baseType = baseType;
    }

    public void setSchemaLocation(String schemaLocation) {
        this.schemaLocation = schemaLocation;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setReferredType(String referredType) {
        this.referredType = referredType;
    }

    public void setChargeCategory(String chargeCategory) {
        this.chargeCategory = chargeCategory;
    }

    public void setChargeRecurranceType(String chargeRecurranceType) {
        this.chargeRecurranceType = chargeRecurranceType;
    }

    public void setProRationFlag(String proRationFlag) {
        this.proRationFlag = proRationFlag;
    }

    public void setChargeVersion(String chargeVersion) {
        this.chargeVersion = chargeVersion;
    }

    public void setChargeFrequency(String chargeFrequency) {
        this.chargeFrequency = chargeFrequency;
    }

    public void setChargeFactor(String chargeFactor) {
        this.chargeFactor = chargeFactor;
    }

    public void setChargeType(String chargeType) {
        this.chargeType = chargeType;
    }

    public void setChargeCode(String chargeCode) {
        this.chargeCode = chargeCode;
    }

    public void setBillingChargeType(String billingChargeType) {
        this.billingChargeType = billingChargeType;
    }

    public void setUpcPriceCategory(String upcPriceCategory) {
        this.upcPriceCategory = upcPriceCategory;
    }
}

