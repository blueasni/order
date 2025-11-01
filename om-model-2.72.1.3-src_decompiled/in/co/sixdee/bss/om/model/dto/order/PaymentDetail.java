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
import in.co.sixdee.bss.om.model.dto.order.ModeDetail;
import io.swagger.annotations.ApiModel;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import org.springframework.format.annotation.DateTimeFormat;

@ApiModel
public class PaymentDetail
implements Serializable {
    private static final long serialVersionUID = -8020430100323336401L;
    private String paymentMode;
    private String amountPaid;
    private String referenceExternalId;
    private String cardNumber;
    @DateTimeFormat(iso=DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern="yyyy-MM-dd'T'HH:mm:ss.SSS'Z'")
    private Date chequeDate;
    private String chequeNo;
    private String ddNo;
    private String certificateNumber;
    private String chargeCode;
    private String bankAccountNo;
    private String bankId;
    private String bankName;
    private String bankCode;
    private String accountHolderName;
    private String debitAccountNumber;
    private String accountId;
    private String msisdn;
    private List<ModeDetail> modeDetail;

    public String getPaymentMode() {
        return this.paymentMode;
    }

    public String getAmountPaid() {
        return this.amountPaid;
    }

    public String getReferenceExternalId() {
        return this.referenceExternalId;
    }

    public String getCardNumber() {
        return this.cardNumber;
    }

    public Date getChequeDate() {
        return this.chequeDate;
    }

    public String getChequeNo() {
        return this.chequeNo;
    }

    public String getDdNo() {
        return this.ddNo;
    }

    public String getCertificateNumber() {
        return this.certificateNumber;
    }

    public String getChargeCode() {
        return this.chargeCode;
    }

    public String getBankAccountNo() {
        return this.bankAccountNo;
    }

    public String getBankId() {
        return this.bankId;
    }

    public String getBankName() {
        return this.bankName;
    }

    public String getBankCode() {
        return this.bankCode;
    }

    public String getAccountHolderName() {
        return this.accountHolderName;
    }

    public String getDebitAccountNumber() {
        return this.debitAccountNumber;
    }

    public String getAccountId() {
        return this.accountId;
    }

    public String getMsisdn() {
        return this.msisdn;
    }

    public List<ModeDetail> getModeDetail() {
        return this.modeDetail;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    public void setAmountPaid(String amountPaid) {
        this.amountPaid = amountPaid;
    }

    public void setReferenceExternalId(String referenceExternalId) {
        this.referenceExternalId = referenceExternalId;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @JsonFormat(pattern="yyyy-MM-dd'T'HH:mm:ss.SSS'Z'")
    public void setChequeDate(Date chequeDate) {
        this.chequeDate = chequeDate;
    }

    public void setChequeNo(String chequeNo) {
        this.chequeNo = chequeNo;
    }

    public void setDdNo(String ddNo) {
        this.ddNo = ddNo;
    }

    public void setCertificateNumber(String certificateNumber) {
        this.certificateNumber = certificateNumber;
    }

    public void setChargeCode(String chargeCode) {
        this.chargeCode = chargeCode;
    }

    public void setBankAccountNo(String bankAccountNo) {
        this.bankAccountNo = bankAccountNo;
    }

    public void setBankId(String bankId) {
        this.bankId = bankId;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public void setBankCode(String bankCode) {
        this.bankCode = bankCode;
    }

    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }

    public void setDebitAccountNumber(String debitAccountNumber) {
        this.debitAccountNumber = debitAccountNumber;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public void setMsisdn(String msisdn) {
        this.msisdn = msisdn;
    }

    public void setModeDetail(List<ModeDetail> modeDetail) {
        this.modeDetail = modeDetail;
    }

    public String toString() {
        return "PaymentDetail(paymentMode=" + this.getPaymentMode() + ", amountPaid=" + this.getAmountPaid() + ", referenceExternalId=" + this.getReferenceExternalId() + ", cardNumber=" + this.getCardNumber() + ", chequeDate=" + this.getChequeDate() + ", chequeNo=" + this.getChequeNo() + ", ddNo=" + this.getDdNo() + ", certificateNumber=" + this.getCertificateNumber() + ", chargeCode=" + this.getChargeCode() + ", bankAccountNo=" + this.getBankAccountNo() + ", bankId=" + this.getBankId() + ", bankName=" + this.getBankName() + ", bankCode=" + this.getBankCode() + ", accountHolderName=" + this.getAccountHolderName() + ", debitAccountNumber=" + this.getDebitAccountNumber() + ", accountId=" + this.getAccountId() + ", msisdn=" + this.getMsisdn() + ", modeDetail=" + this.getModeDetail() + ")";
    }
}

