/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  io.swagger.annotations.ApiModel
 *  io.swagger.annotations.ApiModelProperty
 *  javax.validation.constraints.NotNull
 */
package in.co.sixdee.bss.om.model.dto.order;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;
import java.util.Objects;
import javax.validation.constraints.NotNull;

@ApiModel(description="The reference object to the schema and type of target product which is described by product specification")
public class TargetProductSchema
implements Serializable {
    private static final long serialVersionUID = -7569806201084502780L;
    @JsonProperty(value="@baseType")
    private String baseType = null;
    @JsonProperty(value="@schemaLocation")
    private String schemaLocation = null;
    @JsonProperty(value="@type")
    private String type = null;

    public TargetProductSchema baseType(String baseType) {
        this.baseType = baseType;
        return this;
    }

    @ApiModelProperty(value="When sub-classing, this defines the super-class")
    public String getBaseType() {
        return this.baseType;
    }

    public void setBaseType(String baseType) {
        this.baseType = baseType;
    }

    public TargetProductSchema schemaLocation(String schemaLocation) {
        this.schemaLocation = schemaLocation;
        return this;
    }

    @ApiModelProperty(required=true, value="This field provides a link to the schema describing the target product")
    @NotNull
    public String getSchemaLocation() {
        return this.schemaLocation;
    }

    public void setSchemaLocation(String schemaLocation) {
        this.schemaLocation = schemaLocation;
    }

    public TargetProductSchema type(String type) {
        this.type = type;
        return this;
    }

    @ApiModelProperty(required=true, value="Class type of the target product")
    @NotNull
    public String getType() {
        return this.type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        TargetProductSchema targetProductSchema = (TargetProductSchema)o;
        return Objects.equals(this.baseType, targetProductSchema.baseType) && Objects.equals(this.schemaLocation, targetProductSchema.schemaLocation) && Objects.equals(this.type, targetProductSchema.type);
    }

    public int hashCode() {
        return Objects.hash(this.baseType, this.schemaLocation, this.type);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class TargetProductSchema {\n");
        sb.append("    baseType: ").append(this.toIndentedString(this.baseType)).append("\n");
        sb.append("    schemaLocation: ").append(this.toIndentedString(this.schemaLocation)).append("\n");
        sb.append("    type: ").append(this.toIndentedString(this.type)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    private String toIndentedString(Object o) {
        if (o == null) {
            return "null";
        }
        return o.toString().replace("\n", "\n    ");
    }
}

