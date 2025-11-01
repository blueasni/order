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
public class Validity
implements Serializable {
    private static final long serialVersionUID = 1L;
    private String offsetUnit;
    private String offsetValue;

    public String getOffsetUnit() {
        return this.offsetUnit;
    }

    public String getOffsetValue() {
        return this.offsetValue;
    }

    public void setOffsetUnit(String offsetUnit) {
        this.offsetUnit = offsetUnit;
    }

    public void setOffsetValue(String offsetValue) {
        this.offsetValue = offsetValue;
    }

    public String toString() {
        return "Validity(offsetUnit=" + this.getOffsetUnit() + ", offsetValue=" + this.getOffsetValue() + ")";
    }
}

