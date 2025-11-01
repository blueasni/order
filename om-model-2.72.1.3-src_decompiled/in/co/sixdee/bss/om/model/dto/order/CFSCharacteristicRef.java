/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonAlias
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  io.swagger.annotations.ApiModel
 */
package in.co.sixdee.bss.om.model.dto.order;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.annotations.ApiModel;
import java.io.Serializable;

@ApiModel
@JsonIgnoreProperties(ignoreUnknown=true)
public class CFSCharacteristicRef
implements Serializable {
    private static final long serialVersionUID = 2835785639855517869L;
    private String dataType;
    private String type;
    private String defaultValue;
    private String name;
    private String value;
    @JsonAlias(value={"feature_spec"})
    private String featureSpec;

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof CFSCharacteristicRef)) {
            return false;
        }
        CFSCharacteristicRef other = (CFSCharacteristicRef)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$dataType = this.getDataType();
        String other$dataType = other.getDataType();
        if (this$dataType == null ? other$dataType != null : !this$dataType.equals(other$dataType)) {
            return false;
        }
        String this$type = this.getType();
        String other$type = other.getType();
        if (this$type == null ? other$type != null : !this$type.equals(other$type)) {
            return false;
        }
        String this$defaultValue = this.getDefaultValue();
        String other$defaultValue = other.getDefaultValue();
        if (this$defaultValue == null ? other$defaultValue != null : !this$defaultValue.equals(other$defaultValue)) {
            return false;
        }
        String this$name = this.getName();
        String other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) {
            return false;
        }
        String this$value = this.getValue();
        String other$value = other.getValue();
        if (this$value == null ? other$value != null : !this$value.equals(other$value)) {
            return false;
        }
        String this$featureSpec = this.getFeatureSpec();
        String other$featureSpec = other.getFeatureSpec();
        return !(this$featureSpec == null ? other$featureSpec != null : !this$featureSpec.equals(other$featureSpec));
    }

    protected boolean canEqual(Object other) {
        return other instanceof CFSCharacteristicRef;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $dataType = this.getDataType();
        result = result * 59 + ($dataType == null ? 43 : $dataType.hashCode());
        String $type = this.getType();
        result = result * 59 + ($type == null ? 43 : $type.hashCode());
        String $defaultValue = this.getDefaultValue();
        result = result * 59 + ($defaultValue == null ? 43 : $defaultValue.hashCode());
        String $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        String $value = this.getValue();
        result = result * 59 + ($value == null ? 43 : $value.hashCode());
        String $featureSpec = this.getFeatureSpec();
        result = result * 59 + ($featureSpec == null ? 43 : $featureSpec.hashCode());
        return result;
    }

    public String getDataType() {
        return this.dataType;
    }

    public String getType() {
        return this.type;
    }

    public String getDefaultValue() {
        return this.defaultValue;
    }

    public String getName() {
        return this.name;
    }

    public String getValue() {
        return this.value;
    }

    public String getFeatureSpec() {
        return this.featureSpec;
    }

    public void setDataType(String dataType) {
        this.dataType = dataType;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setDefaultValue(String defaultValue) {
        this.defaultValue = defaultValue;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setValue(String value) {
        this.value = value;
    }

    @JsonAlias(value={"feature_spec"})
    public void setFeatureSpec(String featureSpec) {
        this.featureSpec = featureSpec;
    }

    public String toString() {
        return "CFSCharacteristicRef(dataType=" + this.getDataType() + ", type=" + this.getType() + ", defaultValue=" + this.getDefaultValue() + ", name=" + this.getName() + ", value=" + this.getValue() + ", featureSpec=" + this.getFeatureSpec() + ")";
    }
}

