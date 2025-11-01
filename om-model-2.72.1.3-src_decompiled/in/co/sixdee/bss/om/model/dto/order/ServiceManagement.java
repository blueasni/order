/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 *  io.swagger.annotations.ApiModelProperty
 */
package in.co.sixdee.bss.om.model.dto.order;

import in.co.sixdee.bss.om.model.dto.order.Adjustment;
import in.co.sixdee.bss.om.model.dto.order.BasicInfo;
import in.co.sixdee.bss.om.model.dto.order.Beneficiaries;
import in.co.sixdee.bss.om.model.dto.order.BucketDetails;
import in.co.sixdee.bss.om.model.dto.order.Cart;
import in.co.sixdee.bss.om.model.dto.order.Characteristic;
import in.co.sixdee.bss.om.model.dto.order.ContactMedium;
import in.co.sixdee.bss.om.model.dto.order.Contract;
import in.co.sixdee.bss.om.model.dto.order.CreditLimitInfo;
import in.co.sixdee.bss.om.model.dto.order.Deposit;
import in.co.sixdee.bss.om.model.dto.order.HlrServices;
import in.co.sixdee.bss.om.model.dto.order.SafeCustody;
import in.co.sixdee.bss.om.model.dto.order.ServiceGroups;
import in.co.sixdee.bss.om.model.dto.order.ServiceIds;
import in.co.sixdee.bss.om.model.dto.order.Subscription;
import in.co.sixdee.bss.om.model.dto.order.Validity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;
import java.util.List;

@ApiModel
public class ServiceManagement
implements Serializable {
    private static final long serialVersionUID = 6573406665866741586L;
    private String serviceId;
    private String currentImsi;
    private String newImsi;
    private String currentIccid;
    private String newIccid;
    @ApiModelProperty(value="")
    private List<Characteristic> characteristics;
    private List<Subscription> subscriptions;
    private String destinationConnectionType;
    private String osCreditBalTransfer;
    private String depositTransfer;
    private String chargeFromFlag;
    private String duplicatePlanDetails;
    private String creditLimit;
    private String creditClass;
    private String languageId;
    private Cart oldCart;
    private Cart newCart;
    private Adjustment adjustment;
    private Validity validity;
    private String reason;
    private List<HlrServices> hlrServices;
    @ApiModelProperty(value="")
    private List<BasicInfo> basicInfo;
    private String serviceSeqId;
    private String deviceId;
    private String status;
    private String destinationProfileId;
    private String destinationAccountId;
    private String destinationServiceName;
    private String currentState;
    private String newState;
    private String reasonCode;
    private String reasonDesc;
    @ApiModelProperty(value="")
    private BucketDetails bucketDetails;
    private CreditLimitInfo creditLimitInfo;
    private SafeCustody safeCustody;
    private Deposit deposit;
    private Contract contract;
    private String creditLimitUpdateReqd;
    private String depositReqd;
    private String primaryNumber;
    private String redemptionEnabled;
    private String autoEnrollment;
    private String mpesaUniqueId;
    private String freezeDuration;
    private String freezeCharges;
    private String ocsTriggerEvent;
    private String alternatePhoneNumber;
    private String sponsorMsisdn;
    private String beneficiary;
    private String quota;
    private String groupId;
    private List<Beneficiaries> beneficiaries;
    private String adjustmentAmount;
    private String registrationStatus;
    private String paymentChannel;
    private String oobFlag;
    private String mpesaAllowed;
    private String identifier;
    private String identifierType;
    private String stampDutyCharges;
    private String upcChargeId;
    private String beneficiaryMsisdn;
    private String externalTransactionId;
    private String airtime;
    private String purchasedTime;
    private List<ServiceIds> serviceIds;
    private String notificationAllowedForPrimaryNumber;
    private String initiatorPrimaryNumber;
    private List<ContactMedium> contactMedium;
    private List<BasicInfo> customData;
    private List<ServiceGroups> serviceGroups;
    private String blackListSenderName;
    private String action;
    private String blackListType;
    private String blackListValue;
    private String subscriptionLevel;
    private String accountId;
    private String portOut;
    private String planName;
    private String totalQuota;
    private String offerId;
    private String campaignType;
    private String validityDays;
    private String comments;

    public String getServiceId() {
        return this.serviceId;
    }

    public String getCurrentImsi() {
        return this.currentImsi;
    }

    public String getNewImsi() {
        return this.newImsi;
    }

    public String getCurrentIccid() {
        return this.currentIccid;
    }

    public String getNewIccid() {
        return this.newIccid;
    }

    public List<Characteristic> getCharacteristics() {
        return this.characteristics;
    }

    public List<Subscription> getSubscriptions() {
        return this.subscriptions;
    }

    public String getDestinationConnectionType() {
        return this.destinationConnectionType;
    }

    public String getOsCreditBalTransfer() {
        return this.osCreditBalTransfer;
    }

    public String getDepositTransfer() {
        return this.depositTransfer;
    }

    public String getChargeFromFlag() {
        return this.chargeFromFlag;
    }

    public String getDuplicatePlanDetails() {
        return this.duplicatePlanDetails;
    }

    public String getCreditLimit() {
        return this.creditLimit;
    }

    public String getCreditClass() {
        return this.creditClass;
    }

    public String getLanguageId() {
        return this.languageId;
    }

    public Cart getOldCart() {
        return this.oldCart;
    }

    public Cart getNewCart() {
        return this.newCart;
    }

    public Adjustment getAdjustment() {
        return this.adjustment;
    }

    public Validity getValidity() {
        return this.validity;
    }

    public String getReason() {
        return this.reason;
    }

    public List<HlrServices> getHlrServices() {
        return this.hlrServices;
    }

    public List<BasicInfo> getBasicInfo() {
        return this.basicInfo;
    }

    public String getServiceSeqId() {
        return this.serviceSeqId;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getStatus() {
        return this.status;
    }

    public String getDestinationProfileId() {
        return this.destinationProfileId;
    }

    public String getDestinationAccountId() {
        return this.destinationAccountId;
    }

    public String getDestinationServiceName() {
        return this.destinationServiceName;
    }

    public String getCurrentState() {
        return this.currentState;
    }

    public String getNewState() {
        return this.newState;
    }

    public String getReasonCode() {
        return this.reasonCode;
    }

    public String getReasonDesc() {
        return this.reasonDesc;
    }

    public BucketDetails getBucketDetails() {
        return this.bucketDetails;
    }

    public CreditLimitInfo getCreditLimitInfo() {
        return this.creditLimitInfo;
    }

    public SafeCustody getSafeCustody() {
        return this.safeCustody;
    }

    public Deposit getDeposit() {
        return this.deposit;
    }

    public Contract getContract() {
        return this.contract;
    }

    public String getCreditLimitUpdateReqd() {
        return this.creditLimitUpdateReqd;
    }

    public String getDepositReqd() {
        return this.depositReqd;
    }

    public String getPrimaryNumber() {
        return this.primaryNumber;
    }

    public String getRedemptionEnabled() {
        return this.redemptionEnabled;
    }

    public String getAutoEnrollment() {
        return this.autoEnrollment;
    }

    public String getMpesaUniqueId() {
        return this.mpesaUniqueId;
    }

    public String getFreezeDuration() {
        return this.freezeDuration;
    }

    public String getFreezeCharges() {
        return this.freezeCharges;
    }

    public String getOcsTriggerEvent() {
        return this.ocsTriggerEvent;
    }

    public String getAlternatePhoneNumber() {
        return this.alternatePhoneNumber;
    }

    public String getSponsorMsisdn() {
        return this.sponsorMsisdn;
    }

    public String getBeneficiary() {
        return this.beneficiary;
    }

    public String getQuota() {
        return this.quota;
    }

    public String getGroupId() {
        return this.groupId;
    }

    public List<Beneficiaries> getBeneficiaries() {
        return this.beneficiaries;
    }

    public String getAdjustmentAmount() {
        return this.adjustmentAmount;
    }

    public String getRegistrationStatus() {
        return this.registrationStatus;
    }

    public String getPaymentChannel() {
        return this.paymentChannel;
    }

    public String getOobFlag() {
        return this.oobFlag;
    }

    public String getMpesaAllowed() {
        return this.mpesaAllowed;
    }

    public String getIdentifier() {
        return this.identifier;
    }

    public String getIdentifierType() {
        return this.identifierType;
    }

    public String getStampDutyCharges() {
        return this.stampDutyCharges;
    }

    public String getUpcChargeId() {
        return this.upcChargeId;
    }

    public String getBeneficiaryMsisdn() {
        return this.beneficiaryMsisdn;
    }

    public String getExternalTransactionId() {
        return this.externalTransactionId;
    }

    public String getAirtime() {
        return this.airtime;
    }

    public String getPurchasedTime() {
        return this.purchasedTime;
    }

    public List<ServiceIds> getServiceIds() {
        return this.serviceIds;
    }

    public String getNotificationAllowedForPrimaryNumber() {
        return this.notificationAllowedForPrimaryNumber;
    }

    public String getInitiatorPrimaryNumber() {
        return this.initiatorPrimaryNumber;
    }

    public List<ContactMedium> getContactMedium() {
        return this.contactMedium;
    }

    public List<BasicInfo> getCustomData() {
        return this.customData;
    }

    public List<ServiceGroups> getServiceGroups() {
        return this.serviceGroups;
    }

    public String getBlackListSenderName() {
        return this.blackListSenderName;
    }

    public String getAction() {
        return this.action;
    }

    public String getBlackListType() {
        return this.blackListType;
    }

    public String getBlackListValue() {
        return this.blackListValue;
    }

    public String getSubscriptionLevel() {
        return this.subscriptionLevel;
    }

    public String getAccountId() {
        return this.accountId;
    }

    public String getPortOut() {
        return this.portOut;
    }

    public String getPlanName() {
        return this.planName;
    }

    public String getTotalQuota() {
        return this.totalQuota;
    }

    public String getOfferId() {
        return this.offerId;
    }

    public String getCampaignType() {
        return this.campaignType;
    }

    public String getValidityDays() {
        return this.validityDays;
    }

    public String getComments() {
        return this.comments;
    }

    public void setServiceId(String serviceId) {
        this.serviceId = serviceId;
    }

    public void setCurrentImsi(String currentImsi) {
        this.currentImsi = currentImsi;
    }

    public void setNewImsi(String newImsi) {
        this.newImsi = newImsi;
    }

    public void setCurrentIccid(String currentIccid) {
        this.currentIccid = currentIccid;
    }

    public void setNewIccid(String newIccid) {
        this.newIccid = newIccid;
    }

    public void setCharacteristics(List<Characteristic> characteristics) {
        this.characteristics = characteristics;
    }

    public void setSubscriptions(List<Subscription> subscriptions) {
        this.subscriptions = subscriptions;
    }

    public void setDestinationConnectionType(String destinationConnectionType) {
        this.destinationConnectionType = destinationConnectionType;
    }

    public void setOsCreditBalTransfer(String osCreditBalTransfer) {
        this.osCreditBalTransfer = osCreditBalTransfer;
    }

    public void setDepositTransfer(String depositTransfer) {
        this.depositTransfer = depositTransfer;
    }

    public void setChargeFromFlag(String chargeFromFlag) {
        this.chargeFromFlag = chargeFromFlag;
    }

    public void setDuplicatePlanDetails(String duplicatePlanDetails) {
        this.duplicatePlanDetails = duplicatePlanDetails;
    }

    public void setCreditLimit(String creditLimit) {
        this.creditLimit = creditLimit;
    }

    public void setCreditClass(String creditClass) {
        this.creditClass = creditClass;
    }

    public void setLanguageId(String languageId) {
        this.languageId = languageId;
    }

    public void setOldCart(Cart oldCart) {
        this.oldCart = oldCart;
    }

    public void setNewCart(Cart newCart) {
        this.newCart = newCart;
    }

    public void setAdjustment(Adjustment adjustment) {
        this.adjustment = adjustment;
    }

    public void setValidity(Validity validity) {
        this.validity = validity;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public void setHlrServices(List<HlrServices> hlrServices) {
        this.hlrServices = hlrServices;
    }

    public void setBasicInfo(List<BasicInfo> basicInfo) {
        this.basicInfo = basicInfo;
    }

    public void setServiceSeqId(String serviceSeqId) {
        this.serviceSeqId = serviceSeqId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setDestinationProfileId(String destinationProfileId) {
        this.destinationProfileId = destinationProfileId;
    }

    public void setDestinationAccountId(String destinationAccountId) {
        this.destinationAccountId = destinationAccountId;
    }

    public void setDestinationServiceName(String destinationServiceName) {
        this.destinationServiceName = destinationServiceName;
    }

    public void setCurrentState(String currentState) {
        this.currentState = currentState;
    }

    public void setNewState(String newState) {
        this.newState = newState;
    }

    public void setReasonCode(String reasonCode) {
        this.reasonCode = reasonCode;
    }

    public void setReasonDesc(String reasonDesc) {
        this.reasonDesc = reasonDesc;
    }

    public void setBucketDetails(BucketDetails bucketDetails) {
        this.bucketDetails = bucketDetails;
    }

    public void setCreditLimitInfo(CreditLimitInfo creditLimitInfo) {
        this.creditLimitInfo = creditLimitInfo;
    }

    public void setSafeCustody(SafeCustody safeCustody) {
        this.safeCustody = safeCustody;
    }

    public void setDeposit(Deposit deposit) {
        this.deposit = deposit;
    }

    public void setContract(Contract contract) {
        this.contract = contract;
    }

    public void setCreditLimitUpdateReqd(String creditLimitUpdateReqd) {
        this.creditLimitUpdateReqd = creditLimitUpdateReqd;
    }

    public void setDepositReqd(String depositReqd) {
        this.depositReqd = depositReqd;
    }

    public void setPrimaryNumber(String primaryNumber) {
        this.primaryNumber = primaryNumber;
    }

    public void setRedemptionEnabled(String redemptionEnabled) {
        this.redemptionEnabled = redemptionEnabled;
    }

    public void setAutoEnrollment(String autoEnrollment) {
        this.autoEnrollment = autoEnrollment;
    }

    public void setMpesaUniqueId(String mpesaUniqueId) {
        this.mpesaUniqueId = mpesaUniqueId;
    }

    public void setFreezeDuration(String freezeDuration) {
        this.freezeDuration = freezeDuration;
    }

    public void setFreezeCharges(String freezeCharges) {
        this.freezeCharges = freezeCharges;
    }

    public void setOcsTriggerEvent(String ocsTriggerEvent) {
        this.ocsTriggerEvent = ocsTriggerEvent;
    }

    public void setAlternatePhoneNumber(String alternatePhoneNumber) {
        this.alternatePhoneNumber = alternatePhoneNumber;
    }

    public void setSponsorMsisdn(String sponsorMsisdn) {
        this.sponsorMsisdn = sponsorMsisdn;
    }

    public void setBeneficiary(String beneficiary) {
        this.beneficiary = beneficiary;
    }

    public void setQuota(String quota) {
        this.quota = quota;
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }

    public void setBeneficiaries(List<Beneficiaries> beneficiaries) {
        this.beneficiaries = beneficiaries;
    }

    public void setAdjustmentAmount(String adjustmentAmount) {
        this.adjustmentAmount = adjustmentAmount;
    }

    public void setRegistrationStatus(String registrationStatus) {
        this.registrationStatus = registrationStatus;
    }

    public void setPaymentChannel(String paymentChannel) {
        this.paymentChannel = paymentChannel;
    }

    public void setOobFlag(String oobFlag) {
        this.oobFlag = oobFlag;
    }

    public void setMpesaAllowed(String mpesaAllowed) {
        this.mpesaAllowed = mpesaAllowed;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

    public void setIdentifierType(String identifierType) {
        this.identifierType = identifierType;
    }

    public void setStampDutyCharges(String stampDutyCharges) {
        this.stampDutyCharges = stampDutyCharges;
    }

    public void setUpcChargeId(String upcChargeId) {
        this.upcChargeId = upcChargeId;
    }

    public void setBeneficiaryMsisdn(String beneficiaryMsisdn) {
        this.beneficiaryMsisdn = beneficiaryMsisdn;
    }

    public void setExternalTransactionId(String externalTransactionId) {
        this.externalTransactionId = externalTransactionId;
    }

    public void setAirtime(String airtime) {
        this.airtime = airtime;
    }

    public void setPurchasedTime(String purchasedTime) {
        this.purchasedTime = purchasedTime;
    }

    public void setServiceIds(List<ServiceIds> serviceIds) {
        this.serviceIds = serviceIds;
    }

    public void setNotificationAllowedForPrimaryNumber(String notificationAllowedForPrimaryNumber) {
        this.notificationAllowedForPrimaryNumber = notificationAllowedForPrimaryNumber;
    }

    public void setInitiatorPrimaryNumber(String initiatorPrimaryNumber) {
        this.initiatorPrimaryNumber = initiatorPrimaryNumber;
    }

    public void setContactMedium(List<ContactMedium> contactMedium) {
        this.contactMedium = contactMedium;
    }

    public void setCustomData(List<BasicInfo> customData) {
        this.customData = customData;
    }

    public void setServiceGroups(List<ServiceGroups> serviceGroups) {
        this.serviceGroups = serviceGroups;
    }

    public void setBlackListSenderName(String blackListSenderName) {
        this.blackListSenderName = blackListSenderName;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public void setBlackListType(String blackListType) {
        this.blackListType = blackListType;
    }

    public void setBlackListValue(String blackListValue) {
        this.blackListValue = blackListValue;
    }

    public void setSubscriptionLevel(String subscriptionLevel) {
        this.subscriptionLevel = subscriptionLevel;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public void setPortOut(String portOut) {
        this.portOut = portOut;
    }

    public void setPlanName(String planName) {
        this.planName = planName;
    }

    public void setTotalQuota(String totalQuota) {
        this.totalQuota = totalQuota;
    }

    public void setOfferId(String offerId) {
        this.offerId = offerId;
    }

    public void setCampaignType(String campaignType) {
        this.campaignType = campaignType;
    }

    public void setValidityDays(String validityDays) {
        this.validityDays = validityDays;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public String toString() {
        return "ServiceManagement(serviceId=" + this.getServiceId() + ", currentImsi=" + this.getCurrentImsi() + ", newImsi=" + this.getNewImsi() + ", currentIccid=" + this.getCurrentIccid() + ", newIccid=" + this.getNewIccid() + ", characteristics=" + this.getCharacteristics() + ", subscriptions=" + this.getSubscriptions() + ", destinationConnectionType=" + this.getDestinationConnectionType() + ", osCreditBalTransfer=" + this.getOsCreditBalTransfer() + ", depositTransfer=" + this.getDepositTransfer() + ", chargeFromFlag=" + this.getChargeFromFlag() + ", duplicatePlanDetails=" + this.getDuplicatePlanDetails() + ", creditLimit=" + this.getCreditLimit() + ", creditClass=" + this.getCreditClass() + ", languageId=" + this.getLanguageId() + ", oldCart=" + this.getOldCart() + ", newCart=" + this.getNewCart() + ", adjustment=" + this.getAdjustment() + ", validity=" + this.getValidity() + ", reason=" + this.getReason() + ", hlrServices=" + this.getHlrServices() + ", basicInfo=" + this.getBasicInfo() + ", serviceSeqId=" + this.getServiceSeqId() + ", deviceId=" + this.getDeviceId() + ", status=" + this.getStatus() + ", destinationProfileId=" + this.getDestinationProfileId() + ", destinationAccountId=" + this.getDestinationAccountId() + ", destinationServiceName=" + this.getDestinationServiceName() + ", currentState=" + this.getCurrentState() + ", newState=" + this.getNewState() + ", reasonCode=" + this.getReasonCode() + ", reasonDesc=" + this.getReasonDesc() + ", bucketDetails=" + this.getBucketDetails() + ", creditLimitInfo=" + this.getCreditLimitInfo() + ", safeCustody=" + this.getSafeCustody() + ", deposit=" + this.getDeposit() + ", contract=" + this.getContract() + ", creditLimitUpdateReqd=" + this.getCreditLimitUpdateReqd() + ", depositReqd=" + this.getDepositReqd() + ", primaryNumber=" + this.getPrimaryNumber() + ", redemptionEnabled=" + this.getRedemptionEnabled() + ", autoEnrollment=" + this.getAutoEnrollment() + ", mpesaUniqueId=" + this.getMpesaUniqueId() + ", freezeDuration=" + this.getFreezeDuration() + ", freezeCharges=" + this.getFreezeCharges() + ", ocsTriggerEvent=" + this.getOcsTriggerEvent() + ", alternatePhoneNumber=" + this.getAlternatePhoneNumber() + ", sponsorMsisdn=" + this.getSponsorMsisdn() + ", beneficiary=" + this.getBeneficiary() + ", quota=" + this.getQuota() + ", groupId=" + this.getGroupId() + ", beneficiaries=" + this.getBeneficiaries() + ", adjustmentAmount=" + this.getAdjustmentAmount() + ", registrationStatus=" + this.getRegistrationStatus() + ", paymentChannel=" + this.getPaymentChannel() + ", oobFlag=" + this.getOobFlag() + ", mpesaAllowed=" + this.getMpesaAllowed() + ", identifier=" + this.getIdentifier() + ", identifierType=" + this.getIdentifierType() + ", stampDutyCharges=" + this.getStampDutyCharges() + ", upcChargeId=" + this.getUpcChargeId() + ", beneficiaryMsisdn=" + this.getBeneficiaryMsisdn() + ", externalTransactionId=" + this.getExternalTransactionId() + ", airtime=" + this.getAirtime() + ", purchasedTime=" + this.getPurchasedTime() + ", serviceIds=" + this.getServiceIds() + ", notificationAllowedForPrimaryNumber=" + this.getNotificationAllowedForPrimaryNumber() + ", initiatorPrimaryNumber=" + this.getInitiatorPrimaryNumber() + ", contactMedium=" + this.getContactMedium() + ", customData=" + this.getCustomData() + ", serviceGroups=" + this.getServiceGroups() + ", blackListSenderName=" + this.getBlackListSenderName() + ", action=" + this.getAction() + ", blackListType=" + this.getBlackListType() + ", blackListValue=" + this.getBlackListValue() + ", subscriptionLevel=" + this.getSubscriptionLevel() + ", accountId=" + this.getAccountId() + ", portOut=" + this.getPortOut() + ", planName=" + this.getPlanName() + ", totalQuota=" + this.getTotalQuota() + ", offerId=" + this.getOfferId() + ", campaignType=" + this.getCampaignType() + ", validityDays=" + this.getValidityDays() + ", comments=" + this.getComments() + ")";
    }
}

