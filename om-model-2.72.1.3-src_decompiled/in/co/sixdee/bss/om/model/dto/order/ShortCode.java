/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 */
package in.co.sixdee.bss.om.model.dto.order;

import io.swagger.annotations.ApiModel;
import java.io.Serializable;

@ApiModel(description="BillingService reference. A BillingService is a detailed description of a billable service")
public class ShortCode
implements Serializable {
    private static final long serialVersionUID = 8684231514240562520L;
    private String shortCode;

    public String toString() {
        return "ShortCode(shortCode=" + this.getShortCode() + ")";
    }

    public String getShortCode() {
        return this.shortCode;
    }

    public void setShortCode(String shortCode) {
        this.shortCode = shortCode;
    }
}

