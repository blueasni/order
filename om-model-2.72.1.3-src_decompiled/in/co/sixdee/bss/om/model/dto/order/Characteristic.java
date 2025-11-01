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

@ApiModel(description="Describes a given characteristic of an object or entity through a name/value pair.")
public class Characteristic
implements Serializable {
    private static final long serialVersionUID = -2876919590518633586L;
    @ApiModelProperty(required=true, value="Name of the characteristic")
    private String name;
    @ApiModelProperty(value="Data type of the value of the characteristic")
    private String valueType = null;
    @ApiModelProperty(required=true, value="The value of the characteristic")
    private String value = null;
    private String finalValue = null;

    public String getName() {
        return this.name;
    }

    public String getValueType() {
        return this.valueType;
    }

    public String getValue() {
        return this.value;
    }

    public String getFinalValue() {
        return this.finalValue;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setValueType(String valueType) {
        this.valueType = valueType;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public void setFinalValue(String finalValue) {
        this.finalValue = finalValue;
    }

    public String toString() {
        return "Characteristic(name=" + this.getName() + ", valueType=" + this.getValueType() + ", value=" + this.getValue() + ", finalValue=" + this.getFinalValue() + ")";
    }
}

