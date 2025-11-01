/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  io.swagger.annotations.ApiModel
 *  io.swagger.annotations.ApiModelProperty
 *  javax.validation.constraints.NotNull
 */
package in.co.sixdee.bss.om.model.dto.order;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;
import javax.validation.constraints.NotNull;

@ApiModel(description="BillingAccount reference. A BillingAccount is a detailed description of a bill structure.")
public class BillingAccountRef
implements Serializable {
    private static final long serialVersionUID = 8713190955446103017L;
    @JsonProperty(value="id")
    private String id = null;
    @JsonProperty(value="href")
    private String href = null;
    @JsonProperty(value="name")
    private String name = null;
    @JsonProperty(value="@baseType")
    private String baseType = null;
    @JsonProperty(value="@schemaLocation")
    private String schemaLocation = null;
    @JsonProperty(value="@type")
    private String type = null;
    @JsonProperty(value="@referredType")
    private String referredType = null;
    private String billCycleId;
    private String billingOnHold;
    private String chargingPattern;
    private String dispatchMode;
    private String dunningExclusion;
    private String entityId;
    private String itemizedBillRequired;
    private String languageId;
    private String notificationAllowed;
    private String remarks;
    private String riskcategoryId;
    private String status;
    private String taxCode;
    private String taxExemptionCode;
    private String title;
    private String unicodeName;
    private String emailNotificationAllowed;

    public BillingAccountRef id(String id) {
        this.id = id;
        return this;
    }

    @ApiModelProperty(required=true, value="Unique identifier of the billing account")
    @NotNull
    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public BillingAccountRef href(String href) {
        this.href = href;
        return this;
    }

    @ApiModelProperty(value="Reference of the billing account")
    public String getHref() {
        return this.href;
    }

    public void setHref(String href) {
        this.href = href;
    }

    public BillingAccountRef name(String name) {
        this.name = name;
        return this;
    }

    @ApiModelProperty(value="Name of the billing account")
    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BillingAccountRef baseType(String baseType) {
        this.baseType = baseType;
        return this;
    }

    @ApiModelProperty(value="When sub-classing, this defines the super-class")
    public String getBaseType() {
        return this.baseType;
    }

    public void setBaseType(String baseType) {
        this.baseType = baseType;
    }

    public BillingAccountRef schemaLocation(String schemaLocation) {
        this.schemaLocation = schemaLocation;
        return this;
    }

    @ApiModelProperty(value="A URI to a JSON-Schema file that defines additional attributes and relationships")
    public String getSchemaLocation() {
        return this.schemaLocation;
    }

    public void setSchemaLocation(String schemaLocation) {
        this.schemaLocation = schemaLocation;
    }

    public BillingAccountRef type(String type) {
        this.type = type;
        return this;
    }

    @ApiModelProperty(value="When sub-classing, this defines the sub-class entity name")
    public String getType() {
        return this.type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public BillingAccountRef referredType(String referredType) {
        this.referredType = referredType;
        return this;
    }

    @ApiModelProperty(value="The actual type of the target instance when needed for disambiguation.")
    public String getReferredType() {
        return this.referredType;
    }

    public void setReferredType(String referredType) {
        this.referredType = referredType;
    }

    public BillingAccountRef billCycleId(String billCycleId) {
        this.billCycleId = billCycleId;
        return this;
    }

    @ApiModelProperty(value="bill cycle id")
    public String getBillCycleId() {
        return this.billCycleId;
    }

    public void setBillCycleId(String billCycleId) {
        this.billCycleId = billCycleId;
    }

    @ApiModelProperty(value="dunning hold")
    public String getBillingOnHold() {
        return this.billingOnHold;
    }

    public void setBillingOnHold(String billingOnHold) {
        this.billingOnHold = billingOnHold;
    }

    @ApiModelProperty(value="charging patter")
    public String getChargingPattern() {
        return this.chargingPattern;
    }

    public void setChargingPattern(String chargingPattern) {
        this.chargingPattern = chargingPattern;
    }

    @ApiModelProperty(value="invoice dispatch mode")
    public String getDispatchMode() {
        return this.dispatchMode;
    }

    public void setDispatchMode(String dispatchMode) {
        this.dispatchMode = dispatchMode;
    }

    @ApiModelProperty(value="dunning exclusion")
    public String getDunningExclusion() {
        return this.dunningExclusion;
    }

    public void setDunningExclusion(String dunningExclusion) {
        this.dunningExclusion = dunningExclusion;
    }

    @ApiModelProperty(value="entity id")
    public String getEntityId() {
        return this.entityId;
    }

    public void setEntityId(String entityId) {
        this.entityId = entityId;
    }

    @ApiModelProperty(value="itemized bill")
    public String getitemizedBillRequired() {
        return this.itemizedBillRequired;
    }

    public void setItemizedbillRequired(String itemizedBillRequired) {
        this.itemizedBillRequired = itemizedBillRequired;
    }

    @ApiModelProperty(value="language id")
    public String getLanguageId() {
        return this.languageId;
    }

    public void setLanguageId(String languageId) {
        this.languageId = languageId;
    }

    @ApiModelProperty(value="notification preference")
    public String getNotificationAllowed() {
        return this.notificationAllowed;
    }

    public void setNotificationAllowed(String notificationAllowed) {
        this.notificationAllowed = notificationAllowed;
    }

    @ApiModelProperty(value="remarks")
    public String getRemarks() {
        return this.remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    @ApiModelProperty(value="risk category id")
    public String getRiskcategoryId() {
        return this.riskcategoryId;
    }

    public void setRiskcategoryId(String riskcategoryId) {
        this.riskcategoryId = riskcategoryId;
    }

    @ApiModelProperty(value="status")
    public String getStatus() {
        return this.status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @ApiModelProperty(value="tax code")
    public String getTaxCode() {
        return this.taxCode;
    }

    public void setTaxCode(String taxCode) {
        this.taxCode = taxCode;
    }

    @ApiModelProperty(value="tax exemption code")
    public String getTaxExemptionCode() {
        return this.taxExemptionCode;
    }

    public void setTaxExemptionCode(String taxExemptionCode) {
        this.taxExemptionCode = taxExemptionCode;
    }

    @ApiModelProperty(value="title")
    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @ApiModelProperty(value="unicode")
    public String getUnicodeName() {
        return this.unicodeName;
    }

    public void setUnicodeName(String unicodeName) {
        this.unicodeName = unicodeName;
    }

    private String toIndentedString(Object o) {
        if (o == null) {
            return "null";
        }
        return o.toString().replace("\n", "\n    ");
    }

    public String toString() {
        return "BillingAccountRef(id=" + this.getId() + ", href=" + this.getHref() + ", name=" + this.getName() + ", baseType=" + this.getBaseType() + ", schemaLocation=" + this.getSchemaLocation() + ", type=" + this.getType() + ", referredType=" + this.getReferredType() + ", billCycleId=" + this.getBillCycleId() + ", billingOnHold=" + this.getBillingOnHold() + ", chargingPattern=" + this.getChargingPattern() + ", dispatchMode=" + this.getDispatchMode() + ", dunningExclusion=" + this.getDunningExclusion() + ", entityId=" + this.getEntityId() + ", itemizedBillRequired=" + this.getitemizedBillRequired() + ", languageId=" + this.getLanguageId() + ", notificationAllowed=" + this.getNotificationAllowed() + ", remarks=" + this.getRemarks() + ", riskcategoryId=" + this.getRiskcategoryId() + ", status=" + this.getStatus() + ", taxCode=" + this.getTaxCode() + ", taxExemptionCode=" + this.getTaxExemptionCode() + ", title=" + this.getTitle() + ", unicodeName=" + this.getUnicodeName() + ", emailNotificationAllowed=" + this.emailNotificationAllowed + ")";
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof BillingAccountRef)) {
            return false;
        }
        BillingAccountRef other = (BillingAccountRef)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$id = this.getId();
        String other$id = other.getId();
        if (this$id == null ? other$id != null : !this$id.equals(other$id)) {
            return false;
        }
        String this$href = this.getHref();
        String other$href = other.getHref();
        if (this$href == null ? other$href != null : !this$href.equals(other$href)) {
            return false;
        }
        String this$name = this.getName();
        String other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) {
            return false;
        }
        String this$baseType = this.getBaseType();
        String other$baseType = other.getBaseType();
        if (this$baseType == null ? other$baseType != null : !this$baseType.equals(other$baseType)) {
            return false;
        }
        String this$schemaLocation = this.getSchemaLocation();
        String other$schemaLocation = other.getSchemaLocation();
        if (this$schemaLocation == null ? other$schemaLocation != null : !this$schemaLocation.equals(other$schemaLocation)) {
            return false;
        }
        String this$type = this.getType();
        String other$type = other.getType();
        if (this$type == null ? other$type != null : !this$type.equals(other$type)) {
            return false;
        }
        String this$referredType = this.getReferredType();
        String other$referredType = other.getReferredType();
        if (this$referredType == null ? other$referredType != null : !this$referredType.equals(other$referredType)) {
            return false;
        }
        String this$billCycleId = this.getBillCycleId();
        String other$billCycleId = other.getBillCycleId();
        if (this$billCycleId == null ? other$billCycleId != null : !this$billCycleId.equals(other$billCycleId)) {
            return false;
        }
        String this$billingOnHold = this.getBillingOnHold();
        String other$billingOnHold = other.getBillingOnHold();
        if (this$billingOnHold == null ? other$billingOnHold != null : !this$billingOnHold.equals(other$billingOnHold)) {
            return false;
        }
        String this$chargingPattern = this.getChargingPattern();
        String other$chargingPattern = other.getChargingPattern();
        if (this$chargingPattern == null ? other$chargingPattern != null : !this$chargingPattern.equals(other$chargingPattern)) {
            return false;
        }
        String this$dispatchMode = this.getDispatchMode();
        String other$dispatchMode = other.getDispatchMode();
        if (this$dispatchMode == null ? other$dispatchMode != null : !this$dispatchMode.equals(other$dispatchMode)) {
            return false;
        }
        String this$dunningExclusion = this.getDunningExclusion();
        String other$dunningExclusion = other.getDunningExclusion();
        if (this$dunningExclusion == null ? other$dunningExclusion != null : !this$dunningExclusion.equals(other$dunningExclusion)) {
            return false;
        }
        String this$entityId = this.getEntityId();
        String other$entityId = other.getEntityId();
        if (this$entityId == null ? other$entityId != null : !this$entityId.equals(other$entityId)) {
            return false;
        }
        String this$itemizedBillRequired = this.getitemizedBillRequired();
        String other$itemizedBillRequired = other.getitemizedBillRequired();
        if (this$itemizedBillRequired == null ? other$itemizedBillRequired != null : !this$itemizedBillRequired.equals(other$itemizedBillRequired)) {
            return false;
        }
        String this$languageId = this.getLanguageId();
        String other$languageId = other.getLanguageId();
        if (this$languageId == null ? other$languageId != null : !this$languageId.equals(other$languageId)) {
            return false;
        }
        String this$notificationAllowed = this.getNotificationAllowed();
        String other$notificationAllowed = other.getNotificationAllowed();
        if (this$notificationAllowed == null ? other$notificationAllowed != null : !this$notificationAllowed.equals(other$notificationAllowed)) {
            return false;
        }
        String this$remarks = this.getRemarks();
        String other$remarks = other.getRemarks();
        if (this$remarks == null ? other$remarks != null : !this$remarks.equals(other$remarks)) {
            return false;
        }
        String this$riskcategoryId = this.getRiskcategoryId();
        String other$riskcategoryId = other.getRiskcategoryId();
        if (this$riskcategoryId == null ? other$riskcategoryId != null : !this$riskcategoryId.equals(other$riskcategoryId)) {
            return false;
        }
        String this$status = this.getStatus();
        String other$status = other.getStatus();
        if (this$status == null ? other$status != null : !this$status.equals(other$status)) {
            return false;
        }
        String this$taxCode = this.getTaxCode();
        String other$taxCode = other.getTaxCode();
        if (this$taxCode == null ? other$taxCode != null : !this$taxCode.equals(other$taxCode)) {
            return false;
        }
        String this$taxExemptionCode = this.getTaxExemptionCode();
        String other$taxExemptionCode = other.getTaxExemptionCode();
        if (this$taxExemptionCode == null ? other$taxExemptionCode != null : !this$taxExemptionCode.equals(other$taxExemptionCode)) {
            return false;
        }
        String this$title = this.getTitle();
        String other$title = other.getTitle();
        if (this$title == null ? other$title != null : !this$title.equals(other$title)) {
            return false;
        }
        String this$unicodeName = this.getUnicodeName();
        String other$unicodeName = other.getUnicodeName();
        if (this$unicodeName == null ? other$unicodeName != null : !this$unicodeName.equals(other$unicodeName)) {
            return false;
        }
        String this$emailNotificationAllowed = this.emailNotificationAllowed;
        String other$emailNotificationAllowed = other.emailNotificationAllowed;
        return !(this$emailNotificationAllowed == null ? other$emailNotificationAllowed != null : !this$emailNotificationAllowed.equals(other$emailNotificationAllowed));
    }

    protected boolean canEqual(Object other) {
        return other instanceof BillingAccountRef;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $id = this.getId();
        result = result * 59 + ($id == null ? 43 : $id.hashCode());
        String $href = this.getHref();
        result = result * 59 + ($href == null ? 43 : $href.hashCode());
        String $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        String $baseType = this.getBaseType();
        result = result * 59 + ($baseType == null ? 43 : $baseType.hashCode());
        String $schemaLocation = this.getSchemaLocation();
        result = result * 59 + ($schemaLocation == null ? 43 : $schemaLocation.hashCode());
        String $type = this.getType();
        result = result * 59 + ($type == null ? 43 : $type.hashCode());
        String $referredType = this.getReferredType();
        result = result * 59 + ($referredType == null ? 43 : $referredType.hashCode());
        String $billCycleId = this.getBillCycleId();
        result = result * 59 + ($billCycleId == null ? 43 : $billCycleId.hashCode());
        String $billingOnHold = this.getBillingOnHold();
        result = result * 59 + ($billingOnHold == null ? 43 : $billingOnHold.hashCode());
        String $chargingPattern = this.getChargingPattern();
        result = result * 59 + ($chargingPattern == null ? 43 : $chargingPattern.hashCode());
        String $dispatchMode = this.getDispatchMode();
        result = result * 59 + ($dispatchMode == null ? 43 : $dispatchMode.hashCode());
        String $dunningExclusion = this.getDunningExclusion();
        result = result * 59 + ($dunningExclusion == null ? 43 : $dunningExclusion.hashCode());
        String $entityId = this.getEntityId();
        result = result * 59 + ($entityId == null ? 43 : $entityId.hashCode());
        String $itemizedBillRequired = this.getitemizedBillRequired();
        result = result * 59 + ($itemizedBillRequired == null ? 43 : $itemizedBillRequired.hashCode());
        String $languageId = this.getLanguageId();
        result = result * 59 + ($languageId == null ? 43 : $languageId.hashCode());
        String $notificationAllowed = this.getNotificationAllowed();
        result = result * 59 + ($notificationAllowed == null ? 43 : $notificationAllowed.hashCode());
        String $remarks = this.getRemarks();
        result = result * 59 + ($remarks == null ? 43 : $remarks.hashCode());
        String $riskcategoryId = this.getRiskcategoryId();
        result = result * 59 + ($riskcategoryId == null ? 43 : $riskcategoryId.hashCode());
        String $status = this.getStatus();
        result = result * 59 + ($status == null ? 43 : $status.hashCode());
        String $taxCode = this.getTaxCode();
        result = result * 59 + ($taxCode == null ? 43 : $taxCode.hashCode());
        String $taxExemptionCode = this.getTaxExemptionCode();
        result = result * 59 + ($taxExemptionCode == null ? 43 : $taxExemptionCode.hashCode());
        String $title = this.getTitle();
        result = result * 59 + ($title == null ? 43 : $title.hashCode());
        String $unicodeName = this.getUnicodeName();
        result = result * 59 + ($unicodeName == null ? 43 : $unicodeName.hashCode());
        String $emailNotificationAllowed = this.emailNotificationAllowed;
        result = result * 59 + ($emailNotificationAllowed == null ? 43 : $emailNotificationAllowed.hashCode());
        return result;
    }
}

