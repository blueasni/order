/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 */
package in.co.sixdee.bss.om.model.dto.esb;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;

public class ServiceCharacteristic
implements Serializable {
    private static final long serialVersionUID = -8809863206061218993L;
    private String name;
    private String value;
    @JsonProperty(value="@type")
    private String type;
    private String arrayIndex;
    private String activationDate;

    public String getName() {
        return this.name;
    }

    public String getValue() {
        return this.value;
    }

    public String getType() {
        return this.type;
    }

    public String getArrayIndex() {
        return this.arrayIndex;
    }

    public String getActivationDate() {
        return this.activationDate;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setValue(String value) {
        this.value = value;
    }

    @JsonProperty(value="@type")
    public void setType(String type) {
        this.type = type;
    }

    public void setArrayIndex(String arrayIndex) {
        this.arrayIndex = arrayIndex;
    }

    public void setActivationDate(String activationDate) {
        this.activationDate = activationDate;
    }
}

