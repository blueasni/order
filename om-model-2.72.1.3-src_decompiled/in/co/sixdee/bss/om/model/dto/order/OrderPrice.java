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
import in.co.sixdee.bss.om.model.dto.order.BillingAccountRef;
import in.co.sixdee.bss.om.model.dto.order.Price;
import in.co.sixdee.bss.om.model.dto.order.PriceAlteration;
import in.co.sixdee.bss.om.model.dto.order.ProductOfferingPriceRef;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import javax.validation.Valid;

@ApiModel(description="An amount, usually of money, that represents the actual price paid by the Customer for this item or this order")
public class OrderPrice
implements Serializable {
    private static final long serialVersionUID = -928075490639083515L;
    @JsonProperty(value="description")
    private String description = null;
    @JsonProperty(value="name")
    private String name = null;
    @JsonProperty(value="priceType")
    private String priceType;
    @JsonProperty(value="recurringChargePeriod")
    private String recurringChargePeriod = null;
    @JsonProperty(value="unitOfMeasure")
    private String unitOfMeasure = null;
    @JsonProperty(value="overriddenPrice")
    private String overriddenPrice = null;
    @JsonProperty(value="priceCode")
    private String priceCode = null;
    @JsonProperty(value="billingAccount")
    private BillingAccountRef billingAccount = null;
    @JsonProperty(value="price")
    private Price price = null;
    @JsonProperty(value="priceAlteration")
    @Valid
    private List<PriceAlteration> priceAlteration = null;
    @JsonProperty(value="productOfferingPrice")
    private ProductOfferingPriceRef productOfferingPrice = null;
    @JsonProperty(value="@baseType")
    private String baseType = null;
    @JsonProperty(value="@schemaLocation")
    private String schemaLocation = null;
    @JsonProperty(value="@type")
    private String type = null;

    public OrderPrice priceCode(String priceCode) {
        this.priceCode = priceCode;
        return this;
    }

    public String getPriceCode() {
        return this.priceCode;
    }

    public void setPriceCode(String priceCode) {
        this.priceCode = priceCode;
    }

    public OrderPrice overriddenPrice(String overriddenPrice) {
        this.overriddenPrice = overriddenPrice;
        return this;
    }

    public String getOverriddenPrice() {
        return this.overriddenPrice;
    }

    public void setOverriddenPrice(String overriddenPrice) {
        this.overriddenPrice = overriddenPrice;
    }

    public OrderPrice description(String description) {
        this.description = description;
        return this;
    }

    @ApiModelProperty(value="A narrative that explains in detail the semantics of this order item price.")
    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public OrderPrice name(String name) {
        this.name = name;
        return this;
    }

    @ApiModelProperty(value="A short descriptive name such as \"Subscription price\".")
    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public OrderPrice priceType(String priceType) {
        this.priceType = priceType;
        return this;
    }

    @ApiModelProperty(value="A category that describes the price, such as recurring, discount, allowance, penalty, and so forth")
    public String getPriceType() {
        return this.priceType;
    }

    public void setPriceType(String priceType) {
        this.priceType = priceType;
    }

    public OrderPrice recurringChargePeriod(String recurringChargePeriod) {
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

    public OrderPrice unitOfMeasure(String unitOfMeasure) {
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

    public OrderPrice billingAccount(BillingAccountRef billingAccount) {
        this.billingAccount = billingAccount;
        return this;
    }

    @ApiModelProperty(value="A reference to a billing account used for paid the order price charge")
    @Valid
    public BillingAccountRef getBillingAccount() {
        return this.billingAccount;
    }

    public void setBillingAccount(BillingAccountRef billingAccount) {
        this.billingAccount = billingAccount;
    }

    public OrderPrice price(Price price) {
        this.price = price;
        return this;
    }

    @ApiModelProperty(value="a structure used to define price amount")
    @Valid
    public Price getPrice() {
        return this.price;
    }

    public void setPrice(Price price) {
        this.price = price;
    }

    public OrderPrice priceAlteration(List<PriceAlteration> priceAlteration) {
        this.priceAlteration = priceAlteration;
        return this;
    }

    public OrderPrice addPriceAlterationItem(PriceAlteration priceAlterationItem) {
        if (this.priceAlteration == null) {
            this.priceAlteration = new ArrayList<PriceAlteration>();
        }
        this.priceAlteration.add(priceAlterationItem);
        return this;
    }

    @ApiModelProperty(value="a strucuture used to describe a price alteration")
    @Valid
    public List<PriceAlteration> getPriceAlteration() {
        return this.priceAlteration;
    }

    public void setPriceAlteration(List<PriceAlteration> priceAlteration) {
        this.priceAlteration = priceAlteration;
    }

    public OrderPrice productOfferingPrice(ProductOfferingPriceRef productOfferingPrice) {
        this.productOfferingPrice = productOfferingPrice;
        return this;
    }

    @ApiModelProperty(value="An amount, usually of money, that is asked for or allowed when a ProductOffering is bought, rented, or leased. The price is valid for a defined period of time.")
    @Valid
    public ProductOfferingPriceRef getProductOfferingPrice() {
        return this.productOfferingPrice;
    }

    public void setProductOfferingPrice(ProductOfferingPriceRef productOfferingPrice) {
        this.productOfferingPrice = productOfferingPrice;
    }

    public OrderPrice baseType(String baseType) {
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

    public OrderPrice schemaLocation(String schemaLocation) {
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

    public OrderPrice type(String type) {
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
        OrderPrice orderPrice = (OrderPrice)o;
        return Objects.equals(this.description, orderPrice.description) && Objects.equals(this.name, orderPrice.name) && Objects.equals(this.priceType, orderPrice.priceType) && Objects.equals(this.recurringChargePeriod, orderPrice.recurringChargePeriod) && Objects.equals(this.unitOfMeasure, orderPrice.unitOfMeasure) && Objects.equals(this.billingAccount, orderPrice.billingAccount) && Objects.equals(this.price, orderPrice.price) && Objects.equals(this.priceAlteration, orderPrice.priceAlteration) && Objects.equals(this.productOfferingPrice, orderPrice.productOfferingPrice) && Objects.equals(this.baseType, orderPrice.baseType) && Objects.equals(this.schemaLocation, orderPrice.schemaLocation) && Objects.equals(this.type, orderPrice.type);
    }

    public int hashCode() {
        return Objects.hash(this.description, this.name, this.priceType, this.recurringChargePeriod, this.unitOfMeasure, this.billingAccount, this.price, this.priceAlteration, this.productOfferingPrice, this.baseType, this.schemaLocation, this.type);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class OrderPrice {\n");
        sb.append("    description: ").append(this.toIndentedString(this.description)).append("\n");
        sb.append("    name: ").append(this.toIndentedString(this.name)).append("\n");
        sb.append("    priceType: ").append(this.toIndentedString(this.priceType)).append("\n");
        sb.append("    recurringChargePeriod: ").append(this.toIndentedString(this.recurringChargePeriod)).append("\n");
        sb.append("    unitOfMeasure: ").append(this.toIndentedString(this.unitOfMeasure)).append("\n");
        sb.append("    billingAccount: ").append(this.toIndentedString(this.billingAccount)).append("\n");
        sb.append("    price: ").append(this.toIndentedString(this.price)).append("\n");
        sb.append("    priceAlteration: ").append(this.toIndentedString(this.priceAlteration)).append("\n");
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

