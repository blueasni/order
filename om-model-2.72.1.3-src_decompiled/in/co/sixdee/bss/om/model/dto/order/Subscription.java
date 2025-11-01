/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonAlias
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  io.swagger.annotations.ApiModel
 */
package in.co.sixdee.bss.om.model.dto.order;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;
import in.co.sixdee.bss.om.model.dto.order.AdditionalParam;
import in.co.sixdee.bss.om.model.dto.order.CFSRef;
import in.co.sixdee.bss.om.model.dto.order.Characteristic;
import in.co.sixdee.bss.om.model.dto.order.Charge;
import in.co.sixdee.bss.om.model.dto.order.Contract;
import in.co.sixdee.bss.om.model.dto.order.EligibilityOffers;
import in.co.sixdee.bss.om.model.dto.order.ProductOffering;
import in.co.sixdee.bss.om.model.dto.order.SubscriptionParameters;
import io.swagger.annotations.ApiModel;
import java.io.Serializable;
import java.util.List;

@ApiModel
public class Subscription
implements Serializable {
    private static final long serialVersionUID = 1L;
    @JsonProperty(value="planId")
    @JsonAlias(value={"id"})
    private String planId;
    @JsonProperty(value="planName")
    @JsonAlias(value={"name"})
    private String planName;
    private String planDesc;
    private String planType;
    private String paymentMode;
    @JsonProperty(value="upcVersion")
    @JsonAlias(value={"versionNo"})
    private String upcVersion;
    private String planGroupId;
    private String planGroupName;
    private String subscriptionId;
    private String activationDate;
    private String expiryDate;
    private List<Charge> charges;
    private List<CFSRef> cfss;
    private List<CFSRef> lrss;
    private List<CFSRef> prss;
    @JsonProperty(value="status")
    @JsonAlias(value={"subscriptionStatus"})
    private String status;
    private EligibilityOffers.PoStatus eligibilityType;
    private String autoRenewal;
    private boolean somCallRqd;
    private boolean esbCallRqd;
    private String externalOfferId;
    private String cpId;
    @JsonAlias(value={"linkPlanId"})
    private String linkedPlanId;
    private List<ProductOffering> eligibilityOffers;
    private String packageType;
    private String subscriptionType;
    private boolean commonAddon;
    private Contract contract;
    private String quantity;
    private String amount;
    private String ocsSubscriptionId;
    private String marketingDescription;
    private boolean mandatoryAddon;
    private String ocsPlanId;
    private String bundlePlans;
    private String isBundle;
    private String parentBundleId;
    private String familyId;
    private List<SubscriptionParameters> subscriptionParameters;
    private List<Characteristic> characteristics;
    private String activationMode;
    private String overriddenPrice;
    private String overriddenName;
    private String taxIncludedAmount;
    private List<AdditionalParam> additionalParams;
    private String offeringSubGroupID;
    private String offeringSubGroupDesc;

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Subscription)) {
            return false;
        }
        Subscription other = (Subscription)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.isSomCallRqd() != other.isSomCallRqd()) {
            return false;
        }
        if (this.isEsbCallRqd() != other.isEsbCallRqd()) {
            return false;
        }
        if (this.isCommonAddon() != other.isCommonAddon()) {
            return false;
        }
        if (this.isMandatoryAddon() != other.isMandatoryAddon()) {
            return false;
        }
        String this$planId = this.getPlanId();
        String other$planId = other.getPlanId();
        if (this$planId == null ? other$planId != null : !this$planId.equals(other$planId)) {
            return false;
        }
        String this$planName = this.getPlanName();
        String other$planName = other.getPlanName();
        if (this$planName == null ? other$planName != null : !this$planName.equals(other$planName)) {
            return false;
        }
        String this$planDesc = this.getPlanDesc();
        String other$planDesc = other.getPlanDesc();
        if (this$planDesc == null ? other$planDesc != null : !this$planDesc.equals(other$planDesc)) {
            return false;
        }
        String this$planType = this.getPlanType();
        String other$planType = other.getPlanType();
        if (this$planType == null ? other$planType != null : !this$planType.equals(other$planType)) {
            return false;
        }
        String this$paymentMode = this.getPaymentMode();
        String other$paymentMode = other.getPaymentMode();
        if (this$paymentMode == null ? other$paymentMode != null : !this$paymentMode.equals(other$paymentMode)) {
            return false;
        }
        String this$upcVersion = this.getUpcVersion();
        String other$upcVersion = other.getUpcVersion();
        if (this$upcVersion == null ? other$upcVersion != null : !this$upcVersion.equals(other$upcVersion)) {
            return false;
        }
        String this$planGroupId = this.getPlanGroupId();
        String other$planGroupId = other.getPlanGroupId();
        if (this$planGroupId == null ? other$planGroupId != null : !this$planGroupId.equals(other$planGroupId)) {
            return false;
        }
        String this$planGroupName = this.getPlanGroupName();
        String other$planGroupName = other.getPlanGroupName();
        if (this$planGroupName == null ? other$planGroupName != null : !this$planGroupName.equals(other$planGroupName)) {
            return false;
        }
        String this$subscriptionId = this.getSubscriptionId();
        String other$subscriptionId = other.getSubscriptionId();
        if (this$subscriptionId == null ? other$subscriptionId != null : !this$subscriptionId.equals(other$subscriptionId)) {
            return false;
        }
        String this$activationDate = this.getActivationDate();
        String other$activationDate = other.getActivationDate();
        if (this$activationDate == null ? other$activationDate != null : !this$activationDate.equals(other$activationDate)) {
            return false;
        }
        String this$expiryDate = this.getExpiryDate();
        String other$expiryDate = other.getExpiryDate();
        if (this$expiryDate == null ? other$expiryDate != null : !this$expiryDate.equals(other$expiryDate)) {
            return false;
        }
        List<Charge> this$charges = this.getCharges();
        List<Charge> other$charges = other.getCharges();
        if (this$charges == null ? other$charges != null : !((Object)this$charges).equals(other$charges)) {
            return false;
        }
        List<CFSRef> this$cfss = this.getCfss();
        List<CFSRef> other$cfss = other.getCfss();
        if (this$cfss == null ? other$cfss != null : !((Object)this$cfss).equals(other$cfss)) {
            return false;
        }
        List<CFSRef> this$lrss = this.getLrss();
        List<CFSRef> other$lrss = other.getLrss();
        if (this$lrss == null ? other$lrss != null : !((Object)this$lrss).equals(other$lrss)) {
            return false;
        }
        List<CFSRef> this$prss = this.getPrss();
        List<CFSRef> other$prss = other.getPrss();
        if (this$prss == null ? other$prss != null : !((Object)this$prss).equals(other$prss)) {
            return false;
        }
        String this$status = this.getStatus();
        String other$status = other.getStatus();
        if (this$status == null ? other$status != null : !this$status.equals(other$status)) {
            return false;
        }
        EligibilityOffers.PoStatus this$eligibilityType = this.getEligibilityType();
        EligibilityOffers.PoStatus other$eligibilityType = other.getEligibilityType();
        if (this$eligibilityType == null ? other$eligibilityType != null : !((Object)this$eligibilityType).equals(other$eligibilityType)) {
            return false;
        }
        String this$autoRenewal = this.getAutoRenewal();
        String other$autoRenewal = other.getAutoRenewal();
        if (this$autoRenewal == null ? other$autoRenewal != null : !this$autoRenewal.equals(other$autoRenewal)) {
            return false;
        }
        String this$externalOfferId = this.getExternalOfferId();
        String other$externalOfferId = other.getExternalOfferId();
        if (this$externalOfferId == null ? other$externalOfferId != null : !this$externalOfferId.equals(other$externalOfferId)) {
            return false;
        }
        String this$cpId = this.getCpId();
        String other$cpId = other.getCpId();
        if (this$cpId == null ? other$cpId != null : !this$cpId.equals(other$cpId)) {
            return false;
        }
        String this$linkedPlanId = this.getLinkedPlanId();
        String other$linkedPlanId = other.getLinkedPlanId();
        if (this$linkedPlanId == null ? other$linkedPlanId != null : !this$linkedPlanId.equals(other$linkedPlanId)) {
            return false;
        }
        List<ProductOffering> this$eligibilityOffers = this.getEligibilityOffers();
        List<ProductOffering> other$eligibilityOffers = other.getEligibilityOffers();
        if (this$eligibilityOffers == null ? other$eligibilityOffers != null : !((Object)this$eligibilityOffers).equals(other$eligibilityOffers)) {
            return false;
        }
        String this$packageType = this.getPackageType();
        String other$packageType = other.getPackageType();
        if (this$packageType == null ? other$packageType != null : !this$packageType.equals(other$packageType)) {
            return false;
        }
        String this$subscriptionType = this.getSubscriptionType();
        String other$subscriptionType = other.getSubscriptionType();
        if (this$subscriptionType == null ? other$subscriptionType != null : !this$subscriptionType.equals(other$subscriptionType)) {
            return false;
        }
        Contract this$contract = this.getContract();
        Contract other$contract = other.getContract();
        if (this$contract == null ? other$contract != null : !this$contract.equals(other$contract)) {
            return false;
        }
        String this$quantity = this.getQuantity();
        String other$quantity = other.getQuantity();
        if (this$quantity == null ? other$quantity != null : !this$quantity.equals(other$quantity)) {
            return false;
        }
        String this$amount = this.getAmount();
        String other$amount = other.getAmount();
        if (this$amount == null ? other$amount != null : !this$amount.equals(other$amount)) {
            return false;
        }
        String this$ocsSubscriptionId = this.getOcsSubscriptionId();
        String other$ocsSubscriptionId = other.getOcsSubscriptionId();
        if (this$ocsSubscriptionId == null ? other$ocsSubscriptionId != null : !this$ocsSubscriptionId.equals(other$ocsSubscriptionId)) {
            return false;
        }
        String this$marketingDescription = this.getMarketingDescription();
        String other$marketingDescription = other.getMarketingDescription();
        if (this$marketingDescription == null ? other$marketingDescription != null : !this$marketingDescription.equals(other$marketingDescription)) {
            return false;
        }
        String this$ocsPlanId = this.getOcsPlanId();
        String other$ocsPlanId = other.getOcsPlanId();
        if (this$ocsPlanId == null ? other$ocsPlanId != null : !this$ocsPlanId.equals(other$ocsPlanId)) {
            return false;
        }
        String this$bundlePlans = this.getBundlePlans();
        String other$bundlePlans = other.getBundlePlans();
        if (this$bundlePlans == null ? other$bundlePlans != null : !this$bundlePlans.equals(other$bundlePlans)) {
            return false;
        }
        String this$isBundle = this.getIsBundle();
        String other$isBundle = other.getIsBundle();
        if (this$isBundle == null ? other$isBundle != null : !this$isBundle.equals(other$isBundle)) {
            return false;
        }
        String this$parentBundleId = this.getParentBundleId();
        String other$parentBundleId = other.getParentBundleId();
        if (this$parentBundleId == null ? other$parentBundleId != null : !this$parentBundleId.equals(other$parentBundleId)) {
            return false;
        }
        String this$familyId = this.getFamilyId();
        String other$familyId = other.getFamilyId();
        if (this$familyId == null ? other$familyId != null : !this$familyId.equals(other$familyId)) {
            return false;
        }
        List<SubscriptionParameters> this$subscriptionParameters = this.getSubscriptionParameters();
        List<SubscriptionParameters> other$subscriptionParameters = other.getSubscriptionParameters();
        if (this$subscriptionParameters == null ? other$subscriptionParameters != null : !((Object)this$subscriptionParameters).equals(other$subscriptionParameters)) {
            return false;
        }
        List<Characteristic> this$characteristics = this.getCharacteristics();
        List<Characteristic> other$characteristics = other.getCharacteristics();
        if (this$characteristics == null ? other$characteristics != null : !((Object)this$characteristics).equals(other$characteristics)) {
            return false;
        }
        String this$activationMode = this.getActivationMode();
        String other$activationMode = other.getActivationMode();
        if (this$activationMode == null ? other$activationMode != null : !this$activationMode.equals(other$activationMode)) {
            return false;
        }
        String this$overriddenPrice = this.getOverriddenPrice();
        String other$overriddenPrice = other.getOverriddenPrice();
        if (this$overriddenPrice == null ? other$overriddenPrice != null : !this$overriddenPrice.equals(other$overriddenPrice)) {
            return false;
        }
        String this$overriddenName = this.getOverriddenName();
        String other$overriddenName = other.getOverriddenName();
        if (this$overriddenName == null ? other$overriddenName != null : !this$overriddenName.equals(other$overriddenName)) {
            return false;
        }
        String this$taxIncludedAmount = this.getTaxIncludedAmount();
        String other$taxIncludedAmount = other.getTaxIncludedAmount();
        if (this$taxIncludedAmount == null ? other$taxIncludedAmount != null : !this$taxIncludedAmount.equals(other$taxIncludedAmount)) {
            return false;
        }
        List<AdditionalParam> this$additionalParams = this.getAdditionalParams();
        List<AdditionalParam> other$additionalParams = other.getAdditionalParams();
        if (this$additionalParams == null ? other$additionalParams != null : !((Object)this$additionalParams).equals(other$additionalParams)) {
            return false;
        }
        String this$offeringSubGroupID = this.getOfferingSubGroupID();
        String other$offeringSubGroupID = other.getOfferingSubGroupID();
        if (this$offeringSubGroupID == null ? other$offeringSubGroupID != null : !this$offeringSubGroupID.equals(other$offeringSubGroupID)) {
            return false;
        }
        String this$offeringSubGroupDesc = this.getOfferingSubGroupDesc();
        String other$offeringSubGroupDesc = other.getOfferingSubGroupDesc();
        return !(this$offeringSubGroupDesc == null ? other$offeringSubGroupDesc != null : !this$offeringSubGroupDesc.equals(other$offeringSubGroupDesc));
    }

    protected boolean canEqual(Object other) {
        return other instanceof Subscription;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        result = result * 59 + (this.isSomCallRqd() ? 79 : 97);
        result = result * 59 + (this.isEsbCallRqd() ? 79 : 97);
        result = result * 59 + (this.isCommonAddon() ? 79 : 97);
        result = result * 59 + (this.isMandatoryAddon() ? 79 : 97);
        String $planId = this.getPlanId();
        result = result * 59 + ($planId == null ? 43 : $planId.hashCode());
        String $planName = this.getPlanName();
        result = result * 59 + ($planName == null ? 43 : $planName.hashCode());
        String $planDesc = this.getPlanDesc();
        result = result * 59 + ($planDesc == null ? 43 : $planDesc.hashCode());
        String $planType = this.getPlanType();
        result = result * 59 + ($planType == null ? 43 : $planType.hashCode());
        String $paymentMode = this.getPaymentMode();
        result = result * 59 + ($paymentMode == null ? 43 : $paymentMode.hashCode());
        String $upcVersion = this.getUpcVersion();
        result = result * 59 + ($upcVersion == null ? 43 : $upcVersion.hashCode());
        String $planGroupId = this.getPlanGroupId();
        result = result * 59 + ($planGroupId == null ? 43 : $planGroupId.hashCode());
        String $planGroupName = this.getPlanGroupName();
        result = result * 59 + ($planGroupName == null ? 43 : $planGroupName.hashCode());
        String $subscriptionId = this.getSubscriptionId();
        result = result * 59 + ($subscriptionId == null ? 43 : $subscriptionId.hashCode());
        String $activationDate = this.getActivationDate();
        result = result * 59 + ($activationDate == null ? 43 : $activationDate.hashCode());
        String $expiryDate = this.getExpiryDate();
        result = result * 59 + ($expiryDate == null ? 43 : $expiryDate.hashCode());
        List<Charge> $charges = this.getCharges();
        result = result * 59 + ($charges == null ? 43 : ((Object)$charges).hashCode());
        List<CFSRef> $cfss = this.getCfss();
        result = result * 59 + ($cfss == null ? 43 : ((Object)$cfss).hashCode());
        List<CFSRef> $lrss = this.getLrss();
        result = result * 59 + ($lrss == null ? 43 : ((Object)$lrss).hashCode());
        List<CFSRef> $prss = this.getPrss();
        result = result * 59 + ($prss == null ? 43 : ((Object)$prss).hashCode());
        String $status = this.getStatus();
        result = result * 59 + ($status == null ? 43 : $status.hashCode());
        EligibilityOffers.PoStatus $eligibilityType = this.getEligibilityType();
        result = result * 59 + ($eligibilityType == null ? 43 : ((Object)$eligibilityType).hashCode());
        String $autoRenewal = this.getAutoRenewal();
        result = result * 59 + ($autoRenewal == null ? 43 : $autoRenewal.hashCode());
        String $externalOfferId = this.getExternalOfferId();
        result = result * 59 + ($externalOfferId == null ? 43 : $externalOfferId.hashCode());
        String $cpId = this.getCpId();
        result = result * 59 + ($cpId == null ? 43 : $cpId.hashCode());
        String $linkedPlanId = this.getLinkedPlanId();
        result = result * 59 + ($linkedPlanId == null ? 43 : $linkedPlanId.hashCode());
        List<ProductOffering> $eligibilityOffers = this.getEligibilityOffers();
        result = result * 59 + ($eligibilityOffers == null ? 43 : ((Object)$eligibilityOffers).hashCode());
        String $packageType = this.getPackageType();
        result = result * 59 + ($packageType == null ? 43 : $packageType.hashCode());
        String $subscriptionType = this.getSubscriptionType();
        result = result * 59 + ($subscriptionType == null ? 43 : $subscriptionType.hashCode());
        Contract $contract = this.getContract();
        result = result * 59 + ($contract == null ? 43 : $contract.hashCode());
        String $quantity = this.getQuantity();
        result = result * 59 + ($quantity == null ? 43 : $quantity.hashCode());
        String $amount = this.getAmount();
        result = result * 59 + ($amount == null ? 43 : $amount.hashCode());
        String $ocsSubscriptionId = this.getOcsSubscriptionId();
        result = result * 59 + ($ocsSubscriptionId == null ? 43 : $ocsSubscriptionId.hashCode());
        String $marketingDescription = this.getMarketingDescription();
        result = result * 59 + ($marketingDescription == null ? 43 : $marketingDescription.hashCode());
        String $ocsPlanId = this.getOcsPlanId();
        result = result * 59 + ($ocsPlanId == null ? 43 : $ocsPlanId.hashCode());
        String $bundlePlans = this.getBundlePlans();
        result = result * 59 + ($bundlePlans == null ? 43 : $bundlePlans.hashCode());
        String $isBundle = this.getIsBundle();
        result = result * 59 + ($isBundle == null ? 43 : $isBundle.hashCode());
        String $parentBundleId = this.getParentBundleId();
        result = result * 59 + ($parentBundleId == null ? 43 : $parentBundleId.hashCode());
        String $familyId = this.getFamilyId();
        result = result * 59 + ($familyId == null ? 43 : $familyId.hashCode());
        List<SubscriptionParameters> $subscriptionParameters = this.getSubscriptionParameters();
        result = result * 59 + ($subscriptionParameters == null ? 43 : ((Object)$subscriptionParameters).hashCode());
        List<Characteristic> $characteristics = this.getCharacteristics();
        result = result * 59 + ($characteristics == null ? 43 : ((Object)$characteristics).hashCode());
        String $activationMode = this.getActivationMode();
        result = result * 59 + ($activationMode == null ? 43 : $activationMode.hashCode());
        String $overriddenPrice = this.getOverriddenPrice();
        result = result * 59 + ($overriddenPrice == null ? 43 : $overriddenPrice.hashCode());
        String $overriddenName = this.getOverriddenName();
        result = result * 59 + ($overriddenName == null ? 43 : $overriddenName.hashCode());
        String $taxIncludedAmount = this.getTaxIncludedAmount();
        result = result * 59 + ($taxIncludedAmount == null ? 43 : $taxIncludedAmount.hashCode());
        List<AdditionalParam> $additionalParams = this.getAdditionalParams();
        result = result * 59 + ($additionalParams == null ? 43 : ((Object)$additionalParams).hashCode());
        String $offeringSubGroupID = this.getOfferingSubGroupID();
        result = result * 59 + ($offeringSubGroupID == null ? 43 : $offeringSubGroupID.hashCode());
        String $offeringSubGroupDesc = this.getOfferingSubGroupDesc();
        result = result * 59 + ($offeringSubGroupDesc == null ? 43 : $offeringSubGroupDesc.hashCode());
        return result;
    }

    public String getPlanId() {
        return this.planId;
    }

    public String getPlanName() {
        return this.planName;
    }

    public String getPlanDesc() {
        return this.planDesc;
    }

    public String getPlanType() {
        return this.planType;
    }

    public String getPaymentMode() {
        return this.paymentMode;
    }

    public String getUpcVersion() {
        return this.upcVersion;
    }

    public String getPlanGroupId() {
        return this.planGroupId;
    }

    public String getPlanGroupName() {
        return this.planGroupName;
    }

    public String getSubscriptionId() {
        return this.subscriptionId;
    }

    public String getActivationDate() {
        return this.activationDate;
    }

    public String getExpiryDate() {
        return this.expiryDate;
    }

    public List<Charge> getCharges() {
        return this.charges;
    }

    public List<CFSRef> getCfss() {
        return this.cfss;
    }

    public List<CFSRef> getLrss() {
        return this.lrss;
    }

    public List<CFSRef> getPrss() {
        return this.prss;
    }

    public String getStatus() {
        return this.status;
    }

    public EligibilityOffers.PoStatus getEligibilityType() {
        return this.eligibilityType;
    }

    public String getAutoRenewal() {
        return this.autoRenewal;
    }

    public boolean isSomCallRqd() {
        return this.somCallRqd;
    }

    public boolean isEsbCallRqd() {
        return this.esbCallRqd;
    }

    public String getExternalOfferId() {
        return this.externalOfferId;
    }

    public String getCpId() {
        return this.cpId;
    }

    public String getLinkedPlanId() {
        return this.linkedPlanId;
    }

    public List<ProductOffering> getEligibilityOffers() {
        return this.eligibilityOffers;
    }

    public String getPackageType() {
        return this.packageType;
    }

    public String getSubscriptionType() {
        return this.subscriptionType;
    }

    public boolean isCommonAddon() {
        return this.commonAddon;
    }

    public Contract getContract() {
        return this.contract;
    }

    public String getQuantity() {
        return this.quantity;
    }

    public String getAmount() {
        return this.amount;
    }

    public String getOcsSubscriptionId() {
        return this.ocsSubscriptionId;
    }

    public String getMarketingDescription() {
        return this.marketingDescription;
    }

    public boolean isMandatoryAddon() {
        return this.mandatoryAddon;
    }

    public String getOcsPlanId() {
        return this.ocsPlanId;
    }

    public String getBundlePlans() {
        return this.bundlePlans;
    }

    public String getIsBundle() {
        return this.isBundle;
    }

    public String getParentBundleId() {
        return this.parentBundleId;
    }

    public String getFamilyId() {
        return this.familyId;
    }

    public List<SubscriptionParameters> getSubscriptionParameters() {
        return this.subscriptionParameters;
    }

    public List<Characteristic> getCharacteristics() {
        return this.characteristics;
    }

    public String getActivationMode() {
        return this.activationMode;
    }

    public String getOverriddenPrice() {
        return this.overriddenPrice;
    }

    public String getOverriddenName() {
        return this.overriddenName;
    }

    public String getTaxIncludedAmount() {
        return this.taxIncludedAmount;
    }

    public List<AdditionalParam> getAdditionalParams() {
        return this.additionalParams;
    }

    public String getOfferingSubGroupID() {
        return this.offeringSubGroupID;
    }

    public String getOfferingSubGroupDesc() {
        return this.offeringSubGroupDesc;
    }

    @JsonProperty(value="planId")
    @JsonAlias(value={"id"})
    public void setPlanId(String planId) {
        this.planId = planId;
    }

    @JsonProperty(value="planName")
    @JsonAlias(value={"name"})
    public void setPlanName(String planName) {
        this.planName = planName;
    }

    public void setPlanDesc(String planDesc) {
        this.planDesc = planDesc;
    }

    public void setPlanType(String planType) {
        this.planType = planType;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    @JsonProperty(value="upcVersion")
    @JsonAlias(value={"versionNo"})
    public void setUpcVersion(String upcVersion) {
        this.upcVersion = upcVersion;
    }

    public void setPlanGroupId(String planGroupId) {
        this.planGroupId = planGroupId;
    }

    public void setPlanGroupName(String planGroupName) {
        this.planGroupName = planGroupName;
    }

    public void setSubscriptionId(String subscriptionId) {
        this.subscriptionId = subscriptionId;
    }

    public void setActivationDate(String activationDate) {
        this.activationDate = activationDate;
    }

    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate;
    }

    public void setCharges(List<Charge> charges) {
        this.charges = charges;
    }

    public void setCfss(List<CFSRef> cfss) {
        this.cfss = cfss;
    }

    public void setLrss(List<CFSRef> lrss) {
        this.lrss = lrss;
    }

    public void setPrss(List<CFSRef> prss) {
        this.prss = prss;
    }

    @JsonProperty(value="status")
    @JsonAlias(value={"subscriptionStatus"})
    public void setStatus(String status) {
        this.status = status;
    }

    public void setEligibilityType(EligibilityOffers.PoStatus eligibilityType) {
        this.eligibilityType = eligibilityType;
    }

    public void setAutoRenewal(String autoRenewal) {
        this.autoRenewal = autoRenewal;
    }

    public void setSomCallRqd(boolean somCallRqd) {
        this.somCallRqd = somCallRqd;
    }

    public void setEsbCallRqd(boolean esbCallRqd) {
        this.esbCallRqd = esbCallRqd;
    }

    public void setExternalOfferId(String externalOfferId) {
        this.externalOfferId = externalOfferId;
    }

    public void setCpId(String cpId) {
        this.cpId = cpId;
    }

    @JsonAlias(value={"linkPlanId"})
    public void setLinkedPlanId(String linkedPlanId) {
        this.linkedPlanId = linkedPlanId;
    }

    public void setEligibilityOffers(List<ProductOffering> eligibilityOffers) {
        this.eligibilityOffers = eligibilityOffers;
    }

    public void setPackageType(String packageType) {
        this.packageType = packageType;
    }

    public void setSubscriptionType(String subscriptionType) {
        this.subscriptionType = subscriptionType;
    }

    public void setCommonAddon(boolean commonAddon) {
        this.commonAddon = commonAddon;
    }

    public void setContract(Contract contract) {
        this.contract = contract;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public void setOcsSubscriptionId(String ocsSubscriptionId) {
        this.ocsSubscriptionId = ocsSubscriptionId;
    }

    public void setMarketingDescription(String marketingDescription) {
        this.marketingDescription = marketingDescription;
    }

    public void setMandatoryAddon(boolean mandatoryAddon) {
        this.mandatoryAddon = mandatoryAddon;
    }

    public void setOcsPlanId(String ocsPlanId) {
        this.ocsPlanId = ocsPlanId;
    }

    public void setBundlePlans(String bundlePlans) {
        this.bundlePlans = bundlePlans;
    }

    public void setIsBundle(String isBundle) {
        this.isBundle = isBundle;
    }

    public void setParentBundleId(String parentBundleId) {
        this.parentBundleId = parentBundleId;
    }

    public void setFamilyId(String familyId) {
        this.familyId = familyId;
    }

    public void setSubscriptionParameters(List<SubscriptionParameters> subscriptionParameters) {
        this.subscriptionParameters = subscriptionParameters;
    }

    public void setCharacteristics(List<Characteristic> characteristics) {
        this.characteristics = characteristics;
    }

    public void setActivationMode(String activationMode) {
        this.activationMode = activationMode;
    }

    public void setOverriddenPrice(String overriddenPrice) {
        this.overriddenPrice = overriddenPrice;
    }

    public void setOverriddenName(String overriddenName) {
        this.overriddenName = overriddenName;
    }

    public void setTaxIncludedAmount(String taxIncludedAmount) {
        this.taxIncludedAmount = taxIncludedAmount;
    }

    public void setAdditionalParams(List<AdditionalParam> additionalParams) {
        this.additionalParams = additionalParams;
    }

    public void setOfferingSubGroupID(String offeringSubGroupID) {
        this.offeringSubGroupID = offeringSubGroupID;
    }

    public void setOfferingSubGroupDesc(String offeringSubGroupDesc) {
        this.offeringSubGroupDesc = offeringSubGroupDesc;
    }

    public String toString() {
        return "Subscription(planId=" + this.getPlanId() + ", planName=" + this.getPlanName() + ", planDesc=" + this.getPlanDesc() + ", planType=" + this.getPlanType() + ", paymentMode=" + this.getPaymentMode() + ", upcVersion=" + this.getUpcVersion() + ", planGroupId=" + this.getPlanGroupId() + ", planGroupName=" + this.getPlanGroupName() + ", subscriptionId=" + this.getSubscriptionId() + ", activationDate=" + this.getActivationDate() + ", expiryDate=" + this.getExpiryDate() + ", charges=" + this.getCharges() + ", cfss=" + this.getCfss() + ", lrss=" + this.getLrss() + ", prss=" + this.getPrss() + ", status=" + this.getStatus() + ", eligibilityType=" + this.getEligibilityType() + ", autoRenewal=" + this.getAutoRenewal() + ", somCallRqd=" + this.isSomCallRqd() + ", esbCallRqd=" + this.isEsbCallRqd() + ", externalOfferId=" + this.getExternalOfferId() + ", cpId=" + this.getCpId() + ", linkedPlanId=" + this.getLinkedPlanId() + ", eligibilityOffers=" + this.getEligibilityOffers() + ", packageType=" + this.getPackageType() + ", subscriptionType=" + this.getSubscriptionType() + ", commonAddon=" + this.isCommonAddon() + ", contract=" + this.getContract() + ", quantity=" + this.getQuantity() + ", amount=" + this.getAmount() + ", ocsSubscriptionId=" + this.getOcsSubscriptionId() + ", marketingDescription=" + this.getMarketingDescription() + ", mandatoryAddon=" + this.isMandatoryAddon() + ", ocsPlanId=" + this.getOcsPlanId() + ", bundlePlans=" + this.getBundlePlans() + ", isBundle=" + this.getIsBundle() + ", parentBundleId=" + this.getParentBundleId() + ", familyId=" + this.getFamilyId() + ", subscriptionParameters=" + this.getSubscriptionParameters() + ", characteristics=" + this.getCharacteristics() + ", activationMode=" + this.getActivationMode() + ", overriddenPrice=" + this.getOverriddenPrice() + ", overriddenName=" + this.getOverriddenName() + ", taxIncludedAmount=" + this.getTaxIncludedAmount() + ", additionalParams=" + this.getAdditionalParams() + ", offeringSubGroupID=" + this.getOfferingSubGroupID() + ", offeringSubGroupDesc=" + this.getOfferingSubGroupDesc() + ")";
    }
}

