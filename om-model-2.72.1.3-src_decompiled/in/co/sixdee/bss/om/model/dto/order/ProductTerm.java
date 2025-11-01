/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  io.swagger.annotations.ApiModel
 *  io.swagger.annotations.ApiModelProperty
 *  javax.validation.Valid
 */
package in.co.sixdee.bss.om.model.dto.order;

import com.fasterxml.jackson.annotation.JsonProperty;
import in.co.sixdee.bss.om.model.dto.order.Quantity;
import in.co.sixdee.bss.om.model.dto.order.TimePeriod;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;
import java.util.Objects;
import javax.validation.Valid;

@ApiModel(description="Description of a productTerm linked to this product. This represent a commitment with a duration")
public class ProductTerm
implements Serializable {
    private static final long serialVersionUID = -2282729772056982042L;
    @JsonProperty(value="description")
    private String description = null;
    @JsonProperty(value="name")
    private String name = null;
    @JsonProperty(value="duration")
    private Quantity duration = null;
    @JsonProperty(value="validFor")
    private TimePeriod validFor = null;
    @JsonProperty(value="@baseType")
    private String baseType = null;
    @JsonProperty(value="@schemaLocation")
    private String schemaLocation = null;
    @JsonProperty(value="@type")
    private String type = null;

    public ProductTerm description(String description) {
        this.description = description;
        return this;
    }

    @ApiModelProperty(value="Description of the productTerm")
    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public ProductTerm name(String name) {
        this.name = name;
        return this;
    }

    @ApiModelProperty(value="Name of the productTerm")
    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ProductTerm duration(Quantity duration) {
        this.duration = duration;
        return this;
    }

    @ApiModelProperty(value="Duration of the productTerm")
    @Valid
    public Quantity getDuration() {
        return this.duration;
    }

    public void setDuration(Quantity duration) {
        this.duration = duration;
    }

    public ProductTerm validFor(TimePeriod validFor) {
        this.validFor = validFor;
        return this;
    }

    @ApiModelProperty(value="productTerm validity period")
    @Valid
    public TimePeriod getValidFor() {
        return this.validFor;
    }

    public void setValidFor(TimePeriod validFor) {
        this.validFor = validFor;
    }

    public ProductTerm baseType(String baseType) {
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

    public ProductTerm schemaLocation(String schemaLocation) {
        this.schemaLocation = schemaLocation;
        return this;
    }

    @ApiModelProperty(value="A URI to a JSON-Schema file that defines additional attributes and relationships")
    public String getSchemaLocation() {
        return this.schemaLocation;
    }

    public void setSchemaLocation(String schemaLocation) {
        this.schemaLocation = schemaLocation;
    }

    public ProductTerm type(String type) {
        this.type = type;
        return this;
    }

    @ApiModelProperty(value="When sub-classing, this defines the sub-class entity name")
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
        ProductTerm productTerm = (ProductTerm)o;
        return Objects.equals(this.description, productTerm.description) && Objects.equals(this.name, productTerm.name) && Objects.equals(this.duration, productTerm.duration) && Objects.equals(this.validFor, productTerm.validFor) && Objects.equals(this.baseType, productTerm.baseType) && Objects.equals(this.schemaLocation, productTerm.schemaLocation) && Objects.equals(this.type, productTerm.type);
    }

    public int hashCode() {
        return Objects.hash(this.description, this.name, this.duration, this.validFor, this.baseType, this.schemaLocation, this.type);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ProductTerm {\n");
        sb.append("    description: ").append(this.toIndentedString(this.description)).append("\n");
        sb.append("    name: ").append(this.toIndentedString(this.name)).append("\n");
        sb.append("    duration: ").append(this.toIndentedString(this.duration)).append("\n");
        sb.append("    validFor: ").append(this.toIndentedString(this.validFor)).append("\n");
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

