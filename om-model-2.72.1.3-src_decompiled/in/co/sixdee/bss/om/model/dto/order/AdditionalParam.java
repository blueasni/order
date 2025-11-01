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
public class AdditionalParam
implements Serializable {
    private static final long serialVersionUID = 1L;
    private String chargeCategory;
    private String overriddenPrice;
    private String overriddenPriceFlag;

    public String getChargeCategory() {
        return this.chargeCategory;
    }

    public String getOverriddenPrice() {
        return this.overriddenPrice;
    }

    public String getOverriddenPriceFlag() {
        return this.overriddenPriceFlag;
    }

    public void setChargeCategory(String chargeCategory) {
        this.chargeCategory = chargeCategory;
    }

    public void setOverriddenPrice(String overriddenPrice) {
        this.overriddenPrice = overriddenPrice;
    }

    public void setOverriddenPriceFlag(String overriddenPriceFlag) {
        this.overriddenPriceFlag = overriddenPriceFlag;
    }

    public String toString() {
        return "AdditionalParam(chargeCategory=" + this.getChargeCategory() + ", overriddenPrice=" + this.getOverriddenPrice() + ", overriddenPriceFlag=" + this.getOverriddenPriceFlag() + ")";
    }
}

