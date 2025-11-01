/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 */
package in.co.sixdee.bss.om.model.dto.order;

import in.co.sixdee.bss.om.model.dto.AdditionalChargesDTO;
import in.co.sixdee.bss.om.model.dto.order.CallbackDetails;
import in.co.sixdee.bss.om.model.dto.order.PaymentDetail;
import io.swagger.annotations.ApiModel;
import java.io.Serializable;
import java.util.List;

@ApiModel
public class OrderPayment
implements Serializable {
    private static final long serialVersionUID = -364578302256477536L;
    private String amount;
    private String upfrontPayment;
    private String isPaymentCollected;
    private String comment;
    private String currencyCode;
    private String totalAmount;
    private String transactionId;
    private List<PaymentDetail> paymentDetail;
    private String collectionSourceType;
    private String collectionId;
    private String accountId;
    private String id;
    private String name;
    private String type;
    private String invoiceIds;
    private String invoiceAmounts;
    private String voidType;
    private String paymentId;
    private String paymentReceived;
    private String paymentChannel;
    private String UpfrontCallReq;
    private String orderCharges;
    private String totalDeposit;
    private String totalDeviceCharges;
    private String autoDebit;
    private List<AdditionalChargesDTO> additionalCharges;
    private String reasonCode;
    private String reasonDesc;
    private String totalCreditLimit;
    private String shopId;
    private List<CallbackDetails> callback;

    public String getAmount() {
        return this.amount;
    }

    public String getUpfrontPayment() {
        return this.upfrontPayment;
    }

    public String getIsPaymentCollected() {
        return this.isPaymentCollected;
    }

    public String getComment() {
        return this.comment;
    }

    public String getCurrencyCode() {
        return this.currencyCode;
    }

    public String getTotalAmount() {
        return this.totalAmount;
    }

    public String getTransactionId() {
        return this.transactionId;
    }

    public List<PaymentDetail> getPaymentDetail() {
        return this.paymentDetail;
    }

    public String getCollectionSourceType() {
        return this.collectionSourceType;
    }

    public String getCollectionId() {
        return this.collectionId;
    }

    public String getAccountId() {
        return this.accountId;
    }

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getType() {
        return this.type;
    }

    public String getInvoiceIds() {
        return this.invoiceIds;
    }

    public String getInvoiceAmounts() {
        return this.invoiceAmounts;
    }

    public String getVoidType() {
        return this.voidType;
    }

    public String getPaymentId() {
        return this.paymentId;
    }

    public String getPaymentReceived() {
        return this.paymentReceived;
    }

    public String getPaymentChannel() {
        return this.paymentChannel;
    }

    public String getUpfrontCallReq() {
        return this.UpfrontCallReq;
    }

    public String getOrderCharges() {
        return this.orderCharges;
    }

    public String getTotalDeposit() {
        return this.totalDeposit;
    }

    public String getTotalDeviceCharges() {
        return this.totalDeviceCharges;
    }

    public String getAutoDebit() {
        return this.autoDebit;
    }

    public List<AdditionalChargesDTO> getAdditionalCharges() {
        return this.additionalCharges;
    }

    public String getReasonCode() {
        return this.reasonCode;
    }

    public String getReasonDesc() {
        return this.reasonDesc;
    }

    public String getTotalCreditLimit() {
        return this.totalCreditLimit;
    }

    public String getShopId() {
        return this.shopId;
    }

    public List<CallbackDetails> getCallback() {
        return this.callback;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public void setUpfrontPayment(String upfrontPayment) {
        this.upfrontPayment = upfrontPayment;
    }

    public void setIsPaymentCollected(String isPaymentCollected) {
        this.isPaymentCollected = isPaymentCollected;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode;
    }

    public void setTotalAmount(String totalAmount) {
        this.totalAmount = totalAmount;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public void setPaymentDetail(List<PaymentDetail> paymentDetail) {
        this.paymentDetail = paymentDetail;
    }

    public void setCollectionSourceType(String collectionSourceType) {
        this.collectionSourceType = collectionSourceType;
    }

    public void setCollectionId(String collectionId) {
        this.collectionId = collectionId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setInvoiceIds(String invoiceIds) {
        this.invoiceIds = invoiceIds;
    }

    public void setInvoiceAmounts(String invoiceAmounts) {
        this.invoiceAmounts = invoiceAmounts;
    }

    public void setVoidType(String voidType) {
        this.voidType = voidType;
    }

    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }

    public void setPaymentReceived(String paymentReceived) {
        this.paymentReceived = paymentReceived;
    }

    public void setPaymentChannel(String paymentChannel) {
        this.paymentChannel = paymentChannel;
    }

    public void setUpfrontCallReq(String UpfrontCallReq) {
        this.UpfrontCallReq = UpfrontCallReq;
    }

    public void setOrderCharges(String orderCharges) {
        this.orderCharges = orderCharges;
    }

    public void setTotalDeposit(String totalDeposit) {
        this.totalDeposit = totalDeposit;
    }

    public void setTotalDeviceCharges(String totalDeviceCharges) {
        this.totalDeviceCharges = totalDeviceCharges;
    }

    public void setAutoDebit(String autoDebit) {
        this.autoDebit = autoDebit;
    }

    public void setAdditionalCharges(List<AdditionalChargesDTO> additionalCharges) {
        this.additionalCharges = additionalCharges;
    }

    public void setReasonCode(String reasonCode) {
        this.reasonCode = reasonCode;
    }

    public void setReasonDesc(String reasonDesc) {
        this.reasonDesc = reasonDesc;
    }

    public void setTotalCreditLimit(String totalCreditLimit) {
        this.totalCreditLimit = totalCreditLimit;
    }

    public void setShopId(String shopId) {
        this.shopId = shopId;
    }

    public void setCallback(List<CallbackDetails> callback) {
        this.callback = callback;
    }

    public String toString() {
        return "OrderPayment(amount=" + this.getAmount() + ", upfrontPayment=" + this.getUpfrontPayment() + ", isPaymentCollected=" + this.getIsPaymentCollected() + ", comment=" + this.getComment() + ", currencyCode=" + this.getCurrencyCode() + ", totalAmount=" + this.getTotalAmount() + ", transactionId=" + this.getTransactionId() + ", paymentDetail=" + this.getPaymentDetail() + ", collectionSourceType=" + this.getCollectionSourceType() + ", collectionId=" + this.getCollectionId() + ", accountId=" + this.getAccountId() + ", id=" + this.getId() + ", name=" + this.getName() + ", type=" + this.getType() + ", invoiceIds=" + this.getInvoiceIds() + ", invoiceAmounts=" + this.getInvoiceAmounts() + ", voidType=" + this.getVoidType() + ", paymentId=" + this.getPaymentId() + ", paymentReceived=" + this.getPaymentReceived() + ", paymentChannel=" + this.getPaymentChannel() + ", UpfrontCallReq=" + this.getUpfrontCallReq() + ", orderCharges=" + this.getOrderCharges() + ", totalDeposit=" + this.getTotalDeposit() + ", totalDeviceCharges=" + this.getTotalDeviceCharges() + ", autoDebit=" + this.getAutoDebit() + ", additionalCharges=" + this.getAdditionalCharges() + ", reasonCode=" + this.getReasonCode() + ", reasonDesc=" + this.getReasonDesc() + ", totalCreditLimit=" + this.getTotalCreditLimit() + ", shopId=" + this.getShopId() + ", callback=" + this.getCallback() + ")";
    }
}

