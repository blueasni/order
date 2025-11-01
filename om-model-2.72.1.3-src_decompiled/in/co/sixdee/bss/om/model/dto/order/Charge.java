/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonFormat
 *  io.swagger.annotations.ApiModel
 *  org.springframework.format.annotation.DateTimeFormat
 *  org.springframework.format.annotation.DateTimeFormat$ISO
 */
package in.co.sixdee.bss.om.model.dto.order;

import com.fasterxml.jackson.annotation.JsonFormat;
import in.co.sixdee.bss.om.model.dto.order.BSTiers;
import io.swagger.annotations.ApiModel;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import org.springframework.format.annotation.DateTimeFormat;

@ApiModel
public class Charge
implements Serializable {
    private static final long serialVersionUID = 154831867946168769L;
    private String upcChargeName;
    private String upcChargeId;
    private String description;
    private String chargeRecurranceType;
    private String chargeCategory;
    private String chargeFrequency;
    private String quantity;
    private String rate;
    private String amount;
    private String chargeVersion;
    @DateTimeFormat(iso=DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern="yyyy-MM-dd'T'HH:mm:ss.SSS'Z'")
    private Date chargeStartDate;
    @DateTimeFormat(iso=DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern="yyyy-MM-dd'T'HH:mm:ss.SSS'Z'")
    private Date chargeEndDate;
    private String prorationFlag;
    private boolean prorataEnabled;
    private String chargeDesc;
    private String chargeName;
    private String chargeCode;
    private String chargeType;
    private String chargeValue;
    private String chargeRemaining;
    private String chargeApplied;
    private String chargeTotal;
    private String chargeFactor;
    private String startDate;
    private String endDate;
    private String termTotal;
    private String termInterest;
    private String termInterestMode;
    private String chargeMode;
    private String planChargeId;
    private String appliedChargeId;
    private String chargeId;
    private String overridden;
    private String overriddenCharge;
    private String overriddenCycle;
    private String overriddenKey;
    private String overriddenType;
    private String noOfCycles;
    private String billingChargeType;
    private boolean proRationFlag;
    private String upcPriceCategory;
    private String tierbased;
    private List<BSTiers> tiers;
    private boolean chargeOverridden;
    private String priceCode;
    private String overriddenFlag;
    private String discountType;
    private String chargeGlCode;
    private String discountDescription;
    private String discountLevel;
    private String discountName;
    private String discountValue;
    private String status;
    private String tenure;

    public String getUpcChargeName() {
        return this.upcChargeName;
    }

    public String getUpcChargeId() {
        return this.upcChargeId;
    }

    public String getDescription() {
        return this.description;
    }

    public String getChargeRecurranceType() {
        return this.chargeRecurranceType;
    }

    public String getChargeCategory() {
        return this.chargeCategory;
    }

    public String getChargeFrequency() {
        return this.chargeFrequency;
    }

    public String getQuantity() {
        return this.quantity;
    }

    public String getRate() {
        return this.rate;
    }

    public String getAmount() {
        return this.amount;
    }

    public String getChargeVersion() {
        return this.chargeVersion;
    }

    public Date getChargeStartDate() {
        return this.chargeStartDate;
    }

    public Date getChargeEndDate() {
        return this.chargeEndDate;
    }

    public String getProrationFlag() {
        return this.prorationFlag;
    }

    public boolean isProrataEnabled() {
        return this.prorataEnabled;
    }

    public String getChargeDesc() {
        return this.chargeDesc;
    }

    public String getChargeName() {
        return this.chargeName;
    }

    public String getChargeCode() {
        return this.chargeCode;
    }

    public String getChargeType() {
        return this.chargeType;
    }

    public String getChargeValue() {
        return this.chargeValue;
    }

    public String getChargeRemaining() {
        return this.chargeRemaining;
    }

    public String getChargeApplied() {
        return this.chargeApplied;
    }

    public String getChargeTotal() {
        return this.chargeTotal;
    }

    public String getChargeFactor() {
        return this.chargeFactor;
    }

    public String getStartDate() {
        return this.startDate;
    }

    public String getEndDate() {
        return this.endDate;
    }

    public String getTermTotal() {
        return this.termTotal;
    }

    public String getTermInterest() {
        return this.termInterest;
    }

    public String getTermInterestMode() {
        return this.termInterestMode;
    }

    public String getChargeMode() {
        return this.chargeMode;
    }

    public String getPlanChargeId() {
        return this.planChargeId;
    }

    public String getAppliedChargeId() {
        return this.appliedChargeId;
    }

    public String getChargeId() {
        return this.chargeId;
    }

    public String getOverridden() {
        return this.overridden;
    }

    public String getOverriddenCharge() {
        return this.overriddenCharge;
    }

    public String getOverriddenCycle() {
        return this.overriddenCycle;
    }

    public String getOverriddenKey() {
        return this.overriddenKey;
    }

    public String getOverriddenType() {
        return this.overriddenType;
    }

    public String getNoOfCycles() {
        return this.noOfCycles;
    }

    public String getBillingChargeType() {
        return this.billingChargeType;
    }

    public String getUpcPriceCategory() {
        return this.upcPriceCategory;
    }

    public String getTierbased() {
        return this.tierbased;
    }

    public List<BSTiers> getTiers() {
        return this.tiers;
    }

    public boolean isChargeOverridden() {
        return this.chargeOverridden;
    }

    public String getPriceCode() {
        return this.priceCode;
    }

    public String getOverriddenFlag() {
        return this.overriddenFlag;
    }

    public String getDiscountType() {
        return this.discountType;
    }

    public String getChargeGlCode() {
        return this.chargeGlCode;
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

    public String getDiscountValue() {
        return this.discountValue;
    }

    public String getStatus() {
        return this.status;
    }

    public String getTenure() {
        return this.tenure;
    }

    public void setUpcChargeName(String upcChargeName) {
        this.upcChargeName = upcChargeName;
    }

    public void setUpcChargeId(String upcChargeId) {
        this.upcChargeId = upcChargeId;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setChargeRecurranceType(String chargeRecurranceType) {
        this.chargeRecurranceType = chargeRecurranceType;
    }

    public void setChargeCategory(String chargeCategory) {
        this.chargeCategory = chargeCategory;
    }

    public void setChargeFrequency(String chargeFrequency) {
        this.chargeFrequency = chargeFrequency;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }

    public void setRate(String rate) {
        this.rate = rate;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public void setChargeVersion(String chargeVersion) {
        this.chargeVersion = chargeVersion;
    }

    @JsonFormat(pattern="yyyy-MM-dd'T'HH:mm:ss.SSS'Z'")
    public void setChargeStartDate(Date chargeStartDate) {
        this.chargeStartDate = chargeStartDate;
    }

    @JsonFormat(pattern="yyyy-MM-dd'T'HH:mm:ss.SSS'Z'")
    public void setChargeEndDate(Date chargeEndDate) {
        this.chargeEndDate = chargeEndDate;
    }

    public void setProrationFlag(String prorationFlag) {
        this.prorationFlag = prorationFlag;
    }

    public void setProrataEnabled(boolean prorataEnabled) {
        this.prorataEnabled = prorataEnabled;
    }

    public void setChargeDesc(String chargeDesc) {
        this.chargeDesc = chargeDesc;
    }

    public void setChargeName(String chargeName) {
        this.chargeName = chargeName;
    }

    public void setChargeCode(String chargeCode) {
        this.chargeCode = chargeCode;
    }

    public void setChargeType(String chargeType) {
        this.chargeType = chargeType;
    }

    public void setChargeValue(String chargeValue) {
        this.chargeValue = chargeValue;
    }

    public void setChargeRemaining(String chargeRemaining) {
        this.chargeRemaining = chargeRemaining;
    }

    public void setChargeApplied(String chargeApplied) {
        this.chargeApplied = chargeApplied;
    }

    public void setChargeTotal(String chargeTotal) {
        this.chargeTotal = chargeTotal;
    }

    public void setChargeFactor(String chargeFactor) {
        this.chargeFactor = chargeFactor;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public void setTermTotal(String termTotal) {
        this.termTotal = termTotal;
    }

    public void setTermInterest(String termInterest) {
        this.termInterest = termInterest;
    }

    public void setTermInterestMode(String termInterestMode) {
        this.termInterestMode = termInterestMode;
    }

    public void setChargeMode(String chargeMode) {
        this.chargeMode = chargeMode;
    }

    public void setPlanChargeId(String planChargeId) {
        this.planChargeId = planChargeId;
    }

    public void setAppliedChargeId(String appliedChargeId) {
        this.appliedChargeId = appliedChargeId;
    }

    public void setChargeId(String chargeId) {
        this.chargeId = chargeId;
    }

    public void setOverridden(String overridden) {
        this.overridden = overridden;
    }

    public void setOverriddenCharge(String overriddenCharge) {
        this.overriddenCharge = overriddenCharge;
    }

    public void setOverriddenCycle(String overriddenCycle) {
        this.overriddenCycle = overriddenCycle;
    }

    public void setOverriddenKey(String overriddenKey) {
        this.overriddenKey = overriddenKey;
    }

    public void setOverriddenType(String overriddenType) {
        this.overriddenType = overriddenType;
    }

    public void setNoOfCycles(String noOfCycles) {
        this.noOfCycles = noOfCycles;
    }

    public void setBillingChargeType(String billingChargeType) {
        this.billingChargeType = billingChargeType;
    }

    public void setUpcPriceCategory(String upcPriceCategory) {
        this.upcPriceCategory = upcPriceCategory;
    }

    public void setTierbased(String tierbased) {
        this.tierbased = tierbased;
    }

    public void setTiers(List<BSTiers> tiers) {
        this.tiers = tiers;
    }

    public void setChargeOverridden(boolean chargeOverridden) {
        this.chargeOverridden = chargeOverridden;
    }

    public void setPriceCode(String priceCode) {
        this.priceCode = priceCode;
    }

    public void setOverriddenFlag(String overriddenFlag) {
        this.overriddenFlag = overriddenFlag;
    }

    public void setDiscountType(String discountType) {
        this.discountType = discountType;
    }

    public void setChargeGlCode(String chargeGlCode) {
        this.chargeGlCode = chargeGlCode;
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

    public void setDiscountValue(String discountValue) {
        this.discountValue = discountValue;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setTenure(String tenure) {
        this.tenure = tenure;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Charge)) {
            return false;
        }
        Charge other = (Charge)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.isProrataEnabled() != other.isProrataEnabled()) {
            return false;
        }
        String this$proRationFlag = this.getProrationFlag();
        String other$proRationFlag = other.getProrationFlag();
        if (this$proRationFlag == null ? other$proRationFlag != null : !this$proRationFlag.equals(other$proRationFlag)) {
            return false;
        }
        if (this.isChargeOverridden() != other.isChargeOverridden()) {
            return false;
        }
        String this$upcChargeName = this.getUpcChargeName();
        String other$upcChargeName = other.getUpcChargeName();
        if (this$upcChargeName == null ? other$upcChargeName != null : !this$upcChargeName.equals(other$upcChargeName)) {
            return false;
        }
        String this$upcChargeId = this.getUpcChargeId();
        String other$upcChargeId = other.getUpcChargeId();
        if (this$upcChargeId == null ? other$upcChargeId != null : !this$upcChargeId.equals(other$upcChargeId)) {
            return false;
        }
        String this$description = this.getDescription();
        String other$description = other.getDescription();
        if (this$description == null ? other$description != null : !this$description.equals(other$description)) {
            return false;
        }
        String this$chargeRecurranceType = this.getChargeRecurranceType();
        String other$chargeRecurranceType = other.getChargeRecurranceType();
        if (this$chargeRecurranceType == null ? other$chargeRecurranceType != null : !this$chargeRecurranceType.equals(other$chargeRecurranceType)) {
            return false;
        }
        String this$chargeCategory = this.getChargeCategory();
        String other$chargeCategory = other.getChargeCategory();
        if (this$chargeCategory == null ? other$chargeCategory != null : !this$chargeCategory.equals(other$chargeCategory)) {
            return false;
        }
        String this$chargeFrequency = this.getChargeFrequency();
        String other$chargeFrequency = other.getChargeFrequency();
        if (this$chargeFrequency == null ? other$chargeFrequency != null : !this$chargeFrequency.equals(other$chargeFrequency)) {
            return false;
        }
        String this$quantity = this.getQuantity();
        String other$quantity = other.getQuantity();
        if (this$quantity == null ? other$quantity != null : !this$quantity.equals(other$quantity)) {
            return false;
        }
        String this$rate = this.getRate();
        String other$rate = other.getRate();
        if (this$rate == null ? other$rate != null : !this$rate.equals(other$rate)) {
            return false;
        }
        String this$amount = this.getAmount();
        String other$amount = other.getAmount();
        if (this$amount == null ? other$amount != null : !this$amount.equals(other$amount)) {
            return false;
        }
        String this$chargeVersion = this.getChargeVersion();
        String other$chargeVersion = other.getChargeVersion();
        if (this$chargeVersion == null ? other$chargeVersion != null : !this$chargeVersion.equals(other$chargeVersion)) {
            return false;
        }
        Date this$chargeStartDate = this.getChargeStartDate();
        Date other$chargeStartDate = other.getChargeStartDate();
        if (this$chargeStartDate == null ? other$chargeStartDate != null : !((Object)this$chargeStartDate).equals(other$chargeStartDate)) {
            return false;
        }
        Date this$chargeEndDate = this.getChargeEndDate();
        Date other$chargeEndDate = other.getChargeEndDate();
        if (this$chargeEndDate == null ? other$chargeEndDate != null : !((Object)this$chargeEndDate).equals(other$chargeEndDate)) {
            return false;
        }
        String this$prorationFlag = this.getProrationFlag();
        String other$prorationFlag = other.getProrationFlag();
        if (this$prorationFlag == null ? other$prorationFlag != null : !this$prorationFlag.equals(other$prorationFlag)) {
            return false;
        }
        String this$chargeDesc = this.getChargeDesc();
        String other$chargeDesc = other.getChargeDesc();
        if (this$chargeDesc == null ? other$chargeDesc != null : !this$chargeDesc.equals(other$chargeDesc)) {
            return false;
        }
        String this$chargeName = this.getChargeName();
        String other$chargeName = other.getChargeName();
        if (this$chargeName == null ? other$chargeName != null : !this$chargeName.equals(other$chargeName)) {
            return false;
        }
        String this$chargeCode = this.getChargeCode();
        String other$chargeCode = other.getChargeCode();
        if (this$chargeCode == null ? other$chargeCode != null : !this$chargeCode.equals(other$chargeCode)) {
            return false;
        }
        String this$chargeType = this.getChargeType();
        String other$chargeType = other.getChargeType();
        if (this$chargeType == null ? other$chargeType != null : !this$chargeType.equals(other$chargeType)) {
            return false;
        }
        String this$chargeValue = this.getChargeValue();
        String other$chargeValue = other.getChargeValue();
        if (this$chargeValue == null ? other$chargeValue != null : !this$chargeValue.equals(other$chargeValue)) {
            return false;
        }
        String this$chargeRemaining = this.getChargeRemaining();
        String other$chargeRemaining = other.getChargeRemaining();
        if (this$chargeRemaining == null ? other$chargeRemaining != null : !this$chargeRemaining.equals(other$chargeRemaining)) {
            return false;
        }
        String this$chargeApplied = this.getChargeApplied();
        String other$chargeApplied = other.getChargeApplied();
        if (this$chargeApplied == null ? other$chargeApplied != null : !this$chargeApplied.equals(other$chargeApplied)) {
            return false;
        }
        String this$chargeTotal = this.getChargeTotal();
        String other$chargeTotal = other.getChargeTotal();
        if (this$chargeTotal == null ? other$chargeTotal != null : !this$chargeTotal.equals(other$chargeTotal)) {
            return false;
        }
        String this$chargeFactor = this.getChargeFactor();
        String other$chargeFactor = other.getChargeFactor();
        if (this$chargeFactor == null ? other$chargeFactor != null : !this$chargeFactor.equals(other$chargeFactor)) {
            return false;
        }
        String this$startDate = this.getStartDate();
        String other$startDate = other.getStartDate();
        if (this$startDate == null ? other$startDate != null : !this$startDate.equals(other$startDate)) {
            return false;
        }
        String this$endDate = this.getEndDate();
        String other$endDate = other.getEndDate();
        if (this$endDate == null ? other$endDate != null : !this$endDate.equals(other$endDate)) {
            return false;
        }
        String this$termTotal = this.getTermTotal();
        String other$termTotal = other.getTermTotal();
        if (this$termTotal == null ? other$termTotal != null : !this$termTotal.equals(other$termTotal)) {
            return false;
        }
        String this$termInterest = this.getTermInterest();
        String other$termInterest = other.getTermInterest();
        if (this$termInterest == null ? other$termInterest != null : !this$termInterest.equals(other$termInterest)) {
            return false;
        }
        String this$termInterestMode = this.getTermInterestMode();
        String other$termInterestMode = other.getTermInterestMode();
        if (this$termInterestMode == null ? other$termInterestMode != null : !this$termInterestMode.equals(other$termInterestMode)) {
            return false;
        }
        String this$chargeMode = this.getChargeMode();
        String other$chargeMode = other.getChargeMode();
        if (this$chargeMode == null ? other$chargeMode != null : !this$chargeMode.equals(other$chargeMode)) {
            return false;
        }
        String this$planChargeId = this.getPlanChargeId();
        String other$planChargeId = other.getPlanChargeId();
        if (this$planChargeId == null ? other$planChargeId != null : !this$planChargeId.equals(other$planChargeId)) {
            return false;
        }
        String this$appliedChargeId = this.getAppliedChargeId();
        String other$appliedChargeId = other.getAppliedChargeId();
        if (this$appliedChargeId == null ? other$appliedChargeId != null : !this$appliedChargeId.equals(other$appliedChargeId)) {
            return false;
        }
        String this$chargeId = this.getChargeId();
        String other$chargeId = other.getChargeId();
        if (this$chargeId == null ? other$chargeId != null : !this$chargeId.equals(other$chargeId)) {
            return false;
        }
        String this$overridden = this.getOverridden();
        String other$overridden = other.getOverridden();
        if (this$overridden == null ? other$overridden != null : !this$overridden.equals(other$overridden)) {
            return false;
        }
        String this$overriddenCharge = this.getOverriddenCharge();
        String other$overriddenCharge = other.getOverriddenCharge();
        if (this$overriddenCharge == null ? other$overriddenCharge != null : !this$overriddenCharge.equals(other$overriddenCharge)) {
            return false;
        }
        String this$overriddenCycle = this.getOverriddenCycle();
        String other$overriddenCycle = other.getOverriddenCycle();
        if (this$overriddenCycle == null ? other$overriddenCycle != null : !this$overriddenCycle.equals(other$overriddenCycle)) {
            return false;
        }
        String this$overriddenKey = this.getOverriddenKey();
        String other$overriddenKey = other.getOverriddenKey();
        if (this$overriddenKey == null ? other$overriddenKey != null : !this$overriddenKey.equals(other$overriddenKey)) {
            return false;
        }
        String this$overriddenType = this.getOverriddenType();
        String other$overriddenType = other.getOverriddenType();
        if (this$overriddenType == null ? other$overriddenType != null : !this$overriddenType.equals(other$overriddenType)) {
            return false;
        }
        String this$noOfCycles = this.getNoOfCycles();
        String other$noOfCycles = other.getNoOfCycles();
        if (this$noOfCycles == null ? other$noOfCycles != null : !this$noOfCycles.equals(other$noOfCycles)) {
            return false;
        }
        String this$billingChargeType = this.getBillingChargeType();
        String other$billingChargeType = other.getBillingChargeType();
        if (this$billingChargeType == null ? other$billingChargeType != null : !this$billingChargeType.equals(other$billingChargeType)) {
            return false;
        }
        String this$upcPriceCategory = this.getUpcPriceCategory();
        String other$upcPriceCategory = other.getUpcPriceCategory();
        if (this$upcPriceCategory == null ? other$upcPriceCategory != null : !this$upcPriceCategory.equals(other$upcPriceCategory)) {
            return false;
        }
        String this$tierbased = this.getTierbased();
        String other$tierbased = other.getTierbased();
        if (this$tierbased == null ? other$tierbased != null : !this$tierbased.equals(other$tierbased)) {
            return false;
        }
        List<BSTiers> this$tiers = this.getTiers();
        List<BSTiers> other$tiers = other.getTiers();
        if (this$tiers == null ? other$tiers != null : !((Object)this$tiers).equals(other$tiers)) {
            return false;
        }
        String this$priceCode = this.getPriceCode();
        String other$priceCode = other.getPriceCode();
        if (this$priceCode == null ? other$priceCode != null : !this$priceCode.equals(other$priceCode)) {
            return false;
        }
        String this$overriddenFlag = this.getOverriddenFlag();
        String other$overriddenFlag = other.getOverriddenFlag();
        if (this$overriddenFlag == null ? other$overriddenFlag != null : !this$overriddenFlag.equals(other$overriddenFlag)) {
            return false;
        }
        String this$discountType = this.getDiscountType();
        String other$discountType = other.getDiscountType();
        if (this$discountType == null ? other$discountType != null : !this$discountType.equals(other$discountType)) {
            return false;
        }
        String this$chargeGlCode = this.getChargeGlCode();
        String other$chargeGlCode = other.getChargeGlCode();
        if (this$chargeGlCode == null ? other$chargeGlCode != null : !this$chargeGlCode.equals(other$chargeGlCode)) {
            return false;
        }
        String this$discountDescription = this.getDiscountDescription();
        String other$discountDescription = other.getDiscountDescription();
        if (this$discountDescription == null ? other$discountDescription != null : !this$discountDescription.equals(other$discountDescription)) {
            return false;
        }
        String this$discountLevel = this.getDiscountLevel();
        String other$discountLevel = other.getDiscountLevel();
        if (this$discountLevel == null ? other$discountLevel != null : !this$discountLevel.equals(other$discountLevel)) {
            return false;
        }
        String this$discountName = this.getDiscountName();
        String other$discountName = other.getDiscountName();
        if (this$discountName == null ? other$discountName != null : !this$discountName.equals(other$discountName)) {
            return false;
        }
        String this$discountValue = this.getDiscountValue();
        String other$discountValue = other.getDiscountValue();
        if (this$discountValue == null ? other$discountValue != null : !this$discountValue.equals(other$discountValue)) {
            return false;
        }
        String this$status = this.getStatus();
        String other$status = other.getStatus();
        if (this$status == null ? other$status != null : !this$status.equals(other$status)) {
            return false;
        }
        String this$tenure = this.getTenure();
        String other$tenure = other.getTenure();
        return !(this$tenure == null ? other$tenure != null : !this$tenure.equals(other$tenure));
    }

    protected boolean canEqual(Object other) {
        return other instanceof Charge;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        result = result * 59 + (this.isProrataEnabled() ? 79 : 97);
        String $proRationFlag = this.getProrationFlag();
        result = result * 59 + ($proRationFlag == null ? 43 : $proRationFlag.hashCode());
        result = result * 59 + (this.isChargeOverridden() ? 79 : 97);
        String $upcChargeName = this.getUpcChargeName();
        result = result * 59 + ($upcChargeName == null ? 43 : $upcChargeName.hashCode());
        String $upcChargeId = this.getUpcChargeId();
        result = result * 59 + ($upcChargeId == null ? 43 : $upcChargeId.hashCode());
        String $description = this.getDescription();
        result = result * 59 + ($description == null ? 43 : $description.hashCode());
        String $chargeRecurranceType = this.getChargeRecurranceType();
        result = result * 59 + ($chargeRecurranceType == null ? 43 : $chargeRecurranceType.hashCode());
        String $chargeCategory = this.getChargeCategory();
        result = result * 59 + ($chargeCategory == null ? 43 : $chargeCategory.hashCode());
        String $chargeFrequency = this.getChargeFrequency();
        result = result * 59 + ($chargeFrequency == null ? 43 : $chargeFrequency.hashCode());
        String $quantity = this.getQuantity();
        result = result * 59 + ($quantity == null ? 43 : $quantity.hashCode());
        String $rate = this.getRate();
        result = result * 59 + ($rate == null ? 43 : $rate.hashCode());
        String $amount = this.getAmount();
        result = result * 59 + ($amount == null ? 43 : $amount.hashCode());
        String $chargeVersion = this.getChargeVersion();
        result = result * 59 + ($chargeVersion == null ? 43 : $chargeVersion.hashCode());
        Date $chargeStartDate = this.getChargeStartDate();
        result = result * 59 + ($chargeStartDate == null ? 43 : ((Object)$chargeStartDate).hashCode());
        Date $chargeEndDate = this.getChargeEndDate();
        result = result * 59 + ($chargeEndDate == null ? 43 : ((Object)$chargeEndDate).hashCode());
        String $prorationFlag = this.getProrationFlag();
        result = result * 59 + ($prorationFlag == null ? 43 : $prorationFlag.hashCode());
        String $chargeDesc = this.getChargeDesc();
        result = result * 59 + ($chargeDesc == null ? 43 : $chargeDesc.hashCode());
        String $chargeName = this.getChargeName();
        result = result * 59 + ($chargeName == null ? 43 : $chargeName.hashCode());
        String $chargeCode = this.getChargeCode();
        result = result * 59 + ($chargeCode == null ? 43 : $chargeCode.hashCode());
        String $chargeType = this.getChargeType();
        result = result * 59 + ($chargeType == null ? 43 : $chargeType.hashCode());
        String $chargeValue = this.getChargeValue();
        result = result * 59 + ($chargeValue == null ? 43 : $chargeValue.hashCode());
        String $chargeRemaining = this.getChargeRemaining();
        result = result * 59 + ($chargeRemaining == null ? 43 : $chargeRemaining.hashCode());
        String $chargeApplied = this.getChargeApplied();
        result = result * 59 + ($chargeApplied == null ? 43 : $chargeApplied.hashCode());
        String $chargeTotal = this.getChargeTotal();
        result = result * 59 + ($chargeTotal == null ? 43 : $chargeTotal.hashCode());
        String $chargeFactor = this.getChargeFactor();
        result = result * 59 + ($chargeFactor == null ? 43 : $chargeFactor.hashCode());
        String $startDate = this.getStartDate();
        result = result * 59 + ($startDate == null ? 43 : $startDate.hashCode());
        String $endDate = this.getEndDate();
        result = result * 59 + ($endDate == null ? 43 : $endDate.hashCode());
        String $termTotal = this.getTermTotal();
        result = result * 59 + ($termTotal == null ? 43 : $termTotal.hashCode());
        String $termInterest = this.getTermInterest();
        result = result * 59 + ($termInterest == null ? 43 : $termInterest.hashCode());
        String $termInterestMode = this.getTermInterestMode();
        result = result * 59 + ($termInterestMode == null ? 43 : $termInterestMode.hashCode());
        String $chargeMode = this.getChargeMode();
        result = result * 59 + ($chargeMode == null ? 43 : $chargeMode.hashCode());
        String $planChargeId = this.getPlanChargeId();
        result = result * 59 + ($planChargeId == null ? 43 : $planChargeId.hashCode());
        String $appliedChargeId = this.getAppliedChargeId();
        result = result * 59 + ($appliedChargeId == null ? 43 : $appliedChargeId.hashCode());
        String $chargeId = this.getChargeId();
        result = result * 59 + ($chargeId == null ? 43 : $chargeId.hashCode());
        String $overridden = this.getOverridden();
        result = result * 59 + ($overridden == null ? 43 : $overridden.hashCode());
        String $overriddenCharge = this.getOverriddenCharge();
        result = result * 59 + ($overriddenCharge == null ? 43 : $overriddenCharge.hashCode());
        String $overriddenCycle = this.getOverriddenCycle();
        result = result * 59 + ($overriddenCycle == null ? 43 : $overriddenCycle.hashCode());
        String $overriddenKey = this.getOverriddenKey();
        result = result * 59 + ($overriddenKey == null ? 43 : $overriddenKey.hashCode());
        String $overriddenType = this.getOverriddenType();
        result = result * 59 + ($overriddenType == null ? 43 : $overriddenType.hashCode());
        String $noOfCycles = this.getNoOfCycles();
        result = result * 59 + ($noOfCycles == null ? 43 : $noOfCycles.hashCode());
        String $billingChargeType = this.getBillingChargeType();
        result = result * 59 + ($billingChargeType == null ? 43 : $billingChargeType.hashCode());
        String $upcPriceCategory = this.getUpcPriceCategory();
        result = result * 59 + ($upcPriceCategory == null ? 43 : $upcPriceCategory.hashCode());
        String $tierbased = this.getTierbased();
        result = result * 59 + ($tierbased == null ? 43 : $tierbased.hashCode());
        List<BSTiers> $tiers = this.getTiers();
        result = result * 59 + ($tiers == null ? 43 : ((Object)$tiers).hashCode());
        String $priceCode = this.getPriceCode();
        result = result * 59 + ($priceCode == null ? 43 : $priceCode.hashCode());
        String $overriddenFlag = this.getOverriddenFlag();
        result = result * 59 + ($overriddenFlag == null ? 43 : $overriddenFlag.hashCode());
        String $discountType = this.getDiscountType();
        result = result * 59 + ($discountType == null ? 43 : $discountType.hashCode());
        String $chargeGlCode = this.getChargeGlCode();
        result = result * 59 + ($chargeGlCode == null ? 43 : $chargeGlCode.hashCode());
        String $discountDescription = this.getDiscountDescription();
        result = result * 59 + ($discountDescription == null ? 43 : $discountDescription.hashCode());
        String $discountLevel = this.getDiscountLevel();
        result = result * 59 + ($discountLevel == null ? 43 : $discountLevel.hashCode());
        String $discountName = this.getDiscountName();
        result = result * 59 + ($discountName == null ? 43 : $discountName.hashCode());
        String $discountValue = this.getDiscountValue();
        result = result * 59 + ($discountValue == null ? 43 : $discountValue.hashCode());
        String $status = this.getStatus();
        result = result * 59 + ($status == null ? 43 : $status.hashCode());
        String $tenure = this.getTenure();
        result = result * 59 + ($tenure == null ? 43 : $tenure.hashCode());
        return result;
    }

    public String toString() {
        return "Charge(upcChargeName=" + this.getUpcChargeName() + ", upcChargeId=" + this.getUpcChargeId() + ", description=" + this.getDescription() + ", chargeRecurranceType=" + this.getChargeRecurranceType() + ", chargeCategory=" + this.getChargeCategory() + ", chargeFrequency=" + this.getChargeFrequency() + ", quantity=" + this.getQuantity() + ", rate=" + this.getRate() + ", amount=" + this.getAmount() + ", chargeVersion=" + this.getChargeVersion() + ", chargeStartDate=" + this.getChargeStartDate() + ", chargeEndDate=" + this.getChargeEndDate() + ", prorationFlag=" + this.getProrationFlag() + ", prorataEnabled=" + this.isProrataEnabled() + ", chargeDesc=" + this.getChargeDesc() + ", chargeName=" + this.getChargeName() + ", chargeCode=" + this.getChargeCode() + ", chargeType=" + this.getChargeType() + ", chargeValue=" + this.getChargeValue() + ", chargeRemaining=" + this.getChargeRemaining() + ", chargeApplied=" + this.getChargeApplied() + ", chargeTotal=" + this.getChargeTotal() + ", chargeFactor=" + this.getChargeFactor() + ", startDate=" + this.getStartDate() + ", endDate=" + this.getEndDate() + ", termTotal=" + this.getTermTotal() + ", termInterest=" + this.getTermInterest() + ", termInterestMode=" + this.getTermInterestMode() + ", chargeMode=" + this.getChargeMode() + ", planChargeId=" + this.getPlanChargeId() + ", appliedChargeId=" + this.getAppliedChargeId() + ", chargeId=" + this.getChargeId() + ", overridden=" + this.getOverridden() + ", overriddenCharge=" + this.getOverriddenCharge() + ", overriddenCycle=" + this.getOverriddenCycle() + ", overriddenKey=" + this.getOverriddenKey() + ", overriddenType=" + this.getOverriddenType() + ", noOfCycles=" + this.getNoOfCycles() + ", billingChargeType=" + this.getBillingChargeType() + ", proRationFlag=" + this.getProrationFlag() + ", upcPriceCategory=" + this.getUpcPriceCategory() + ", tierbased=" + this.getTierbased() + ", tiers=" + this.getTiers() + ", chargeOverridden=" + this.isChargeOverridden() + ", priceCode=" + this.getPriceCode() + ", overriddenFlag=" + this.getOverriddenFlag() + ", discountType=" + this.getDiscountType() + ", chargeGlCode=" + this.getChargeGlCode() + ", discountDescription=" + this.getDiscountDescription() + ", discountLevel=" + this.getDiscountLevel() + ", discountName=" + this.getDiscountName() + ", discountValue=" + this.getDiscountValue() + ", status=" + this.getStatus() + ", tenure=" + this.getTenure() + ")";
    }
}

