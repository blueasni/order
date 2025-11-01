/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 */
package in.co.sixdee.bss.om.model.dto.order;

import in.co.sixdee.bss.om.model.dto.order.MediumCharacteristic;
import io.swagger.annotations.ApiModel;
import java.io.Serializable;

@ApiModel(description="Contact Medium reference. A BillingService is a detailed description of a billable service")
public class ContactMedium
implements Serializable {
    private static final long serialVersionUID = -6971313201992637902L;
    private boolean preferred;
    private String mediumType;
    private MediumCharacteristic characteristic;

    public String toString() {
        return "ContactMedium(preferred=" + this.isPreferred() + ", mediumType=" + this.getMediumType() + ", characteristic=" + this.getCharacteristic() + ")";
    }

    public boolean isPreferred() {
        return this.preferred;
    }

    public String getMediumType() {
        return this.mediumType;
    }

    public MediumCharacteristic getCharacteristic() {
        return this.characteristic;
    }

    public void setPreferred(boolean preferred) {
        this.preferred = preferred;
    }

    public void setMediumType(String mediumType) {
        this.mediumType = mediumType;
    }

    public void setCharacteristic(MediumCharacteristic characteristic) {
        this.characteristic = characteristic;
    }
}

