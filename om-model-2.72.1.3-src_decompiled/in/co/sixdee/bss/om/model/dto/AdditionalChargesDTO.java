/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 */
package in.co.sixdee.bss.om.model.dto;

import io.swagger.annotations.ApiModel;
import java.io.Serializable;

@ApiModel
public class AdditionalChargesDTO
implements Serializable {
    private static final long serialVersionUID = 1L;
    private String chargeType;
    private String amount;
    private String skuCode;
    private String paymentMode;

    public String getChargeType() {
        return this.chargeType;
    }

    public String getAmount() {
        return this.amount;
    }

    public String getSkuCode() {
        return this.skuCode;
    }

    public String getPaymentMode() {
        return this.paymentMode;
    }

    public void setChargeType(String chargeType) {
        this.chargeType = chargeType;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public void setSkuCode(String skuCode) {
        this.skuCode = skuCode;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    public String toString() {
        return "AdditionalChargesDTO(chargeType=" + this.getChargeType() + ", amount=" + this.getAmount() + ", skuCode=" + this.getSkuCode() + ", paymentMode=" + this.getPaymentMode() + ")";
    }
}

