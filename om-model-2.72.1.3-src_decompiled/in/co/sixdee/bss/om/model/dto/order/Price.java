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
import in.co.sixdee.bss.om.model.dto.order.Money;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;
import java.util.Objects;
import javax.validation.Valid;

@ApiModel(description="Provides all amounts (tax included, duty free, tax rate), used currency and percentage to apply for Price Alteration.")
public class Price
implements Serializable {
    private static final long serialVersionUID = 5821233587122366921L;
    @JsonProperty(value="percentage")
    private Float percentage = null;
    @JsonProperty(value="taxRate")
    private Float taxRate = null;
    @JsonProperty(value="dutyFreeAmount")
    private Money dutyFreeAmount = null;
    @JsonProperty(value="taxIncludedAmount")
    private Money taxIncludedAmount = null;
    @JsonProperty(value="@baseType")
    private String baseType = null;
    @JsonProperty(value="@schemaLocation")
    private String schemaLocation = null;
    @JsonProperty(value="@type")
    private String type = null;
    @JsonProperty(value="totalAmount")
    private Money totalAmount = null;

    public Price percentage(Float percentage) {
        this.percentage = percentage;
        return this;
    }

    @ApiModelProperty(value="Percentage to apply for ProdOfferPriceAlteration")
    public Float getPercentage() {
        return this.percentage;
    }

    public void setPercentage(Float percentage) {
        this.percentage = percentage;
    }

    public Price taxRate(Float taxRate) {
        this.taxRate = taxRate;
        return this;
    }

    @ApiModelProperty(value="Tax rate")
    public Float getTaxRate() {
        return this.taxRate;
    }

    public void setTaxRate(Float taxRate) {
        this.taxRate = taxRate;
    }

    public Price dutyFreeAmount(Money dutyFreeAmount) {
        this.dutyFreeAmount = dutyFreeAmount;
        return this;
    }

    @ApiModelProperty(value="All taxes excluded amount (expressed in the given currency)")
    @Valid
    public Money getDutyFreeAmount() {
        return this.dutyFreeAmount;
    }

    public void setDutyFreeAmount(Money dutyFreeAmount) {
        this.dutyFreeAmount = dutyFreeAmount;
    }

    public Price taxIncludedAmount(Money taxIncludedAmount) {
        this.taxIncludedAmount = taxIncludedAmount;
        return this;
    }

    @ApiModelProperty(value="All taxes included amount (expressed in the given currency)")
    @Valid
    public Money getTaxIncludedAmount() {
        return this.taxIncludedAmount;
    }

    public void setTaxIncludedAmount(Money taxIncludedAmount) {
        this.taxIncludedAmount = taxIncludedAmount;
    }

    public Price baseType(String baseType) {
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

    public Price schemaLocation(String schemaLocation) {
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

    public Price type(String type) {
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
        Price price = (Price)o;
        return Objects.equals(this.percentage, price.percentage) && Objects.equals(this.taxRate, price.taxRate) && Objects.equals(this.dutyFreeAmount, price.dutyFreeAmount) && Objects.equals(this.taxIncludedAmount, price.taxIncludedAmount) && Objects.equals(this.baseType, price.baseType) && Objects.equals(this.schemaLocation, price.schemaLocation) && Objects.equals(this.type, price.type);
    }

    public int hashCode() {
        return Objects.hash(this.percentage, this.taxRate, this.dutyFreeAmount, this.taxIncludedAmount, this.baseType, this.schemaLocation, this.type);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class Price {\n");
        sb.append("    percentage: ").append(this.toIndentedString(this.percentage)).append("\n");
        sb.append("    taxRate: ").append(this.toIndentedString(this.taxRate)).append("\n");
        sb.append("    dutyFreeAmount: ").append(this.toIndentedString(this.dutyFreeAmount)).append("\n");
        sb.append("    taxIncludedAmount: ").append(this.toIndentedString(this.taxIncludedAmount)).append("\n");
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

    public Money getTotalAmount() {
        return this.totalAmount;
    }

    @JsonProperty(value="totalAmount")
    public void setTotalAmount(Money totalAmount) {
        this.totalAmount = totalAmount;
    }
}

