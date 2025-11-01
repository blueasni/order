/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  io.swagger.annotations.ApiModelProperty
 *  javax.validation.constraints.NotNull
 */
package in.co.sixdee.bss.om.model.dto.order;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;
import java.util.Objects;
import javax.validation.constraints.NotNull;

public class AgreementItemRef
implements Serializable {
    private static final long serialVersionUID = 4282674239589217673L;
    @JsonProperty(value="id")
    private String id = null;
    @JsonProperty(value="href")
    private String href = null;
    @JsonProperty(value="agreementItemId")
    private String agreementItemId = null;
    @JsonProperty(value="name")
    private String name = null;
    @JsonProperty(value="@baseType")
    private String baseType = null;
    @JsonProperty(value="@schemaLocation")
    private String schemaLocation = null;
    @JsonProperty(value="@type")
    private String type = null;
    @JsonProperty(value="@referredType")
    private String referredType = null;

    public AgreementItemRef id(String id) {
        this.id = id;
        return this;
    }

    @ApiModelProperty(required=true, value="Unique identifier of a related entity.")
    @NotNull
    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public AgreementItemRef href(String href) {
        this.href = href;
        return this;
    }

    @ApiModelProperty(value="Reference of the related entity.")
    public String getHref() {
        return this.href;
    }

    public void setHref(String href) {
        this.href = href;
    }

    public AgreementItemRef agreementItemId(String agreementItemId) {
        this.agreementItemId = agreementItemId;
        return this;
    }

    @ApiModelProperty(value="Identifier of the agreement")
    public String getAgreementItemId() {
        return this.agreementItemId;
    }

    public void setAgreementItemId(String agreementItemId) {
        this.agreementItemId = agreementItemId;
    }

    public AgreementItemRef name(String name) {
        this.name = name;
        return this;
    }

    @ApiModelProperty(value="Name of the related entity.")
    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public AgreementItemRef baseType(String baseType) {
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

    public AgreementItemRef schemaLocation(String schemaLocation) {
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

    public AgreementItemRef type(String type) {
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

    public AgreementItemRef referredType(String referredType) {
        this.referredType = referredType;
        return this;
    }

    @ApiModelProperty(value="The actual type of the target instance when needed for disambiguation.")
    public String getReferredType() {
        return this.referredType;
    }

    public void setReferredType(String referredType) {
        this.referredType = referredType;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        AgreementItemRef agreementItemRef = (AgreementItemRef)o;
        return Objects.equals(this.id, agreementItemRef.id) && Objects.equals(this.href, agreementItemRef.href) && Objects.equals(this.agreementItemId, agreementItemRef.agreementItemId) && Objects.equals(this.name, agreementItemRef.name) && Objects.equals(this.baseType, agreementItemRef.baseType) && Objects.equals(this.schemaLocation, agreementItemRef.schemaLocation) && Objects.equals(this.type, agreementItemRef.type) && Objects.equals(this.referredType, agreementItemRef.referredType);
    }

    public int hashCode() {
        return Objects.hash(this.id, this.href, this.agreementItemId, this.name, this.baseType, this.schemaLocation, this.type, this.referredType);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class AgreementItemRef {\n");
        sb.append("    id: ").append(this.toIndentedString(this.id)).append("\n");
        sb.append("    href: ").append(this.toIndentedString(this.href)).append("\n");
        sb.append("    agreementItemId: ").append(this.toIndentedString(this.agreementItemId)).append("\n");
        sb.append("    name: ").append(this.toIndentedString(this.name)).append("\n");
        sb.append("    baseType: ").append(this.toIndentedString(this.baseType)).append("\n");
        sb.append("    schemaLocation: ").append(this.toIndentedString(this.schemaLocation)).append("\n");
        sb.append("    type: ").append(this.toIndentedString(this.type)).append("\n");
        sb.append("    referredType: ").append(this.toIndentedString(this.referredType)).append("\n");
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

