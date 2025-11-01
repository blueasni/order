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

@ApiModel(description="RelatedProductOrderItem (ProductOrder item) .The product order item which triggered product creation/change/termination.")
public class RelatedProductOrderItem
implements Serializable {
    private static final long serialVersionUID = -5204071700433366785L;
    @JsonProperty(value="orderItemAction")
    private String orderItemAction = null;
    @JsonProperty(value="orderItemId")
    private String orderItemId = null;
    @JsonProperty(value="productOrderHref")
    private String productOrderHref = null;
    @JsonProperty(value="productOrderId")
    private String productOrderId = null;
    @JsonProperty(value="role")
    private String role = null;
    @JsonProperty(value="@baseType")
    private String baseType = null;
    @JsonProperty(value="@schemaLocation")
    private String schemaLocation = null;
    @JsonProperty(value="@type")
    private String type = null;
    @JsonProperty(value="@referredType")
    private String referredType = null;

    public RelatedProductOrderItem orderItemAction(String orderItemAction) {
        this.orderItemAction = orderItemAction;
        return this;
    }

    @ApiModelProperty(value="Action of the order item for this product")
    public String getOrderItemAction() {
        return this.orderItemAction;
    }

    public void setOrderItemAction(String orderItemAction) {
        this.orderItemAction = orderItemAction;
    }

    public RelatedProductOrderItem orderItemId(String orderItemId) {
        this.orderItemId = orderItemId;
        return this;
    }

    @ApiModelProperty(required=true, value="Identifier of the order item where the product was managed")
    @NotNull
    public String getOrderItemId() {
        return this.orderItemId;
    }

    public void setOrderItemId(String orderItemId) {
        this.orderItemId = orderItemId;
    }

    public RelatedProductOrderItem productOrderHref(String productOrderHref) {
        this.productOrderHref = productOrderHref;
        return this;
    }

    @ApiModelProperty(value="Reference of the related entity.")
    public String getProductOrderHref() {
        return this.productOrderHref;
    }

    public void setProductOrderHref(String productOrderHref) {
        this.productOrderHref = productOrderHref;
    }

    public RelatedProductOrderItem productOrderId(String productOrderId) {
        this.productOrderId = productOrderId;
        return this;
    }

    @ApiModelProperty(required=true, value="Unique identifier of a related entity.")
    @NotNull
    public String getProductOrderId() {
        return this.productOrderId;
    }

    public void setProductOrderId(String productOrderId) {
        this.productOrderId = productOrderId;
    }

    public RelatedProductOrderItem role(String role) {
        this.role = role;
        return this;
    }

    @ApiModelProperty(value="role of the product order item for this product")
    public String getRole() {
        return this.role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public RelatedProductOrderItem baseType(String baseType) {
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

    public RelatedProductOrderItem schemaLocation(String schemaLocation) {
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

    public RelatedProductOrderItem type(String type) {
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

    public RelatedProductOrderItem referredType(String referredType) {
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
        RelatedProductOrderItem relatedProductOrderItem = (RelatedProductOrderItem)o;
        return Objects.equals(this.orderItemAction, relatedProductOrderItem.orderItemAction) && Objects.equals(this.orderItemId, relatedProductOrderItem.orderItemId) && Objects.equals(this.productOrderHref, relatedProductOrderItem.productOrderHref) && Objects.equals(this.productOrderId, relatedProductOrderItem.productOrderId) && Objects.equals(this.role, relatedProductOrderItem.role) && Objects.equals(this.baseType, relatedProductOrderItem.baseType) && Objects.equals(this.schemaLocation, relatedProductOrderItem.schemaLocation) && Objects.equals(this.type, relatedProductOrderItem.type) && Objects.equals(this.referredType, relatedProductOrderItem.referredType);
    }

    public int hashCode() {
        return Objects.hash(this.orderItemAction, this.orderItemId, this.productOrderHref, this.productOrderId, this.role, this.baseType, this.schemaLocation, this.type, this.referredType);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class RelatedProductOrderItem {\n");
        sb.append("    orderItemAction: ").append(this.toIndentedString(this.orderItemAction)).append("\n");
        sb.append("    orderItemId: ").append(this.toIndentedString(this.orderItemId)).append("\n");
        sb.append("    productOrderHref: ").append(this.toIndentedString(this.productOrderHref)).append("\n");
        sb.append("    productOrderId: ").append(this.toIndentedString(this.productOrderId)).append("\n");
        sb.append("    role: ").append(this.toIndentedString(this.role)).append("\n");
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

