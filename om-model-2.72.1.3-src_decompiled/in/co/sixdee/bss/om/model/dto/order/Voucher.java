/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 */
package in.co.sixdee.bss.om.model.dto.order;

import io.swagger.annotations.ApiModel;
import java.io.Serializable;

@ApiModel
public class Voucher
implements Serializable {
    private static final long serialVersionUID = 1L;
    private String serviceId;
    private String voucherNumber;
    private String expiryDate;
    private String reason;
    private String cardPinNumber;
    private String voucherSerialNumber;
    private String voucherAmount;

    public String getServiceId() {
        return this.serviceId;
    }

    public String getVoucherNumber() {
        return this.voucherNumber;
    }

    public String getExpiryDate() {
        return this.expiryDate;
    }

    public String getReason() {
        return this.reason;
    }

    public String getCardPinNumber() {
        return this.cardPinNumber;
    }

    public String getVoucherSerialNumber() {
        return this.voucherSerialNumber;
    }

    public String getVoucherAmount() {
        return this.voucherAmount;
    }

    public void setServiceId(String serviceId) {
        this.serviceId = serviceId;
    }

    public void setVoucherNumber(String voucherNumber) {
        this.voucherNumber = voucherNumber;
    }

    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public void setCardPinNumber(String cardPinNumber) {
        this.cardPinNumber = cardPinNumber;
    }

    public void setVoucherSerialNumber(String voucherSerialNumber) {
        this.voucherSerialNumber = voucherSerialNumber;
    }

    public void setVoucherAmount(String voucherAmount) {
        this.voucherAmount = voucherAmount;
    }

    public String toString() {
        return "Voucher(serviceId=" + this.getServiceId() + ", voucherNumber=" + this.getVoucherNumber() + ", expiryDate=" + this.getExpiryDate() + ", reason=" + this.getReason() + ", cardPinNumber=" + this.getCardPinNumber() + ", voucherSerialNumber=" + this.getVoucherSerialNumber() + ", voucherAmount=" + this.getVoucherAmount() + ")";
    }
}

