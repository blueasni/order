/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 *  io.swagger.annotations.ApiModelProperty
 */
package in.co.sixdee.bss.om.model.dto.order;

import in.co.sixdee.bss.om.model.dto.order.Contact;
import in.co.sixdee.bss.om.model.dto.order.ContactMedium;
import in.co.sixdee.bss.om.model.dto.order.Deposit;
import in.co.sixdee.bss.om.model.dto.order.ServiceGroups;
import in.co.sixdee.bss.om.model.dto.order.Subscription;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;
import java.util.List;

@ApiModel(description="BillingAccount reference. A BillingAccount is a detailed description of a bill structure.")
public class BillingAccount
implements Serializable {
    private static final long serialVersionUID = 1L;
    @ApiModelProperty(required=true, value="Unique identifier of the billing account")
    private String id;
    @ApiModelProperty(value="Reference of the billing account")
    private String href;
    @ApiModelProperty(value="Name of the billing account")
    private String name;
    @ApiModelProperty(value="bill cycle id")
    private String billcycleId;
    @ApiModelProperty(value="billing on hold")
    private String billingOnHold;
    @ApiModelProperty(value="charging pattern")
    private String chargingPattern;
    @ApiModelProperty(value="")
    private String dispatchMode;
    @ApiModelProperty(value="")
    private String dunningExclusion;
    @ApiModelProperty(value="")
    private String entityId;
    @ApiModelProperty(value="")
    private String itemizedBillRequired;
    @ApiModelProperty(value="")
    private String excelFileFlag;
    @ApiModelProperty(value="")
    private String languageId;
    @ApiModelProperty(value="")
    private String notificationAllowed;
    @ApiModelProperty(value="")
    private String remarks;
    @ApiModelProperty(value="")
    private String riskcategoryId;
    @ApiModelProperty(value="")
    private String status;
    @ApiModelProperty(value="")
    private String taxCode;
    @ApiModelProperty(value="")
    private String taxExemptionCode;
    @ApiModelProperty(value="")
    private String title;
    @ApiModelProperty(value="")
    private String unicodeName;
    @ApiModelProperty(value="")
    private List<ContactMedium> contactMedium;
    @ApiModelProperty
    private List<ServiceGroups> serviceGroups;
    @ApiModelProperty(value="")
    private String createDate;
    @ApiModelProperty(value="")
    private String createUser;
    @ApiModelProperty(value="")
    private String accountType;
    @ApiModelProperty(value="")
    private String accountId;
    @ApiModelProperty(value="")
    private String profileId;
    @ApiModelProperty(value="")
    private List<Contact> contacts;
    @ApiModelProperty(value="")
    private String billingRegion;
    @ApiModelProperty(value="")
    private String preferredCurrency;
    @ApiModelProperty(value="")
    private String smsNumbers;
    @ApiModelProperty(value="")
    private String contactEmailId;
    @ApiModelProperty(value="")
    private String creditClass;
    @ApiModelProperty(value="")
    private String creditLimit;
    @ApiModelProperty(value="")
    private String majorSicCode;
    @ApiModelProperty(value="")
    private String sicCode;
    @ApiModelProperty(value="")
    private String dunningId;
    @ApiModelProperty(value="")
    private String autoDebit;
    @ApiModelProperty(value="")
    private String bankAccountNo;
    @ApiModelProperty(value="")
    private String bankID;
    @ApiModelProperty(value="")
    private String bankAccountName;
    @ApiModelProperty(value="")
    private String bankAccountType;
    @ApiModelProperty(value="")
    private String branchName;
    @ApiModelProperty(value="")
    private String smsNotificationAllowed;
    @ApiModelProperty(value="")
    private String emailNotificationAllowed;
    @ApiModelProperty(value="")
    private String keyAccountManager;
    @ApiModelProperty(value="")
    private String taxApplicable;
    @ApiModelProperty(value="")
    private String taxPlanGroup;
    @ApiModelProperty(value="")
    private String bankCode;
    @ApiModelProperty(value="")
    private String bankName;
    @ApiModelProperty(value="")
    private String branchCode;
    @ApiModelProperty(value="")
    private String creditManager;
    private PODetails poDetails;
    @ApiModelProperty(value="")
    private String exciseDutyApplicable;
    @ApiModelProperty(value="")
    private String exciseDutyPlanGroup;
    private String networkType;
    private String apnName;
    private List<Subscription> subscriptions;
    @ApiModelProperty(value="")
    private Deposit deposit;

    public String toString() {
        return "BillingAccount(id=" + this.getId() + ", href=" + this.getHref() + ", name=" + this.getName() + ", billcycleId=" + this.getBillcycleId() + ", billingOnHold=" + this.getBillingOnHold() + ", chargingPattern=" + this.getChargingPattern() + ", dispatchMode=" + this.getDispatchMode() + ", dunningExclusion=" + this.getDunningExclusion() + ", entityId=" + this.getEntityId() + ", itemizedBillRequired=" + this.getItemizedBillRequired() + ", excelFileFlag=" + this.getExcelFileFlag() + ", languageId=" + this.getLanguageId() + ", notificationAllowed=" + this.getNotificationAllowed() + ", remarks=" + this.getRemarks() + ", riskcategoryId=" + this.getRiskcategoryId() + ", status=" + this.getStatus() + ", taxCode=" + this.getTaxCode() + ", taxExemptionCode=" + this.getTaxExemptionCode() + ", title=" + this.getTitle() + ", unicodeName=" + this.getUnicodeName() + ", contactMedium=" + this.getContactMedium() + ", serviceGroups=" + this.getServiceGroups() + ", createDate=" + this.getCreateDate() + ", createUser=" + this.getCreateUser() + ", accountType=" + this.getAccountType() + ", accountId=" + this.getAccountId() + ", profileId=" + this.getProfileId() + ", contacts=" + this.getContacts() + ", billingRegion=" + this.getBillingRegion() + ", preferredCurrency=" + this.getPreferredCurrency() + ", smsNumbers=" + this.getSmsNumbers() + ", contactEmailId=" + this.getContactEmailId() + ", creditClass=" + this.getCreditClass() + ", creditLimit=" + this.getCreditLimit() + ", majorSicCode=" + this.getMajorSicCode() + ", sicCode=" + this.getSicCode() + ", dunningId=" + this.getDunningId() + ", autoDebit=" + this.getAutoDebit() + ", bankAccountNo=" + this.getBankAccountNo() + ", bankID=" + this.getBankID() + ", bankAccountName=" + this.getBankAccountName() + ", bankAccountType=" + this.getBankAccountType() + ", branchName=" + this.getBranchName() + ", smsNotificationAllowed=" + this.getSmsNotificationAllowed() + ", emailNotificationAllowed=" + this.getEmailNotificationAllowed() + ", keyAccountManager=" + this.getKeyAccountManager() + ", taxApplicable=" + this.getTaxApplicable() + ", taxPlanGroup=" + this.getTaxPlanGroup() + ", bankCode=" + this.getBankCode() + ", bankName=" + this.getBankName() + ", branchCode=" + this.getBranchCode() + ", creditManager=" + this.getCreditManager() + ", poDetails=" + this.getPoDetails() + ", exciseDutyApplicable=" + this.getExciseDutyApplicable() + ", exciseDutyPlanGroup=" + this.getExciseDutyPlanGroup() + ", networkType=" + this.getNetworkType() + ", apnName=" + this.getApnName() + ", subscriptions=" + this.getSubscriptions() + ", deposit=" + this.getDeposit() + ")";
    }

    public String getId() {
        return this.id;
    }

    public String getHref() {
        return this.href;
    }

    public String getName() {
        return this.name;
    }

    public String getBillcycleId() {
        return this.billcycleId;
    }

    public String getBillingOnHold() {
        return this.billingOnHold;
    }

    public String getChargingPattern() {
        return this.chargingPattern;
    }

    public String getDispatchMode() {
        return this.dispatchMode;
    }

    public String getDunningExclusion() {
        return this.dunningExclusion;
    }

    public String getEntityId() {
        return this.entityId;
    }

    public String getItemizedBillRequired() {
        return this.itemizedBillRequired;
    }

    public String getExcelFileFlag() {
        return this.excelFileFlag;
    }

    public String getLanguageId() {
        return this.languageId;
    }

    public String getNotificationAllowed() {
        return this.notificationAllowed;
    }

    public String getRemarks() {
        return this.remarks;
    }

    public String getRiskcategoryId() {
        return this.riskcategoryId;
    }

    public String getStatus() {
        return this.status;
    }

    public String getTaxCode() {
        return this.taxCode;
    }

    public String getTaxExemptionCode() {
        return this.taxExemptionCode;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUnicodeName() {
        return this.unicodeName;
    }

    public List<ContactMedium> getContactMedium() {
        return this.contactMedium;
    }

    public List<ServiceGroups> getServiceGroups() {
        return this.serviceGroups;
    }

    public String getCreateDate() {
        return this.createDate;
    }

    public String getCreateUser() {
        return this.createUser;
    }

    public String getAccountType() {
        return this.accountType;
    }

    public String getAccountId() {
        return this.accountId;
    }

    public String getProfileId() {
        return this.profileId;
    }

    public List<Contact> getContacts() {
        return this.contacts;
    }

    public String getBillingRegion() {
        return this.billingRegion;
    }

    public String getPreferredCurrency() {
        return this.preferredCurrency;
    }

    public String getSmsNumbers() {
        return this.smsNumbers;
    }

    public String getContactEmailId() {
        return this.contactEmailId;
    }

    public String getCreditClass() {
        return this.creditClass;
    }

    public String getCreditLimit() {
        return this.creditLimit;
    }

    public String getMajorSicCode() {
        return this.majorSicCode;
    }

    public String getSicCode() {
        return this.sicCode;
    }

    public String getDunningId() {
        return this.dunningId;
    }

    public String getAutoDebit() {
        return this.autoDebit;
    }

    public String getBankAccountNo() {
        return this.bankAccountNo;
    }

    public String getBankID() {
        return this.bankID;
    }

    public String getBankAccountName() {
        return this.bankAccountName;
    }

    public String getBankAccountType() {
        return this.bankAccountType;
    }

    public String getBranchName() {
        return this.branchName;
    }

    public String getSmsNotificationAllowed() {
        return this.smsNotificationAllowed;
    }

    public String getEmailNotificationAllowed() {
        return this.emailNotificationAllowed;
    }

    public String getKeyAccountManager() {
        return this.keyAccountManager;
    }

    public String getTaxApplicable() {
        return this.taxApplicable;
    }

    public String getTaxPlanGroup() {
        return this.taxPlanGroup;
    }

    public String getBankCode() {
        return this.bankCode;
    }

    public String getBankName() {
        return this.bankName;
    }

    public String getBranchCode() {
        return this.branchCode;
    }

    public String getCreditManager() {
        return this.creditManager;
    }

    public PODetails getPoDetails() {
        return this.poDetails;
    }

    public String getExciseDutyApplicable() {
        return this.exciseDutyApplicable;
    }

    public String getExciseDutyPlanGroup() {
        return this.exciseDutyPlanGroup;
    }

    public String getNetworkType() {
        return this.networkType;
    }

    public String getApnName() {
        return this.apnName;
    }

    public List<Subscription> getSubscriptions() {
        return this.subscriptions;
    }

    public Deposit getDeposit() {
        return this.deposit;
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

    public void setBillcycleId(String billcycleId) {
        this.billcycleId = billcycleId;
    }

    public void setBillingOnHold(String billingOnHold) {
        this.billingOnHold = billingOnHold;
    }

    public void setChargingPattern(String chargingPattern) {
        this.chargingPattern = chargingPattern;
    }

    public void setDispatchMode(String dispatchMode) {
        this.dispatchMode = dispatchMode;
    }

    public void setDunningExclusion(String dunningExclusion) {
        this.dunningExclusion = dunningExclusion;
    }

    public void setEntityId(String entityId) {
        this.entityId = entityId;
    }

    public void setItemizedBillRequired(String itemizedBillRequired) {
        this.itemizedBillRequired = itemizedBillRequired;
    }

    public void setExcelFileFlag(String excelFileFlag) {
        this.excelFileFlag = excelFileFlag;
    }

    public void setLanguageId(String languageId) {
        this.languageId = languageId;
    }

    public void setNotificationAllowed(String notificationAllowed) {
        this.notificationAllowed = notificationAllowed;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public void setRiskcategoryId(String riskcategoryId) {
        this.riskcategoryId = riskcategoryId;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setTaxCode(String taxCode) {
        this.taxCode = taxCode;
    }

    public void setTaxExemptionCode(String taxExemptionCode) {
        this.taxExemptionCode = taxExemptionCode;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setUnicodeName(String unicodeName) {
        this.unicodeName = unicodeName;
    }

    public void setContactMedium(List<ContactMedium> contactMedium) {
        this.contactMedium = contactMedium;
    }

    public void setServiceGroups(List<ServiceGroups> serviceGroups) {
        this.serviceGroups = serviceGroups;
    }

    public void setCreateDate(String createDate) {
        this.createDate = createDate;
    }

    public void setCreateUser(String createUser) {
        this.createUser = createUser;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public void setProfileId(String profileId) {
        this.profileId = profileId;
    }

    public void setContacts(List<Contact> contacts) {
        this.contacts = contacts;
    }

    public void setBillingRegion(String billingRegion) {
        this.billingRegion = billingRegion;
    }

    public void setPreferredCurrency(String preferredCurrency) {
        this.preferredCurrency = preferredCurrency;
    }

    public void setSmsNumbers(String smsNumbers) {
        this.smsNumbers = smsNumbers;
    }

    public void setContactEmailId(String contactEmailId) {
        this.contactEmailId = contactEmailId;
    }

    public void setCreditClass(String creditClass) {
        this.creditClass = creditClass;
    }

    public void setCreditLimit(String creditLimit) {
        this.creditLimit = creditLimit;
    }

    public void setMajorSicCode(String majorSicCode) {
        this.majorSicCode = majorSicCode;
    }

    public void setSicCode(String sicCode) {
        this.sicCode = sicCode;
    }

    public void setDunningId(String dunningId) {
        this.dunningId = dunningId;
    }

    public void setAutoDebit(String autoDebit) {
        this.autoDebit = autoDebit;
    }

    public void setBankAccountNo(String bankAccountNo) {
        this.bankAccountNo = bankAccountNo;
    }

    public void setBankID(String bankID) {
        this.bankID = bankID;
    }

    public void setBankAccountName(String bankAccountName) {
        this.bankAccountName = bankAccountName;
    }

    public void setBankAccountType(String bankAccountType) {
        this.bankAccountType = bankAccountType;
    }

    public void setBranchName(String branchName) {
        this.branchName = branchName;
    }

    public void setSmsNotificationAllowed(String smsNotificationAllowed) {
        this.smsNotificationAllowed = smsNotificationAllowed;
    }

    public void setEmailNotificationAllowed(String emailNotificationAllowed) {
        this.emailNotificationAllowed = emailNotificationAllowed;
    }

    public void setKeyAccountManager(String keyAccountManager) {
        this.keyAccountManager = keyAccountManager;
    }

    public void setTaxApplicable(String taxApplicable) {
        this.taxApplicable = taxApplicable;
    }

    public void setTaxPlanGroup(String taxPlanGroup) {
        this.taxPlanGroup = taxPlanGroup;
    }

    public void setBankCode(String bankCode) {
        this.bankCode = bankCode;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public void setBranchCode(String branchCode) {
        this.branchCode = branchCode;
    }

    public void setCreditManager(String creditManager) {
        this.creditManager = creditManager;
    }

    public void setPoDetails(PODetails poDetails) {
        this.poDetails = poDetails;
    }

    public void setExciseDutyApplicable(String exciseDutyApplicable) {
        this.exciseDutyApplicable = exciseDutyApplicable;
    }

    public void setExciseDutyPlanGroup(String exciseDutyPlanGroup) {
        this.exciseDutyPlanGroup = exciseDutyPlanGroup;
    }

    public void setNetworkType(String networkType) {
        this.networkType = networkType;
    }

    public void setApnName(String apnName) {
        this.apnName = apnName;
    }

    public void setSubscriptions(List<Subscription> subscriptions) {
        this.subscriptions = subscriptions;
    }

    public void setDeposit(Deposit deposit) {
        this.deposit = deposit;
    }

    public class PODetails
    implements Serializable {
        private String poNumber;
        private String poDate;
        private String poType;
        private String poTypeValue;
        private String poAmount;

        public String getPoNumber() {
            return this.poNumber;
        }

        public String getPoDate() {
            return this.poDate;
        }

        public String getPoType() {
            return this.poType;
        }

        public String getPoTypeValue() {
            return this.poTypeValue;
        }

        public String getPoAmount() {
            return this.poAmount;
        }

        public void setPoNumber(String poNumber) {
            this.poNumber = poNumber;
        }

        public void setPoDate(String poDate) {
            this.poDate = poDate;
        }

        public void setPoType(String poType) {
            this.poType = poType;
        }

        public void setPoTypeValue(String poTypeValue) {
            this.poTypeValue = poTypeValue;
        }

        public void setPoAmount(String poAmount) {
            this.poAmount = poAmount;
        }
    }
}

