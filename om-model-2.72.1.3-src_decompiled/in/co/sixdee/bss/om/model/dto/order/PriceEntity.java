/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 *  io.swagger.annotations.ApiModelProperty
 */
package in.co.sixdee.bss.om.model.dto.order;

import in.co.sixdee.bss.om.model.dto.order.Money;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;

@ApiModel(description="Provides all amounts (tax included, duty free, tax rate), used currency and percentage to apply for Price Alteration.")
public class PriceEntity
implements Serializable {
    private static final long serialVersionUID = 5700669242822367043L;
    @ApiModelProperty(value="Total amount (expressed in the given currency)")
    private Money totalAmount;

    public Money getTotalAmount() {
        return this.totalAmount;
    }

    public void setTotalAmount(Money totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String toString() {
        return "PriceEntity(totalAmount=" + this.getTotalAmount() + ")";
    }
}

