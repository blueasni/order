/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 *  io.swagger.annotations.ApiModelProperty
 */
package in.co.sixdee.bss.om.model.dto.order;

import in.co.sixdee.bss.om.model.dto.order.Characteristic;
import in.co.sixdee.bss.om.model.dto.order.ContactMedium;
import in.co.sixdee.bss.om.model.dto.order.Contract;
import in.co.sixdee.bss.om.model.dto.order.Deposit;
import in.co.sixdee.bss.om.model.dto.order.OrderCharges;
import in.co.sixdee.bss.om.model.dto.order.ShortCode;
import in.co.sixdee.bss.om.model.dto.order.Subscription;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;
import java.util.List;

@ApiModel(description="BillingService reference. A BillingService is a detailed description of a billable service")
public class Service
implements Serializable {
    private static final long serialVersionUID = 8684231514240562520L;
    @ApiModelProperty(required=true, value="Unique identifier of the service")
    private String serviceId;
    private String primaryNumber;
    private String id;
    private String languageId;
    private String subOrderId;
    private String isSimPaired;
    @ApiModelProperty(value="Reference of the service")
    private String href;
    @ApiModelProperty(value="Name of the service")
    private String name;
    @ApiModelProperty(value="Status of the service")
    private String status;
    @ApiModelProperty(value="Type of the service")
    private String serviceType;
    @ApiModelProperty(value="Connection type of the service")
    private String connectionType;
    @ApiModelProperty(value="")
    private List<ContactMedium> contactMedium;
    @ApiModelProperty(value="")
    private List<Deposit> deposit;
    @ApiModelProperty(value="")
    private List<Subscription> subscriptions;
    @ApiModelProperty(value="")
    private List<Characteristic> characteristics;
    private Contract contract;
    private String ocsDeliveryChannel;
    @ApiModelProperty(value="Connection type of the service")
    private String chargingPattern;
    private String networkServiceId;
    private String serviceSeqId;
    private String creditLimit;
    private String creditClass;
    private String meName;
    private String accountId;
    private String itemizedRequired;
    private String redemptionEnabled;
    private String transferEnabled;
    private String autoEnrollment;
    private String serviceUsrClassificationID;
    private String groupId;
    private String mpesaAllowed;
    private String msisdnCategoryId;
    private String msisdnCategory;
    private String serviceAccessTechnology;
    private String serviceOffering;
    private String serviceOfferingID;
    private String serviceOfferingDesc;
    private List<OrderCharges> orderCharges;
    private String existingPrimaryNumber;
    private String existingPrimaryNumberLangId;
    private String notificationAllowedForPrimaryNumber;
    private String chargingMethod;
    private String shortCodeIdentification;
    private String bulkSMSMode;
    private List<ShortCode> shortCodes;
    private String aggregator;
    private String amount;
    private String marketingDescription;
    private boolean depositReqd;
    private String depositTransfer;
    private String osCreditBalTransfer;
    private boolean creditLimitUpdateReqd;
    private String offeringSubGroupID;
    private String offeringSubGroupDesc;

    public String toString() {
        return "Service(serviceId=" + this.getServiceId() + ", primaryNumber=" + this.getPrimaryNumber() + ", id=" + this.getId() + ", languageId=" + this.getLanguageId() + ", subOrderId=" + this.getSubOrderId() + ", isSimPaired=" + this.getIsSimPaired() + ", href=" + this.getHref() + ", name=" + this.getName() + ", status=" + this.getStatus() + ", serviceType=" + this.getServiceType() + ", connectionType=" + this.getConnectionType() + ", contactMedium=" + this.getContactMedium() + ", deposit=" + this.getDeposit() + ", subscriptions=" + this.getSubscriptions() + ", characteristics=" + this.getCharacteristics() + ", contract=" + this.getContract() + ", ocsDeliveryChannel=" + this.getOcsDeliveryChannel() + ", chargingPattern=" + this.getChargingPattern() + ", networkServiceId=" + this.getNetworkServiceId() + ", serviceSeqId=" + this.getServiceSeqId() + ", creditLimit=" + this.getCreditLimit() + ", creditClass=" + this.getCreditClass() + ", meName=" + this.getMeName() + ", accountId=" + this.getAccountId() + ", itemizedRequired=" + this.getItemizedRequired() + ", redemptionEnabled=" + this.getRedemptionEnabled() + ", transferEnabled=" + this.getTransferEnabled() + ", autoEnrollment=" + this.getAutoEnrollment() + ", serviceUsrClassificationID=" + this.getServiceUsrClassificationID() + ", groupId=" + this.getGroupId() + ", mpesaAllowed=" + this.getMpesaAllowed() + ", msisdnCategoryId=" + this.getMsisdnCategoryId() + ", msisdnCategory=" + this.getMsisdnCategory() + ", serviceAccessTechnology=" + this.getServiceAccessTechnology() + ", serviceOffering=" + this.getServiceOffering() + ", serviceOfferingID=" + this.getServiceOfferingID() + ", serviceOfferingDesc=" + this.getServiceOfferingDesc() + ", orderCharges=" + this.getOrderCharges() + ", existingPrimaryNumber=" + this.getExistingPrimaryNumber() + ", existingPrimaryNumberLangId=" + this.getExistingPrimaryNumberLangId() + ", notificationAllowedForPrimaryNumber=" + this.getNotificationAllowedForPrimaryNumber() + ", chargingMethod=" + this.getChargingMethod() + ", shortCodeIdentification=" + this.getShortCodeIdentification() + ", bulkSMSMode=" + this.getBulkSMSMode() + ", shortCodes=" + this.getShortCodes() + ", aggregator=" + this.getAggregator() + ", amount=" + this.getAmount() + ", marketingDescription=" + this.getMarketingDescription() + ", depositReqd=" + this.isDepositReqd() + ", depositTransfer=" + this.getDepositTransfer() + ", osCreditBalTransfer=" + this.getOsCreditBalTransfer() + ", creditLimitUpdateReqd=" + this.isCreditLimitUpdateReqd() + ", offeringSubGroupID=" + this.getOfferingSubGroupID() + ", offeringSubGroupDesc=" + this.getOfferingSubGroupDesc() + ")";
    }

    public String getServiceId() {
        return this.serviceId;
    }

    public String getPrimaryNumber() {
        return this.primaryNumber;
    }

    public String getId() {
        return this.id;
    }

    public String getLanguageId() {
        return this.languageId;
    }

    public String getSubOrderId() {
        return this.subOrderId;
    }

    public String getIsSimPaired() {
        return this.isSimPaired;
    }

    public String getHref() {
        return this.href;
    }

    public String getName() {
        return this.name;
    }

    public String getStatus() {
        return this.status;
    }

    public String getServiceType() {
        return this.serviceType;
    }

    public String getConnectionType() {
        return this.connectionType;
    }

    public List<ContactMedium> getContactMedium() {
        return this.contactMedium;
    }

    public List<Deposit> getDeposit() {
        return this.deposit;
    }

    public List<Subscription> getSubscriptions() {
        return this.subscriptions;
    }

    public List<Characteristic> getCharacteristics() {
        return this.characteristics;
    }

    public Contract getContract() {
        return this.contract;
    }

    public String getOcsDeliveryChannel() {
        return this.ocsDeliveryChannel;
    }

    public String getChargingPattern() {
        return this.chargingPattern;
    }

    public String getNetworkServiceId() {
        return this.networkServiceId;
    }

    public String getServiceSeqId() {
        return this.serviceSeqId;
    }

    public String getCreditLimit() {
        return this.creditLimit;
    }

    public String getCreditClass() {
        return this.creditClass;
    }

    public String getMeName() {
        return this.meName;
    }

    public String getAccountId() {
        return this.accountId;
    }

    public String getItemizedRequired() {
        return this.itemizedRequired;
    }

    public String getRedemptionEnabled() {
        return this.redemptionEnabled;
    }

    public String getTransferEnabled() {
        return this.transferEnabled;
    }

    public String getAutoEnrollment() {
        return this.autoEnrollment;
    }

    public String getServiceUsrClassificationID() {
        return this.serviceUsrClassificationID;
    }

    public String getGroupId() {
        return this.groupId;
    }

    public String getMpesaAllowed() {
        return this.mpesaAllowed;
    }

    public String getMsisdnCategoryId() {
        return this.msisdnCategoryId;
    }

    public String getMsisdnCategory() {
        return this.msisdnCategory;
    }

    public String getServiceAccessTechnology() {
        return this.serviceAccessTechnology;
    }

    public String getServiceOffering() {
        return this.serviceOffering;
    }

    public String getServiceOfferingID() {
        return this.serviceOfferingID;
    }

    public String getServiceOfferingDesc() {
        return this.serviceOfferingDesc;
    }

    public List<OrderCharges> getOrderCharges() {
        return this.orderCharges;
    }

    public String getExistingPrimaryNumber() {
        return this.existingPrimaryNumber;
    }

    public String getExistingPrimaryNumberLangId() {
        return this.existingPrimaryNumberLangId;
    }

    public String getNotificationAllowedForPrimaryNumber() {
        return this.notificationAllowedForPrimaryNumber;
    }

    public String getChargingMethod() {
        return this.chargingMethod;
    }

    public String getShortCodeIdentification() {
        return this.shortCodeIdentification;
    }

    public String getBulkSMSMode() {
        return this.bulkSMSMode;
    }

    public List<ShortCode> getShortCodes() {
        return this.shortCodes;
    }

    public String getAggregator() {
        return this.aggregator;
    }

    public String getAmount() {
        return this.amount;
    }

    public String getMarketingDescription() {
        return this.marketingDescription;
    }

    public boolean isDepositReqd() {
        return this.depositReqd;
    }

    public String getDepositTransfer() {
        return this.depositTransfer;
    }

    public String getOsCreditBalTransfer() {
        return this.osCreditBalTransfer;
    }

    public boolean isCreditLimitUpdateReqd() {
        return this.creditLimitUpdateReqd;
    }

    public String getOfferingSubGroupID() {
        return this.offeringSubGroupID;
    }

    public String getOfferingSubGroupDesc() {
        return this.offeringSubGroupDesc;
    }

    public void setServiceId(String serviceId) {
        this.serviceId = serviceId;
    }

    public void setPrimaryNumber(String primaryNumber) {
        this.primaryNumber = primaryNumber;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setLanguageId(String languageId) {
        this.languageId = languageId;
    }

    public void setSubOrderId(String subOrderId) {
        this.subOrderId = subOrderId;
    }

    public void setIsSimPaired(String isSimPaired) {
        this.isSimPaired = isSimPaired;
    }

    public void setHref(String href) {
        this.href = href;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public void setConnectionType(String connectionType) {
        this.connectionType = connectionType;
    }

    public void setContactMedium(List<ContactMedium> contactMedium) {
        this.contactMedium = contactMedium;
    }

    public void setDeposit(List<Deposit> deposit) {
        this.deposit = deposit;
    }

    public void setSubscriptions(List<Subscription> subscriptions) {
        this.subscriptions = subscriptions;
    }

    public void setCharacteristics(List<Characteristic> characteristics) {
        this.characteristics = characteristics;
    }

    public void setContract(Contract contract) {
        this.contract = contract;
    }

    public void setOcsDeliveryChannel(String ocsDeliveryChannel) {
        this.ocsDeliveryChannel = ocsDeliveryChannel;
    }

    public void setChargingPattern(String chargingPattern) {
        this.chargingPattern = chargingPattern;
    }

    public void setNetworkServiceId(String networkServiceId) {
        this.networkServiceId = networkServiceId;
    }

    public void setServiceSeqId(String serviceSeqId) {
        this.serviceSeqId = serviceSeqId;
    }

    public void setCreditLimit(String creditLimit) {
        this.creditLimit = creditLimit;
    }

    public void setCreditClass(String creditClass) {
        this.creditClass = creditClass;
    }

    public void setMeName(String meName) {
        this.meName = meName;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public void setItemizedRequired(String itemizedRequired) {
        this.itemizedRequired = itemizedRequired;
    }

    public void setRedemptionEnabled(String redemptionEnabled) {
        this.redemptionEnabled = redemptionEnabled;
    }

    public void setTransferEnabled(String transferEnabled) {
        this.transferEnabled = transferEnabled;
    }

    public void setAutoEnrollment(String autoEnrollment) {
        this.autoEnrollment = autoEnrollment;
    }

    public void setServiceUsrClassificationID(String serviceUsrClassificationID) {
        this.serviceUsrClassificationID = serviceUsrClassificationID;
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }

    public void setMpesaAllowed(String mpesaAllowed) {
        this.mpesaAllowed = mpesaAllowed;
    }

    public void setMsisdnCategoryId(String msisdnCategoryId) {
        this.msisdnCategoryId = msisdnCategoryId;
    }

    public void setMsisdnCategory(String msisdnCategory) {
        this.msisdnCategory = msisdnCategory;
    }

    public void setServiceAccessTechnology(String serviceAccessTechnology) {
        this.serviceAccessTechnology = serviceAccessTechnology;
    }

    public void setServiceOffering(String serviceOffering) {
        this.serviceOffering = serviceOffering;
    }

    public void setServiceOfferingID(String serviceOfferingID) {
        this.serviceOfferingID = serviceOfferingID;
    }

    public void setServiceOfferingDesc(String serviceOfferingDesc) {
        this.serviceOfferingDesc = serviceOfferingDesc;
    }

    public void setOrderCharges(List<OrderCharges> orderCharges) {
        this.orderCharges = orderCharges;
    }

    public void setExistingPrimaryNumber(String existingPrimaryNumber) {
        this.existingPrimaryNumber = existingPrimaryNumber;
    }

    public void setExistingPrimaryNumberLangId(String existingPrimaryNumberLangId) {
        this.existingPrimaryNumberLangId = existingPrimaryNumberLangId;
    }

    public void setNotificationAllowedForPrimaryNumber(String notificationAllowedForPrimaryNumber) {
        this.notificationAllowedForPrimaryNumber = notificationAllowedForPrimaryNumber;
    }

    public void setChargingMethod(String chargingMethod) {
        this.chargingMethod = chargingMethod;
    }

    public void setShortCodeIdentification(String shortCodeIdentification) {
        this.shortCodeIdentification = shortCodeIdentification;
    }

    public void setBulkSMSMode(String bulkSMSMode) {
        this.bulkSMSMode = bulkSMSMode;
    }

    public void setShortCodes(List<ShortCode> shortCodes) {
        this.shortCodes = shortCodes;
    }

    public void setAggregator(String aggregator) {
        this.aggregator = aggregator;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public void setMarketingDescription(String marketingDescription) {
        this.marketingDescription = marketingDescription;
    }

    public void setDepositReqd(boolean depositReqd) {
        this.depositReqd = depositReqd;
    }

    public void setDepositTransfer(String depositTransfer) {
        this.depositTransfer = depositTransfer;
    }

    public void setOsCreditBalTransfer(String osCreditBalTransfer) {
        this.osCreditBalTransfer = osCreditBalTransfer;
    }

    public void setCreditLimitUpdateReqd(boolean creditLimitUpdateReqd) {
        this.creditLimitUpdateReqd = creditLimitUpdateReqd;
    }

    public void setOfferingSubGroupID(String offeringSubGroupID) {
        this.offeringSubGroupID = offeringSubGroupID;
    }

    public void setOfferingSubGroupDesc(String offeringSubGroupDesc) {
        this.offeringSubGroupDesc = offeringSubGroupDesc;
    }
}

