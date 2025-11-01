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
public class OrderCharges
implements Serializable {
    private static final long serialVersionUID = 1L;
    private String chargeType;
    private String amount;
    private String reasonCode;

    public String toString() {
        return "OrderCharges(chargeType=" + this.getChargeType() + ", amount=" + this.getAmount() + ", reasonCode=" + this.getReasonCode() + ")";
    }

    public String getChargeType() {
        return this.chargeType;
    }

    public String getAmount() {
        return this.amount;
    }

    public String getReasonCode() {
        return this.reasonCode;
    }

    public void setChargeType(String chargeType) {
        this.chargeType = chargeType;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public void setReasonCode(String reasonCode) {
        this.reasonCode = reasonCode;
    }
}

