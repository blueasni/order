/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 *  io.swagger.annotations.ApiModelProperty
 *  javax.validation.constraints.NotNull
 *  javax.validation.constraints.Size
 */
package in.co.sixdee.bss.om.model.dto.order;

import in.co.sixdee.bss.om.model.dto.order.AccountManagement;
import in.co.sixdee.bss.om.model.dto.order.Address;
import in.co.sixdee.bss.om.model.dto.order.Adjustment;
import in.co.sixdee.bss.om.model.dto.order.ApprovalDetails;
import in.co.sixdee.bss.om.model.dto.order.Attachment;
import in.co.sixdee.bss.om.model.dto.order.Authentication;
import in.co.sixdee.bss.om.model.dto.order.BillingAccount;
import in.co.sixdee.bss.om.model.dto.order.Cart;
import in.co.sixdee.bss.om.model.dto.order.CartDiscount;
import in.co.sixdee.bss.om.model.dto.order.Contract;
import in.co.sixdee.bss.om.model.dto.order.CreditRefund;
import in.co.sixdee.bss.om.model.dto.order.Deposit;
import in.co.sixdee.bss.om.model.dto.order.FileDetails;
import in.co.sixdee.bss.om.model.dto.order.Fnf;
import in.co.sixdee.bss.om.model.dto.order.GroupManagement;
import in.co.sixdee.bss.om.model.dto.order.IndividualIdentification;
import in.co.sixdee.bss.om.model.dto.order.LocationInfo;
import in.co.sixdee.bss.om.model.dto.order.LoyaltyManagement;
import in.co.sixdee.bss.om.model.dto.order.OrderCharges;
import in.co.sixdee.bss.om.model.dto.order.OrderItem;
import in.co.sixdee.bss.om.model.dto.order.OrderPayment;
import in.co.sixdee.bss.om.model.dto.order.OrderStateType;
import in.co.sixdee.bss.om.model.dto.order.PaymentPreference;
import in.co.sixdee.bss.om.model.dto.order.ProfileManagement;
import in.co.sixdee.bss.om.model.dto.order.ProfileRef;
import in.co.sixdee.bss.om.model.dto.order.RelatedChannel;
import in.co.sixdee.bss.om.model.dto.order.RelatedParty;
import in.co.sixdee.bss.om.model.dto.order.SaFormDetails;
import in.co.sixdee.bss.om.model.dto.order.ServiceFee;
import in.co.sixdee.bss.om.model.dto.order.ServiceManagement;
import in.co.sixdee.bss.om.model.dto.order.StarterPack;
import in.co.sixdee.bss.om.model.dto.order.Subscription;
import in.co.sixdee.bss.om.model.dto.order.UserDetails;
import in.co.sixdee.bss.om.model.dto.order.Voucher;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;
import java.util.List;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

@ApiModel(description="A Product Order is a type of order which  can  be used to place an order between a customer and a service provider or between a service provider and a partner and vice versa,")
public class Order
implements Serializable {
    private static final long serialVersionUID = 1L;
    @ApiModelProperty(value="ID created on repository side (OM system)")
    private String orderId;
    @ApiModelProperty(value="request Id")
    private String requestId;
    @ApiModelProperty(value="Hyperlink to access the order")
    private String href;
    @ApiModelProperty(value="Date when the order is cancelled. This is used when order is cancelled. ")
    private String cancellationDate;
    @ApiModelProperty(value="Reason why the order is cancelled. This is used when order is cancelled. ")
    private String cancellationReason;
    @ApiModelProperty(value="Used to categorize the order from a business perspective that can be useful for the OM system (e.g. \"enterprise\", \"residential\", ...)")
    private String category;
    @ApiModelProperty(value="Used to identify the type of order")
    private String orderType;
    @ApiModelProperty(value="Date when the order was completed")
    private String completionDate;
    @ApiModelProperty(value="Description of the product order")
    private String description;
    private String saFormId;
    private String shopId;
    @ApiModelProperty(value="Expected delivery date amended by the provider")
    private String expectedCompletionDate;
    @ApiModelProperty(value="ID given by the consumer and only understandable by him (to facilitate his searches afterwards)")
    private String externalId;
    @ApiModelProperty(value="Contact attached to the order to send back information regarding this order")
    private String notificationContact;
    @ApiModelProperty(value="Date when the order was created")
    private String orderDate;
    @ApiModelProperty(value="A way that can be used by consumers to prioritize orders in OM system (from 0 to 4 : 0 is the highest priority, and 4 the lowest)")
    private String priority;
    @ApiModelProperty(value="Requested delivery date from the requestor perspective")
    private String requestedCompletionDate;
    @ApiModelProperty(value="Order fulfillment start date wished by the requestor. This is used when, for any reason, requestor cannot allow seller to begin to operationally begin the fulfillment before a date. ")
    private String requestedStartDate;
    @ApiModelProperty(value="Tracks the lifecycle status of the product order, such as Acknowledged, Rejected, InProgress, Pending and so on.")
    private OrderStateType state;
    @ApiModelProperty(value="")
    private List<RelatedParty> relatedParty;
    @ApiModelProperty(value="")
    private List<RelatedChannel> channel;
    @ApiModelProperty(value="customer profile reference")
    private ProfileRef profile;
    @ApiModelProperty(value="billing account reference")
    private BillingAccount account;
    @ApiModelProperty(required=true, value="")
    @NotNull
    @Size(min=1)
    private @NotNull @Size(min=1) List<OrderItem> orderItem;
    @ApiModelProperty(value="")
    private OrderPayment payment;
    @ApiModelProperty(value="")
    private String sourceNode;
    @ApiModelProperty(value="")
    private ServiceManagement serviceManagement;
    private Voucher voucher;
    private Deposit deposit;
    @ApiModelProperty(value="")
    private AccountManagement accountManagement;
    @ApiModelProperty(value="")
    private ProfileManagement profileManagement;
    @ApiModelProperty(value="")
    private Fnf fnf;
    @ApiModelProperty(value="")
    private IndividualIdentification individualIdentification;
    @ApiModelProperty(value="")
    private Authentication authentication;
    private List<Address> address;
    @ApiModelProperty(value="")
    private IndividualIdentification identification;
    @ApiModelProperty(value="")
    private LoyaltyManagement loyaltyManagement;
    private Cart newBasePlanCart;
    private Cart newAddonCart;
    @ApiModelProperty(value="customer profile reference")
    private ProfileRef customerInfo;
    private StarterPack starterPack;
    private PaymentPreference paymentPreference;
    private BillingAccount contact;
    private FileDetails documentDetails;
    private Adjustment adjustment;
    private ApprovalDetails approvalDetails;
    private List<ServiceFee> serviceFee;
    private CreditRefund creditRefund;
    private List<Subscription> deviceSubscriptions;
    private String auditInfo;
    private GroupManagement groupManagement;
    private String saFormFilePath;
    private String saFormFileName;
    private SaFormDetails saFormDetails;
    private String accountId;
    private List<Attachment> attachments;
    private List<OrderCharges> orderCharges;
    private CartDiscount cartDiscount;
    private String partnerId;
    private String partnerName;
    private String bmcWorkOrderId;
    private String bmcTicketId;
    private String executionMode;
    private UserDetails userDetails;
    private LocationInfo locationInfo;
    private Contract contract;
    private String mpesaPin;
    private String secretKey;
    private String clientAction;

    public String getOrderId() {
        return this.orderId;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public String getHref() {
        return this.href;
    }

    public String getCancellationDate() {
        return this.cancellationDate;
    }

    public String getCancellationReason() {
        return this.cancellationReason;
    }

    public String getCategory() {
        return this.category;
    }

    public String getOrderType() {
        return this.orderType;
    }

    public String getCompletionDate() {
        return this.completionDate;
    }

    public String getDescription() {
        return this.description;
    }

    public String getSaFormId() {
        return this.saFormId;
    }

    public String getShopId() {
        return this.shopId;
    }

    public String getExpectedCompletionDate() {
        return this.expectedCompletionDate;
    }

    public String getExternalId() {
        return this.externalId;
    }

    public String getNotificationContact() {
        return this.notificationContact;
    }

    public String getOrderDate() {
        return this.orderDate;
    }

    public String getPriority() {
        return this.priority;
    }

    public String getRequestedCompletionDate() {
        return this.requestedCompletionDate;
    }

    public String getRequestedStartDate() {
        return this.requestedStartDate;
    }

    public OrderStateType getState() {
        return this.state;
    }

    public List<RelatedParty> getRelatedParty() {
        return this.relatedParty;
    }

    public List<RelatedChannel> getChannel() {
        return this.channel;
    }

    public ProfileRef getProfile() {
        return this.profile;
    }

    public BillingAccount getAccount() {
        return this.account;
    }

    public List<OrderItem> getOrderItem() {
        return this.orderItem;
    }

    public OrderPayment getPayment() {
        return this.payment;
    }

    public String getSourceNode() {
        return this.sourceNode;
    }

    public ServiceManagement getServiceManagement() {
        return this.serviceManagement;
    }

    public Voucher getVoucher() {
        return this.voucher;
    }

    public Deposit getDeposit() {
        return this.deposit;
    }

    public AccountManagement getAccountManagement() {
        return this.accountManagement;
    }

    public ProfileManagement getProfileManagement() {
        return this.profileManagement;
    }

    public Fnf getFnf() {
        return this.fnf;
    }

    public IndividualIdentification getIndividualIdentification() {
        return this.individualIdentification;
    }

    public Authentication getAuthentication() {
        return this.authentication;
    }

    public List<Address> getAddress() {
        return this.address;
    }

    public IndividualIdentification getIdentification() {
        return this.identification;
    }

    public LoyaltyManagement getLoyaltyManagement() {
        return this.loyaltyManagement;
    }

    public Cart getNewBasePlanCart() {
        return this.newBasePlanCart;
    }

    public Cart getNewAddonCart() {
        return this.newAddonCart;
    }

    public ProfileRef getCustomerInfo() {
        return this.customerInfo;
    }

    public StarterPack getStarterPack() {
        return this.starterPack;
    }

    public PaymentPreference getPaymentPreference() {
        return this.paymentPreference;
    }

    public BillingAccount getContact() {
        return this.contact;
    }

    public FileDetails getDocumentDetails() {
        return this.documentDetails;
    }

    public Adjustment getAdjustment() {
        return this.adjustment;
    }

    public ApprovalDetails getApprovalDetails() {
        return this.approvalDetails;
    }

    public List<ServiceFee> getServiceFee() {
        return this.serviceFee;
    }

    public CreditRefund getCreditRefund() {
        return this.creditRefund;
    }

    public List<Subscription> getDeviceSubscriptions() {
        return this.deviceSubscriptions;
    }

    public String getAuditInfo() {
        return this.auditInfo;
    }

    public GroupManagement getGroupManagement() {
        return this.groupManagement;
    }

    public String getSaFormFilePath() {
        return this.saFormFilePath;
    }

    public String getSaFormFileName() {
        return this.saFormFileName;
    }

    public SaFormDetails getSaFormDetails() {
        return this.saFormDetails;
    }

    public String getAccountId() {
        return this.accountId;
    }

    public List<Attachment> getAttachments() {
        return this.attachments;
    }

    public List<OrderCharges> getOrderCharges() {
        return this.orderCharges;
    }

    public CartDiscount getCartDiscount() {
        return this.cartDiscount;
    }

    public String getPartnerId() {
        return this.partnerId;
    }

    public String getPartnerName() {
        return this.partnerName;
    }

    public String getBmcWorkOrderId() {
        return this.bmcWorkOrderId;
    }

    public String getBmcTicketId() {
        return this.bmcTicketId;
    }

    public String getExecutionMode() {
        return this.executionMode;
    }

    public UserDetails getUserDetails() {
        return this.userDetails;
    }

    public LocationInfo getLocationInfo() {
        return this.locationInfo;
    }

    public Contract getContract() {
        return this.contract;
    }

    public String getMpesaPin() {
        return this.mpesaPin;
    }

    public String getSecretKey() {
        return this.secretKey;
    }

    public String getClientAction() {
        return this.clientAction;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public void setHref(String href) {
        this.href = href;
    }

    public void setCancellationDate(String cancellationDate) {
        this.cancellationDate = cancellationDate;
    }

    public void setCancellationReason(String cancellationReason) {
        this.cancellationReason = cancellationReason;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setOrderType(String orderType) {
        this.orderType = orderType;
    }

    public void setCompletionDate(String completionDate) {
        this.completionDate = completionDate;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setSaFormId(String saFormId) {
        this.saFormId = saFormId;
    }

    public void setShopId(String shopId) {
        this.shopId = shopId;
    }

    public void setExpectedCompletionDate(String expectedCompletionDate) {
        this.expectedCompletionDate = expectedCompletionDate;
    }

    public void setExternalId(String externalId) {
        this.externalId = externalId;
    }

    public void setNotificationContact(String notificationContact) {
        this.notificationContact = notificationContact;
    }

    public void setOrderDate(String orderDate) {
        this.orderDate = orderDate;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public void setRequestedCompletionDate(String requestedCompletionDate) {
        this.requestedCompletionDate = requestedCompletionDate;
    }

    public void setRequestedStartDate(String requestedStartDate) {
        this.requestedStartDate = requestedStartDate;
    }

    public void setState(OrderStateType state) {
        this.state = state;
    }

    public void setRelatedParty(List<RelatedParty> relatedParty) {
        this.relatedParty = relatedParty;
    }

    public void setChannel(List<RelatedChannel> channel) {
        this.channel = channel;
    }

    public void setProfile(ProfileRef profile) {
        this.profile = profile;
    }

    public void setAccount(BillingAccount account) {
        this.account = account;
    }

    public void setOrderItem(List<OrderItem> orderItem) {
        this.orderItem = orderItem;
    }

    public void setPayment(OrderPayment payment) {
        this.payment = payment;
    }

    public void setSourceNode(String sourceNode) {
        this.sourceNode = sourceNode;
    }

    public void setServiceManagement(ServiceManagement serviceManagement) {
        this.serviceManagement = serviceManagement;
    }

    public void setVoucher(Voucher voucher) {
        this.voucher = voucher;
    }

    public void setDeposit(Deposit deposit) {
        this.deposit = deposit;
    }

    public void setAccountManagement(AccountManagement accountManagement) {
        this.accountManagement = accountManagement;
    }

    public void setProfileManagement(ProfileManagement profileManagement) {
        this.profileManagement = profileManagement;
    }

    public void setFnf(Fnf fnf) {
        this.fnf = fnf;
    }

    public void setIndividualIdentification(IndividualIdentification individualIdentification) {
        this.individualIdentification = individualIdentification;
    }

    public void setAuthentication(Authentication authentication) {
        this.authentication = authentication;
    }

    public void setAddress(List<Address> address) {
        this.address = address;
    }

    public void setIdentification(IndividualIdentification identification) {
        this.identification = identification;
    }

    public void setLoyaltyManagement(LoyaltyManagement loyaltyManagement) {
        this.loyaltyManagement = loyaltyManagement;
    }

    public void setNewBasePlanCart(Cart newBasePlanCart) {
        this.newBasePlanCart = newBasePlanCart;
    }

    public void setNewAddonCart(Cart newAddonCart) {
        this.newAddonCart = newAddonCart;
    }

    public void setCustomerInfo(ProfileRef customerInfo) {
        this.customerInfo = customerInfo;
    }

    public void setStarterPack(StarterPack starterPack) {
        this.starterPack = starterPack;
    }

    public void setPaymentPreference(PaymentPreference paymentPreference) {
        this.paymentPreference = paymentPreference;
    }

    public void setContact(BillingAccount contact) {
        this.contact = contact;
    }

    public void setDocumentDetails(FileDetails documentDetails) {
        this.documentDetails = documentDetails;
    }

    public void setAdjustment(Adjustment adjustment) {
        this.adjustment = adjustment;
    }

    public void setApprovalDetails(ApprovalDetails approvalDetails) {
        this.approvalDetails = approvalDetails;
    }

    public void setServiceFee(List<ServiceFee> serviceFee) {
        this.serviceFee = serviceFee;
    }

    public void setCreditRefund(CreditRefund creditRefund) {
        this.creditRefund = creditRefund;
    }

    public void setDeviceSubscriptions(List<Subscription> deviceSubscriptions) {
        this.deviceSubscriptions = deviceSubscriptions;
    }

    public void setAuditInfo(String auditInfo) {
        this.auditInfo = auditInfo;
    }

    public void setGroupManagement(GroupManagement groupManagement) {
        this.groupManagement = groupManagement;
    }

    public void setSaFormFilePath(String saFormFilePath) {
        this.saFormFilePath = saFormFilePath;
    }

    public void setSaFormFileName(String saFormFileName) {
        this.saFormFileName = saFormFileName;
    }

    public void setSaFormDetails(SaFormDetails saFormDetails) {
        this.saFormDetails = saFormDetails;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public void setAttachments(List<Attachment> attachments) {
        this.attachments = attachments;
    }

    public void setOrderCharges(List<OrderCharges> orderCharges) {
        this.orderCharges = orderCharges;
    }

    public void setCartDiscount(CartDiscount cartDiscount) {
        this.cartDiscount = cartDiscount;
    }

    public void setPartnerId(String partnerId) {
        this.partnerId = partnerId;
    }

    public void setPartnerName(String partnerName) {
        this.partnerName = partnerName;
    }

    public void setBmcWorkOrderId(String bmcWorkOrderId) {
        this.bmcWorkOrderId = bmcWorkOrderId;
    }

    public void setBmcTicketId(String bmcTicketId) {
        this.bmcTicketId = bmcTicketId;
    }

    public void setExecutionMode(String executionMode) {
        this.executionMode = executionMode;
    }

    public void setUserDetails(UserDetails userDetails) {
        this.userDetails = userDetails;
    }

    public void setLocationInfo(LocationInfo locationInfo) {
        this.locationInfo = locationInfo;
    }

    public void setContract(Contract contract) {
        this.contract = contract;
    }

    public void setMpesaPin(String mpesaPin) {
        this.mpesaPin = mpesaPin;
    }

    public void setSecretKey(String secretKey) {
        this.secretKey = secretKey;
    }

    public void setClientAction(String clientAction) {
        this.clientAction = clientAction;
    }

    public String toString() {
        return "Order(orderId=" + this.getOrderId() + ", requestId=" + this.getRequestId() + ", href=" + this.getHref() + ", cancellationDate=" + this.getCancellationDate() + ", cancellationReason=" + this.getCancellationReason() + ", category=" + this.getCategory() + ", orderType=" + this.getOrderType() + ", completionDate=" + this.getCompletionDate() + ", description=" + this.getDescription() + ", saFormId=" + this.getSaFormId() + ", shopId=" + this.getShopId() + ", expectedCompletionDate=" + this.getExpectedCompletionDate() + ", externalId=" + this.getExternalId() + ", notificationContact=" + this.getNotificationContact() + ", orderDate=" + this.getOrderDate() + ", priority=" + this.getPriority() + ", requestedCompletionDate=" + this.getRequestedCompletionDate() + ", requestedStartDate=" + this.getRequestedStartDate() + ", state=" + (Object)((Object)this.getState()) + ", relatedParty=" + this.getRelatedParty() + ", channel=" + this.getChannel() + ", profile=" + this.getProfile() + ", account=" + this.getAccount() + ", orderItem=" + this.getOrderItem() + ", payment=" + this.getPayment() + ", sourceNode=" + this.getSourceNode() + ", serviceManagement=" + this.getServiceManagement() + ", voucher=" + this.getVoucher() + ", deposit=" + this.getDeposit() + ", accountManagement=" + this.getAccountManagement() + ", profileManagement=" + this.getProfileManagement() + ", fnf=" + this.getFnf() + ", individualIdentification=" + this.getIndividualIdentification() + ", authentication=" + this.getAuthentication() + ", address=" + this.getAddress() + ", identification=" + this.getIdentification() + ", loyaltyManagement=" + this.getLoyaltyManagement() + ", newBasePlanCart=" + this.getNewBasePlanCart() + ", newAddonCart=" + this.getNewAddonCart() + ", customerInfo=" + this.getCustomerInfo() + ", starterPack=" + this.getStarterPack() + ", paymentPreference=" + this.getPaymentPreference() + ", contact=" + this.getContact() + ", documentDetails=" + this.getDocumentDetails() + ", adjustment=" + this.getAdjustment() + ", approvalDetails=" + this.getApprovalDetails() + ", serviceFee=" + this.getServiceFee() + ", creditRefund=" + this.getCreditRefund() + ", deviceSubscriptions=" + this.getDeviceSubscriptions() + ", auditInfo=" + this.getAuditInfo() + ", groupManagement=" + this.getGroupManagement() + ", saFormFilePath=" + this.getSaFormFilePath() + ", saFormFileName=" + this.getSaFormFileName() + ", saFormDetails=" + this.getSaFormDetails() + ", accountId=" + this.getAccountId() + ", attachments=" + this.getAttachments() + ", orderCharges=" + this.getOrderCharges() + ", cartDiscount=" + this.getCartDiscount() + ", partnerId=" + this.getPartnerId() + ", partnerName=" + this.getPartnerName() + ", bmcWorkOrderId=" + this.getBmcWorkOrderId() + ", bmcTicketId=" + this.getBmcTicketId() + ", executionMode=" + this.getExecutionMode() + ", userDetails=" + this.getUserDetails() + ", locationInfo=" + this.getLocationInfo() + ", contract=" + this.getContract() + ", mpesaPin=" + this.getMpesaPin() + ", secretKey=" + this.getSecretKey() + ", clientAction=" + this.getClientAction() + ")";
    }
}

