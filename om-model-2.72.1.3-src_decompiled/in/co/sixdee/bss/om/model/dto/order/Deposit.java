/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 */
package in.co.sixdee.bss.om.model.dto.order;

import in.co.sixdee.bss.om.model.dto.order.PaymentDetail;
import io.swagger.annotations.ApiModel;
import java.io.Serializable;
import java.util.List;

@ApiModel(description="Deposit details")
public class Deposit
implements Serializable {
    private static final long serialVersionUID = -6295773840070130134L;
    private String comment;
    private String currencyCode;
    private String bookingId;
    private String status;
    private String actualAmount;
    private String depositAmount;
    private String serviceId;
    private String paymentMode;
    private String depositType;
    private String amountPaid;
    private String accountId;
    private String profileId;
    private String amount;
    private String depositId;
    private String transferType;
    private String isRefund;
    private String destinationServiceId;
    private String destinationAccountId;
    private String destinationProfileId;
    private String upfrontPayment;
    private String transactionId;
    private String destinationServiceSeqId;
    private List<PaymentDetail> paymentDetails;
    private String paymentChannel;
    private String chargeCode;
    private String serviceSeqId;

    public String toString() {
        return "Deposit(comment=" + this.getComment() + ", currencyCode=" + this.getCurrencyCode() + ", bookingId=" + this.getBookingId() + ", status=" + this.getStatus() + ", actualAmount=" + this.getActualAmount() + ", depositAmount=" + this.getDepositAmount() + ", serviceId=" + this.getServiceId() + ", paymentMode=" + this.getPaymentMode() + ", depositType=" + this.getDepositType() + ", amountPaid=" + this.getAmountPaid() + ", accountId=" + this.getAccountId() + ", profileId=" + this.getProfileId() + ", amount=" + this.getAmount() + ", depositId=" + this.getDepositId() + ", transferType=" + this.getTransferType() + ", isRefund=" + this.getIsRefund() + ", destinationServiceId=" + this.getDestinationServiceId() + ", destinationAccountId=" + this.getDestinationAccountId() + ", destinationProfileId=" + this.getDestinationProfileId() + ", upfrontPayment=" + this.getUpfrontPayment() + ", transactionId=" + this.getTransactionId() + ", destinationServiceSeqId=" + this.getDestinationServiceSeqId() + ", paymentDetails=" + this.getPaymentDetails() + ", paymentChannel=" + this.getPaymentChannel() + ", chargeCode=" + this.getChargeCode() + ", serviceSeqId=" + this.getServiceSeqId() + ")";
    }

    public String getComment() {
        return this.comment;
    }

    public String getCurrencyCode() {
        return this.currencyCode;
    }

    public String getBookingId() {
        return this.bookingId;
    }

    public String getStatus() {
        return this.status;
    }

    public String getActualAmount() {
        return this.actualAmount;
    }

    public String getDepositAmount() {
        return this.depositAmount;
    }

    public String getServiceId() {
        return this.serviceId;
    }

    public String getPaymentMode() {
        return this.paymentMode;
    }

    public String getDepositType() {
        return this.depositType;
    }

    public String getAmountPaid() {
        return this.amountPaid;
    }

    public String getAccountId() {
        return this.accountId;
    }

    public String getProfileId() {
        return this.profileId;
    }

    public String getAmount() {
        return this.amount;
    }

    public String getDepositId() {
        return this.depositId;
    }

    public String getTransferType() {
        return this.transferType;
    }

    public String getIsRefund() {
        return this.isRefund;
    }

    public String getDestinationServiceId() {
        return this.destinationServiceId;
    }

    public String getDestinationAccountId() {
        return this.destinationAccountId;
    }

    public String getDestinationProfileId() {
        return this.destinationProfileId;
    }

    public String getUpfrontPayment() {
        return this.upfrontPayment;
    }

    public String getTransactionId() {
        return this.transactionId;
    }

    public String getDestinationServiceSeqId() {
        return this.destinationServiceSeqId;
    }

    public List<PaymentDetail> getPaymentDetails() {
        return this.paymentDetails;
    }

    public String getPaymentChannel() {
        return this.paymentChannel;
    }

    public String getChargeCode() {
        return this.chargeCode;
    }

    public String getServiceSeqId() {
        return this.serviceSeqId;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode;
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setActualAmount(String actualAmount) {
        this.actualAmount = actualAmount;
    }

    public void setDepositAmount(String depositAmount) {
        this.depositAmount = depositAmount;
    }

    public void setServiceId(String serviceId) {
        this.serviceId = serviceId;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    public void setDepositType(String depositType) {
        this.depositType = depositType;
    }

    public void setAmountPaid(String amountPaid) {
        this.amountPaid = amountPaid;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public void setProfileId(String profileId) {
        this.profileId = profileId;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public void setDepositId(String depositId) {
        this.depositId = depositId;
    }

    public void setTransferType(String transferType) {
        this.transferType = transferType;
    }

    public void setIsRefund(String isRefund) {
        this.isRefund = isRefund;
    }

    public void setDestinationServiceId(String destinationServiceId) {
        this.destinationServiceId = destinationServiceId;
    }

    public void setDestinationAccountId(String destinationAccountId) {
        this.destinationAccountId = destinationAccountId;
    }

    public void setDestinationProfileId(String destinationProfileId) {
        this.destinationProfileId = destinationProfileId;
    }

    public void setUpfrontPayment(String upfrontPayment) {
        this.upfrontPayment = upfrontPayment;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public void setDestinationServiceSeqId(String destinationServiceSeqId) {
        this.destinationServiceSeqId = destinationServiceSeqId;
    }

    public void setPaymentDetails(List<PaymentDetail> paymentDetails) {
        this.paymentDetails = paymentDetails;
    }

    public void setPaymentChannel(String paymentChannel) {
        this.paymentChannel = paymentChannel;
    }

    public void setChargeCode(String chargeCode) {
        this.chargeCode = chargeCode;
    }

    public void setServiceSeqId(String serviceSeqId) {
        this.serviceSeqId = serviceSeqId;
    }
}

