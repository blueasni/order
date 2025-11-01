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
import in.co.sixdee.bss.om.model.dto.order.AgreementItemRef;
import in.co.sixdee.bss.om.model.dto.order.BillingAccountRef;
import in.co.sixdee.bss.om.model.dto.order.Characteristic;
import in.co.sixdee.bss.om.model.dto.order.ProductOffering;
import in.co.sixdee.bss.om.model.dto.order.ProductPrice;
import in.co.sixdee.bss.om.model.dto.order.ProductRelationship;
import in.co.sixdee.bss.om.model.dto.order.ProductSpecificationRef;
import in.co.sixdee.bss.om.model.dto.order.ProductStatusType;
import in.co.sixdee.bss.om.model.dto.order.ProductTerm;
import in.co.sixdee.bss.om.model.dto.order.RelatedParty;
import in.co.sixdee.bss.om.model.dto.order.RelatedPlaceRefOrValue;
import in.co.sixdee.bss.om.model.dto.order.RelatedProductOrderItem;
import in.co.sixdee.bss.om.model.dto.order.ResourceRef;
import in.co.sixdee.bss.om.model.dto.order.ServiceRef;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import javax.validation.Valid;

@ApiModel(description="A product to be created defined by value or existing defined by reference. The polymorphic attributes @type, @schemaLocation & @referredType are related to the product entity and not the RelatedProductRefOrValue class itself")
public class ProductRefOrValue
implements Serializable {
    private static final long serialVersionUID = -2281586130528307738L;
    @JsonProperty(value="id")
    private String id = null;
    @JsonProperty(value="href")
    private String href = null;
    @JsonProperty(value="description")
    private String description = null;
    @JsonProperty(value="isBundle")
    private Boolean isBundle = null;
    @JsonProperty(value="isCustomerVisible")
    private Boolean isCustomerVisible = null;
    @JsonProperty(value="name")
    private String name = null;
    @JsonProperty(value="orderDate")
    private OffsetDateTime orderDate = null;
    @JsonProperty(value="productSerialNumber")
    private String productSerialNumber = null;
    @JsonProperty(value="startDate")
    private OffsetDateTime startDate = null;
    @JsonProperty(value="terminationDate")
    private OffsetDateTime terminationDate = null;
    @JsonProperty(value="agreement")
    @Valid
    private List<AgreementItemRef> agreement = null;
    @JsonProperty(value="billingAccount")
    private BillingAccountRef billingAccount = null;
    @JsonProperty(value="place")
    @Valid
    private List<RelatedPlaceRefOrValue> place = null;
    @JsonProperty(value="product")
    @Valid
    private List<ProductRefOrValue> product = null;
    @JsonProperty(value="productCharacteristic")
    @Valid
    private List<Characteristic> productCharacteristic = null;
    @JsonProperty(value="productOffering")
    private ProductOffering productOffering = null;
    @JsonProperty(value="productOrderItem")
    @Valid
    private List<RelatedProductOrderItem> productOrderItem = null;
    @JsonProperty(value="productPrice")
    @Valid
    private List<ProductPrice> productPrice = null;
    @JsonProperty(value="productRelationship")
    @Valid
    private List<ProductRelationship> productRelationship = null;
    @JsonProperty(value="productSpecification")
    private ProductSpecificationRef productSpecification = null;
    @JsonProperty(value="productTerm")
    @Valid
    private List<ProductTerm> productTerm = null;
    @JsonProperty(value="realizingResource")
    @Valid
    private List<ResourceRef> realizingResource = null;
    @JsonProperty(value="realizingService")
    @Valid
    private List<ServiceRef> realizingService = null;
    @JsonProperty(value="relatedParty")
    @Valid
    private List<RelatedParty> relatedParty = null;
    @JsonProperty(value="status")
    private ProductStatusType status = null;
    @JsonProperty(value="@baseType")
    private String baseType = null;
    @JsonProperty(value="@schemaLocation")
    private String schemaLocation = null;
    @JsonProperty(value="@type")
    private String type = null;
    @JsonProperty(value="@referredType")
    private String referredType = null;

    public ProductRefOrValue id(String id) {
        this.id = id;
        return this;
    }

    @ApiModelProperty(value="Unique identifier of the product")
    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public ProductRefOrValue href(String href) {
        this.href = href;
        return this;
    }

    @ApiModelProperty(value="Reference of the product")
    public String getHref() {
        return this.href;
    }

    public void setHref(String href) {
        this.href = href;
    }

    public ProductRefOrValue description(String description) {
        this.description = description;
        return this;
    }

    @ApiModelProperty(value="Is the description of the product. It could be copied from the description of the Product Offering.")
    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public ProductRefOrValue isBundle(Boolean isBundle) {
        this.isBundle = isBundle;
        return this;
    }

    @ApiModelProperty(value="If true, the product is a ProductBundle which is an instantiation of a BundledProductOffering. If false, the product is a ProductComponent which is an instantiation of a SimpleProductOffering.")
    public Boolean isIsBundle() {
        return this.isBundle;
    }

    public void setIsBundle(Boolean isBundle) {
        this.isBundle = isBundle;
    }

    public ProductRefOrValue isCustomerVisible(Boolean isCustomerVisible) {
        this.isCustomerVisible = isCustomerVisible;
        return this;
    }

    @ApiModelProperty(value="If true, the product is visible by the customer.")
    public Boolean isIsCustomerVisible() {
        return this.isCustomerVisible;
    }

    public void setIsCustomerVisible(Boolean isCustomerVisible) {
        this.isCustomerVisible = isCustomerVisible;
    }

    public ProductRefOrValue name(String name) {
        this.name = name;
        return this;
    }

    @ApiModelProperty(value="Name of the product. It could be the same as the name of the product offering")
    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ProductRefOrValue orderDate(OffsetDateTime orderDate) {
        this.orderDate = orderDate;
        return this;
    }

    @ApiModelProperty(value="Is the date when the product was ordered")
    @Valid
    public OffsetDateTime getOrderDate() {
        return this.orderDate;
    }

    public void setOrderDate(OffsetDateTime orderDate) {
        this.orderDate = orderDate;
    }

    public ProductRefOrValue productSerialNumber(String productSerialNumber) {
        this.productSerialNumber = productSerialNumber;
        return this;
    }

    @ApiModelProperty(value="Is the serial number for the product. This is typically applicable to tangible products e.g. Broadband Router.")
    public String getProductSerialNumber() {
        return this.productSerialNumber;
    }

    public void setProductSerialNumber(String productSerialNumber) {
        this.productSerialNumber = productSerialNumber;
    }

    public ProductRefOrValue startDate(OffsetDateTime startDate) {
        this.startDate = startDate;
        return this;
    }

    @ApiModelProperty(value="Is the date from which the product starts")
    @Valid
    public OffsetDateTime getStartDate() {
        return this.startDate;
    }

    public void setStartDate(OffsetDateTime startDate) {
        this.startDate = startDate;
    }

    public ProductRefOrValue terminationDate(OffsetDateTime terminationDate) {
        this.terminationDate = terminationDate;
        return this;
    }

    @ApiModelProperty(value="Is the date when the product was terminated")
    @Valid
    public OffsetDateTime getTerminationDate() {
        return this.terminationDate;
    }

    public void setTerminationDate(OffsetDateTime terminationDate) {
        this.terminationDate = terminationDate;
    }

    public ProductRefOrValue agreement(List<AgreementItemRef> agreement) {
        this.agreement = agreement;
        return this;
    }

    public ProductRefOrValue addAgreementItem(AgreementItemRef agreementItem) {
        if (this.agreement == null) {
            this.agreement = new ArrayList<AgreementItemRef>();
        }
        this.agreement.add(agreementItem);
        return this;
    }

    @ApiModelProperty(value="")
    @Valid
    public List<AgreementItemRef> getAgreement() {
        return this.agreement;
    }

    public void setAgreement(List<AgreementItemRef> agreement) {
        this.agreement = agreement;
    }

    public ProductRefOrValue billingAccount(BillingAccountRef billingAccount) {
        this.billingAccount = billingAccount;
        return this;
    }

    @ApiModelProperty(value="")
    @Valid
    public BillingAccountRef getBillingAccount() {
        return this.billingAccount;
    }

    public void setBillingAccount(BillingAccountRef billingAccount) {
        this.billingAccount = billingAccount;
    }

    public ProductRefOrValue place(List<RelatedPlaceRefOrValue> place) {
        this.place = place;
        return this;
    }

    public ProductRefOrValue addPlaceItem(RelatedPlaceRefOrValue placeItem) {
        if (this.place == null) {
            this.place = new ArrayList<RelatedPlaceRefOrValue>();
        }
        this.place.add(placeItem);
        return this;
    }

    @ApiModelProperty(value="")
    @Valid
    public List<RelatedPlaceRefOrValue> getPlace() {
        return this.place;
    }

    public void setPlace(List<RelatedPlaceRefOrValue> place) {
        this.place = place;
    }

    public ProductRefOrValue product(List<ProductRefOrValue> product) {
        this.product = product;
        return this;
    }

    public ProductRefOrValue addProductItem(ProductRefOrValue productItem) {
        if (this.product == null) {
            this.product = new ArrayList<ProductRefOrValue>();
        }
        this.product.add(productItem);
        return this;
    }

    @ApiModelProperty(value="")
    @Valid
    public List<ProductRefOrValue> getProduct() {
        return this.product;
    }

    public void setProduct(List<ProductRefOrValue> product) {
        this.product = product;
    }

    public ProductRefOrValue productCharacteristic(List<Characteristic> productCharacteristic) {
        this.productCharacteristic = productCharacteristic;
        return this;
    }

    public ProductRefOrValue addProductCharacteristicItem(Characteristic productCharacteristicItem) {
        if (this.productCharacteristic == null) {
            this.productCharacteristic = new ArrayList<Characteristic>();
        }
        this.productCharacteristic.add(productCharacteristicItem);
        return this;
    }

    @ApiModelProperty(value="")
    @Valid
    public List<Characteristic> getProductCharacteristic() {
        return this.productCharacteristic;
    }

    public void setProductCharacteristic(List<Characteristic> productCharacteristic) {
        this.productCharacteristic = productCharacteristic;
    }

    public ProductRefOrValue productOffering(ProductOffering productOffering) {
        this.productOffering = productOffering;
        return this;
    }

    @ApiModelProperty(value="")
    @Valid
    public ProductOffering getProductOffering() {
        return this.productOffering;
    }

    public void setProductOffering(ProductOffering productOffering) {
        this.productOffering = productOffering;
    }

    public ProductRefOrValue productOrderItem(List<RelatedProductOrderItem> productOrderItem) {
        this.productOrderItem = productOrderItem;
        return this;
    }

    public ProductRefOrValue addProductOrderItemItem(RelatedProductOrderItem productOrderItemItem) {
        if (this.productOrderItem == null) {
            this.productOrderItem = new ArrayList<RelatedProductOrderItem>();
        }
        this.productOrderItem.add(productOrderItemItem);
        return this;
    }

    @ApiModelProperty(value="")
    @Valid
    public List<RelatedProductOrderItem> getProductOrderItem() {
        return this.productOrderItem;
    }

    public void setProductOrderItem(List<RelatedProductOrderItem> productOrderItem) {
        this.productOrderItem = productOrderItem;
    }

    public ProductRefOrValue productPrice(List<ProductPrice> productPrice) {
        this.productPrice = productPrice;
        return this;
    }

    public ProductRefOrValue addProductPriceItem(ProductPrice productPriceItem) {
        if (this.productPrice == null) {
            this.productPrice = new ArrayList<ProductPrice>();
        }
        this.productPrice.add(productPriceItem);
        return this;
    }

    @ApiModelProperty(value="")
    @Valid
    public List<ProductPrice> getProductPrice() {
        return this.productPrice;
    }

    public void setProductPrice(List<ProductPrice> productPrice) {
        this.productPrice = productPrice;
    }

    public ProductRefOrValue productRelationship(List<ProductRelationship> productRelationship) {
        this.productRelationship = productRelationship;
        return this;
    }

    public ProductRefOrValue addProductRelationshipItem(ProductRelationship productRelationshipItem) {
        if (this.productRelationship == null) {
            this.productRelationship = new ArrayList<ProductRelationship>();
        }
        this.productRelationship.add(productRelationshipItem);
        return this;
    }

    @ApiModelProperty(value="")
    @Valid
    public List<ProductRelationship> getProductRelationship() {
        return this.productRelationship;
    }

    public void setProductRelationship(List<ProductRelationship> productRelationship) {
        this.productRelationship = productRelationship;
    }

    public ProductRefOrValue productSpecification(ProductSpecificationRef productSpecification) {
        this.productSpecification = productSpecification;
        return this;
    }

    @ApiModelProperty(value="")
    @Valid
    public ProductSpecificationRef getProductSpecification() {
        return this.productSpecification;
    }

    public void setProductSpecification(ProductSpecificationRef productSpecification) {
        this.productSpecification = productSpecification;
    }

    public ProductRefOrValue productTerm(List<ProductTerm> productTerm) {
        this.productTerm = productTerm;
        return this;
    }

    public ProductRefOrValue addProductTermItem(ProductTerm productTermItem) {
        if (this.productTerm == null) {
            this.productTerm = new ArrayList<ProductTerm>();
        }
        this.productTerm.add(productTermItem);
        return this;
    }

    @ApiModelProperty(value="")
    @Valid
    public List<ProductTerm> getProductTerm() {
        return this.productTerm;
    }

    public void setProductTerm(List<ProductTerm> productTerm) {
        this.productTerm = productTerm;
    }

    public ProductRefOrValue realizingResource(List<ResourceRef> realizingResource) {
        this.realizingResource = realizingResource;
        return this;
    }

    public ProductRefOrValue addRealizingResourceItem(ResourceRef realizingResourceItem) {
        if (this.realizingResource == null) {
            this.realizingResource = new ArrayList<ResourceRef>();
        }
        this.realizingResource.add(realizingResourceItem);
        return this;
    }

    @ApiModelProperty(value="")
    @Valid
    public List<ResourceRef> getRealizingResource() {
        return this.realizingResource;
    }

    public void setRealizingResource(List<ResourceRef> realizingResource) {
        this.realizingResource = realizingResource;
    }

    public ProductRefOrValue realizingService(List<ServiceRef> realizingService) {
        this.realizingService = realizingService;
        return this;
    }

    public ProductRefOrValue addRealizingServiceItem(ServiceRef realizingServiceItem) {
        if (this.realizingService == null) {
            this.realizingService = new ArrayList<ServiceRef>();
        }
        this.realizingService.add(realizingServiceItem);
        return this;
    }

    @ApiModelProperty(value="")
    @Valid
    public List<ServiceRef> getRealizingService() {
        return this.realizingService;
    }

    public void setRealizingService(List<ServiceRef> realizingService) {
        this.realizingService = realizingService;
    }

    public ProductRefOrValue relatedParty(List<RelatedParty> relatedParty) {
        this.relatedParty = relatedParty;
        return this;
    }

    public ProductRefOrValue addRelatedPartyItem(RelatedParty relatedPartyItem) {
        if (this.relatedParty == null) {
            this.relatedParty = new ArrayList<RelatedParty>();
        }
        this.relatedParty.add(relatedPartyItem);
        return this;
    }

    @ApiModelProperty(value="")
    @Valid
    public List<RelatedParty> getRelatedParty() {
        return this.relatedParty;
    }

    public void setRelatedParty(List<RelatedParty> relatedParty) {
        this.relatedParty = relatedParty;
    }

    public ProductRefOrValue status(ProductStatusType status) {
        this.status = status;
        return this;
    }

    @ApiModelProperty(value="Is the lifecycle status of the product.")
    @Valid
    public ProductStatusType getStatus() {
        return this.status;
    }

    public void setStatus(ProductStatusType status) {
        this.status = status;
    }

    public ProductRefOrValue baseType(String baseType) {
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

    public ProductRefOrValue schemaLocation(String schemaLocation) {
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

    public ProductRefOrValue type(String type) {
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

    public ProductRefOrValue referredType(String referredType) {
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
        ProductRefOrValue productRefOrValue = (ProductRefOrValue)o;
        return Objects.equals(this.id, productRefOrValue.id) && Objects.equals(this.href, productRefOrValue.href) && Objects.equals(this.description, productRefOrValue.description) && Objects.equals(this.isBundle, productRefOrValue.isBundle) && Objects.equals(this.isCustomerVisible, productRefOrValue.isCustomerVisible) && Objects.equals(this.name, productRefOrValue.name) && Objects.equals(this.orderDate, productRefOrValue.orderDate) && Objects.equals(this.productSerialNumber, productRefOrValue.productSerialNumber) && Objects.equals(this.startDate, productRefOrValue.startDate) && Objects.equals(this.terminationDate, productRefOrValue.terminationDate) && Objects.equals(this.agreement, productRefOrValue.agreement) && Objects.equals(this.billingAccount, productRefOrValue.billingAccount) && Objects.equals(this.place, productRefOrValue.place) && Objects.equals(this.product, productRefOrValue.product) && Objects.equals(this.productCharacteristic, productRefOrValue.productCharacteristic) && Objects.equals(this.productOffering, productRefOrValue.productOffering) && Objects.equals(this.productOrderItem, productRefOrValue.productOrderItem) && Objects.equals(this.productPrice, productRefOrValue.productPrice) && Objects.equals(this.productRelationship, productRefOrValue.productRelationship) && Objects.equals(this.productSpecification, productRefOrValue.productSpecification) && Objects.equals(this.productTerm, productRefOrValue.productTerm) && Objects.equals(this.realizingResource, productRefOrValue.realizingResource) && Objects.equals(this.realizingService, productRefOrValue.realizingService) && Objects.equals(this.relatedParty, productRefOrValue.relatedParty) && Objects.equals((Object)this.status, (Object)productRefOrValue.status) && Objects.equals(this.baseType, productRefOrValue.baseType) && Objects.equals(this.schemaLocation, productRefOrValue.schemaLocation) && Objects.equals(this.type, productRefOrValue.type) && Objects.equals(this.referredType, productRefOrValue.referredType);
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.id, this.href, this.description, this.isBundle, this.isCustomerVisible, this.name, this.orderDate, this.productSerialNumber, this.startDate, this.terminationDate, this.agreement, this.billingAccount, this.place, this.product, this.productCharacteristic, this.productOffering, this.productOrderItem, this.productPrice, this.productRelationship, this.productSpecification, this.productTerm, this.realizingResource, this.realizingService, this.relatedParty, this.status, this.baseType, this.schemaLocation, this.type, this.referredType});
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ProductRefOrValue {\n");
        sb.append("    id: ").append(this.toIndentedString(this.id)).append("\n");
        sb.append("    href: ").append(this.toIndentedString(this.href)).append("\n");
        sb.append("    description: ").append(this.toIndentedString(this.description)).append("\n");
        sb.append("    isBundle: ").append(this.toIndentedString(this.isBundle)).append("\n");
        sb.append("    isCustomerVisible: ").append(this.toIndentedString(this.isCustomerVisible)).append("\n");
        sb.append("    name: ").append(this.toIndentedString(this.name)).append("\n");
        sb.append("    orderDate: ").append(this.toIndentedString(this.orderDate)).append("\n");
        sb.append("    productSerialNumber: ").append(this.toIndentedString(this.productSerialNumber)).append("\n");
        sb.append("    startDate: ").append(this.toIndentedString(this.startDate)).append("\n");
        sb.append("    terminationDate: ").append(this.toIndentedString(this.terminationDate)).append("\n");
        sb.append("    agreement: ").append(this.toIndentedString(this.agreement)).append("\n");
        sb.append("    billingAccount: ").append(this.toIndentedString(this.billingAccount)).append("\n");
        sb.append("    place: ").append(this.toIndentedString(this.place)).append("\n");
        sb.append("    product: ").append(this.toIndentedString(this.product)).append("\n");
        sb.append("    productCharacteristic: ").append(this.toIndentedString(this.productCharacteristic)).append("\n");
        sb.append("    productOffering: ").append(this.toIndentedString(this.productOffering)).append("\n");
        sb.append("    productOrderItem: ").append(this.toIndentedString(this.productOrderItem)).append("\n");
        sb.append("    productPrice: ").append(this.toIndentedString(this.productPrice)).append("\n");
        sb.append("    productRelationship: ").append(this.toIndentedString(this.productRelationship)).append("\n");
        sb.append("    productSpecification: ").append(this.toIndentedString(this.productSpecification)).append("\n");
        sb.append("    productTerm: ").append(this.toIndentedString(this.productTerm)).append("\n");
        sb.append("    realizingResource: ").append(this.toIndentedString(this.realizingResource)).append("\n");
        sb.append("    realizingService: ").append(this.toIndentedString(this.realizingService)).append("\n");
        sb.append("    relatedParty: ").append(this.toIndentedString(this.relatedParty)).append("\n");
        sb.append("    status: ").append(this.toIndentedString((Object)this.status)).append("\n");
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

