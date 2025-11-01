/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  io.swagger.annotations.ApiModel
 *  io.swagger.annotations.ApiModelProperty
 *  javax.validation.Valid
 *  javax.validation.constraints.NotNull
 */
package in.co.sixdee.bss.om.model.dto.order;

import com.fasterxml.jackson.annotation.JsonProperty;
import in.co.sixdee.bss.om.model.dto.order.Price;
import in.co.sixdee.bss.om.model.dto.order.ProductOfferingPriceRef;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;
import java.util.Objects;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;

@ApiModel(description="Is an amount, usually of money, that modifies the price charged for an order item.")
public class PriceAlteration
implements Serializable {
    private static final long serialVersionUID = -5226177370903032891L;
    @JsonProperty(value="applicationDuration")
    private Integer applicationDuration = null;
    @JsonProperty(value="description")
    private String description = null;
    @JsonProperty(value="name")
    private String name = null;
    @JsonProperty(value="priceType")
    private String priceType = null;
    @JsonProperty(value="priority")
    private Integer priority = null;
    @JsonProperty(value="recurringChargePeriod")
    private String recurringChargePeriod = null;
    @JsonProperty(value="unitOfMeasure")
    private String unitOfMeasure = null;
    @JsonProperty(value="price")
    private Price price = null;
    @JsonProperty(value="productOfferingPrice")
    private ProductOfferingPriceRef productOfferingPrice = null;
    @JsonProperty(value="@baseType")
    private String baseType = null;
    @JsonProperty(value="@schemaLocation")
    private String schemaLocation = null;
    @JsonProperty(value="@type")
    private String type = null;

    public PriceAlteration applicationDuration(Integer applicationDuration) {
        this.applicationDuration = applicationDuration;
        return this;
    }

    @ApiModelProperty(value="Duration during which the alteration applies on the order item price (for instance 2 months free of charge for the recurring charge)")
    public Integer getApplicationDuration() {
        return this.applicationDuration;
    }

    public void setApplicationDuration(Integer applicationDuration) {
        this.applicationDuration = applicationDuration;
    }

    public PriceAlteration description(String description) {
        this.description = description;
        return this;
    }

    @ApiModelProperty(value="A narrative that explains in detail the semantics of this order item price alteration")
    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public PriceAlteration name(String name) {
        this.name = name;
        return this;
    }

    @ApiModelProperty(value="Name of the order item price alteration")
    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public PriceAlteration priceType(String priceType) {
        this.priceType = priceType;
        return this;
    }

    @ApiModelProperty(required=true, value="A category that describes the price such as recurring, one time and usage.")
    @NotNull
    public String getPriceType() {
        return this.priceType;
    }

    public void setPriceType(String priceType) {
        this.priceType = priceType;
    }

    public PriceAlteration priority(Integer priority) {
        this.priority = priority;
        return this;
    }

    @ApiModelProperty(value="Priority level for applying this alteration among all the defined alterations on the order item price")
    public Integer getPriority() {
        return this.priority;
    }

    public void setPriority(Integer priority) {
        this.priority = priority;
    }

    public PriceAlteration recurringChargePeriod(String recurringChargePeriod) {
        this.recurringChargePeriod = recurringChargePeriod;
        return this;
    }

    @ApiModelProperty(value="Could be month, week...")
    public String getRecurringChargePeriod() {
        return this.recurringChargePeriod;
    }

    public void setRecurringChargePeriod(String recurringChargePeriod) {
        this.recurringChargePeriod = recurringChargePeriod;
    }

    public PriceAlteration unitOfMeasure(String unitOfMeasure) {
        this.unitOfMeasure = unitOfMeasure;
        return this;
    }

    @ApiModelProperty(value="Could be minutes, GB...")
    public String getUnitOfMeasure() {
        return this.unitOfMeasure;
    }

    public void setUnitOfMeasure(String unitOfMeasure) {
        this.unitOfMeasure = unitOfMeasure;
    }

    public PriceAlteration price(Price price) {
        this.price = price;
        return this;
    }

    @ApiModelProperty(required=true, value="")
    @NotNull
    @Valid
    public Price getPrice() {
        return this.price;
    }

    public void setPrice(Price price) {
        this.price = price;
    }

    public PriceAlteration productOfferingPrice(ProductOfferingPriceRef productOfferingPrice) {
        this.productOfferingPrice = productOfferingPrice;
        return this;
    }

    @ApiModelProperty(value="")
    @Valid
    public ProductOfferingPriceRef getProductOfferingPrice() {
        return this.productOfferingPrice;
    }

    public void setProductOfferingPrice(ProductOfferingPriceRef productOfferingPrice) {
        this.productOfferingPrice = productOfferingPrice;
    }

    public PriceAlteration baseType(String baseType) {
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

    public PriceAlteration schemaLocation(String schemaLocation) {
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

    public PriceAlteration type(String type) {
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
        PriceAlteration priceAlteration = (PriceAlteration)o;
        return Objects.equals(this.applicationDuration, priceAlteration.applicationDuration) && Objects.equals(this.description, priceAlteration.description) && Objects.equals(this.name, priceAlteration.name) && Objects.equals(this.priceType, priceAlteration.priceType) && Objects.equals(this.priority, priceAlteration.priority) && Objects.equals(this.recurringChargePeriod, priceAlteration.recurringChargePeriod) && Objects.equals(this.unitOfMeasure, priceAlteration.unitOfMeasure) && Objects.equals(this.price, priceAlteration.price) && Objects.equals(this.productOfferingPrice, priceAlteration.productOfferingPrice) && Objects.equals(this.baseType, priceAlteration.baseType) && Objects.equals(this.schemaLocation, priceAlteration.schemaLocation) && Objects.equals(this.type, priceAlteration.type);
    }

    public int hashCode() {
        return Objects.hash(this.applicationDuration, this.description, this.name, this.priceType, this.priority, this.recurringChargePeriod, this.unitOfMeasure, this.price, this.productOfferingPrice, this.baseType, this.schemaLocation, this.type);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class PriceAlteration {\n");
        sb.append("    applicationDuration: ").append(this.toIndentedString(this.applicationDuration)).append("\n");
        sb.append("    description: ").append(this.toIndentedString(this.description)).append("\n");
        sb.append("    name: ").append(this.toIndentedString(this.name)).append("\n");
        sb.append("    priceType: ").append(this.toIndentedString(this.priceType)).append("\n");
        sb.append("    priority: ").append(this.toIndentedString(this.priority)).append("\n");
        sb.append("    recurringChargePeriod: ").append(this.toIndentedString(this.recurringChargePeriod)).append("\n");
        sb.append("    unitOfMeasure: ").append(this.toIndentedString(this.unitOfMeasure)).append("\n");
        sb.append("    price: ").append(this.toIndentedString(this.price)).append("\n");
        sb.append("    productOfferingPrice: ").append(this.toIndentedString(this.productOfferingPrice)).append("\n");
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

