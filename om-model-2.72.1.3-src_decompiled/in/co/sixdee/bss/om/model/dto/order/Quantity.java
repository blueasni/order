/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 *  io.swagger.annotations.ApiModelProperty
 */
package in.co.sixdee.bss.om.model.dto.order;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;

@ApiModel(description="An amount in a given unit")
public class Quantity
implements Serializable {
    private static final long serialVersionUID = 3422680484644715094L;
    @ApiModelProperty(value="Numeric value in a given unit")
    private String amount = null;
    @ApiModelProperty(value="Unit")
    private String units = null;

    public String getAmount() {
        return this.amount;
    }

    public String getUnits() {
        return this.units;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public void setUnits(String units) {
        this.units = units;
    }

    public String toString() {
        return "Quantity(amount=" + this.getAmount() + ", units=" + this.getUnits() + ")";
    }
}

