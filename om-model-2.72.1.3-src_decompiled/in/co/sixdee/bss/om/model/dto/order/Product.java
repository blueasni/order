/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 */
package in.co.sixdee.bss.om.model.dto.order;

import in.co.sixdee.bss.om.model.dto.order.AgreementItemRef;
import in.co.sixdee.bss.om.model.dto.order.BillingAccountRef;
import in.co.sixdee.bss.om.model.dto.order.Characteristic;
import in.co.sixdee.bss.om.model.dto.order.ProductOffering;
import in.co.sixdee.bss.om.model.dto.order.ProductPrice;
import in.co.sixdee.bss.om.model.dto.order.ProductRefOrValue;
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
import java.io.Serializable;
import java.time.OffsetDateTime;
import java.util.List;

@ApiModel(description="A product offering procured by a customer or other interested party playing a party role. A product is realized as one or more service(s) and / or resource(s).")
public class Product
implements Serializable {
    private static final long serialVersionUID = -7040305606103837505L;
    private String id;
    private String href;
    private String description;
    private Boolean isBundle;
    private Boolean isCustomerVisible;
    private String name;
    private OffsetDateTime orderDate;
    private String productSerialNumber;
    private OffsetDateTime startDate;
    private OffsetDateTime terminationDate;
    private List<AgreementItemRef> agreement;
    private BillingAccountRef billingAccount;
    private List<RelatedPlaceRefOrValue> place;
    private List<ProductRefOrValue> product;
    private List<Characteristic> productCharacteristic;
    private ProductOffering productOffering;
    private List<RelatedProductOrderItem> productOrderItem;
    private List<ProductPrice> productPrice;
    private List<ProductRelationship> productRelationship;
    private ProductSpecificationRef productSpecification;
    private List<ProductTerm> productTerm;
    private List<ResourceRef> realizingResource;
    private List<ServiceRef> realizingService;
    private List<RelatedParty> relatedParty;
    private ProductStatusType status;
    private String baseType;
    private String schemaLocation;
    private String type;

    public String getId() {
        return this.id;
    }

    public String getHref() {
        return this.href;
    }

    public String getDescription() {
        return this.description;
    }

    public Boolean getIsBundle() {
        return this.isBundle;
    }

    public Boolean getIsCustomerVisible() {
        return this.isCustomerVisible;
    }

    public String getName() {
        return this.name;
    }

    public OffsetDateTime getOrderDate() {
        return this.orderDate;
    }

    public String getProductSerialNumber() {
        return this.productSerialNumber;
    }

    public OffsetDateTime getStartDate() {
        return this.startDate;
    }

    public OffsetDateTime getTerminationDate() {
        return this.terminationDate;
    }

    public List<AgreementItemRef> getAgreement() {
        return this.agreement;
    }

    public BillingAccountRef getBillingAccount() {
        return this.billingAccount;
    }

    public List<RelatedPlaceRefOrValue> getPlace() {
        return this.place;
    }

    public List<ProductRefOrValue> getProduct() {
        return this.product;
    }

    public List<Characteristic> getProductCharacteristic() {
        return this.productCharacteristic;
    }

    public ProductOffering getProductOffering() {
        return this.productOffering;
    }

    public List<RelatedProductOrderItem> getProductOrderItem() {
        return this.productOrderItem;
    }

    public List<ProductPrice> getProductPrice() {
        return this.productPrice;
    }

    public List<ProductRelationship> getProductRelationship() {
        return this.productRelationship;
    }

    public ProductSpecificationRef getProductSpecification() {
        return this.productSpecification;
    }

    public List<ProductTerm> getProductTerm() {
        return this.productTerm;
    }

    public List<ResourceRef> getRealizingResource() {
        return this.realizingResource;
    }

    public List<ServiceRef> getRealizingService() {
        return this.realizingService;
    }

    public List<RelatedParty> getRelatedParty() {
        return this.relatedParty;
    }

    public ProductStatusType getStatus() {
        return this.status;
    }

    public String getBaseType() {
        return this.baseType;
    }

    public String getSchemaLocation() {
        return this.schemaLocation;
    }

    public String getType() {
        return this.type;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setHref(String href) {
        this.href = href;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setIsBundle(Boolean isBundle) {
        this.isBundle = isBundle;
    }

    public void setIsCustomerVisible(Boolean isCustomerVisible) {
        this.isCustomerVisible = isCustomerVisible;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setOrderDate(OffsetDateTime orderDate) {
        this.orderDate = orderDate;
    }

    public void setProductSerialNumber(String productSerialNumber) {
        this.productSerialNumber = productSerialNumber;
    }

    public void setStartDate(OffsetDateTime startDate) {
        this.startDate = startDate;
    }

    public void setTerminationDate(OffsetDateTime terminationDate) {
        this.terminationDate = terminationDate;
    }

    public void setAgreement(List<AgreementItemRef> agreement) {
        this.agreement = agreement;
    }

    public void setBillingAccount(BillingAccountRef billingAccount) {
        this.billingAccount = billingAccount;
    }

    public void setPlace(List<RelatedPlaceRefOrValue> place) {
        this.place = place;
    }

    public void setProduct(List<ProductRefOrValue> product) {
        this.product = product;
    }

    public void setProductCharacteristic(List<Characteristic> productCharacteristic) {
        this.productCharacteristic = productCharacteristic;
    }

    public void setProductOffering(ProductOffering productOffering) {
        this.productOffering = productOffering;
    }

    public void setProductOrderItem(List<RelatedProductOrderItem> productOrderItem) {
        this.productOrderItem = productOrderItem;
    }

    public void setProductPrice(List<ProductPrice> productPrice) {
        this.productPrice = productPrice;
    }

    public void setProductRelationship(List<ProductRelationship> productRelationship) {
        this.productRelationship = productRelationship;
    }

    public void setProductSpecification(ProductSpecificationRef productSpecification) {
        this.productSpecification = productSpecification;
    }

    public void setProductTerm(List<ProductTerm> productTerm) {
        this.productTerm = productTerm;
    }

    public void setRealizingResource(List<ResourceRef> realizingResource) {
        this.realizingResource = realizingResource;
    }

    public void setRealizingService(List<ServiceRef> realizingService) {
        this.realizingService = realizingService;
    }

    public void setRelatedParty(List<RelatedParty> relatedParty) {
        this.relatedParty = relatedParty;
    }

    public void setStatus(ProductStatusType status) {
        this.status = status;
    }

    public void setBaseType(String baseType) {
        this.baseType = baseType;
    }

    public void setSchemaLocation(String schemaLocation) {
        this.schemaLocation = schemaLocation;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String toString() {
        return "Product(id=" + this.getId() + ", href=" + this.getHref() + ", description=" + this.getDescription() + ", isBundle=" + this.getIsBundle() + ", isCustomerVisible=" + this.getIsCustomerVisible() + ", name=" + this.getName() + ", orderDate=" + this.getOrderDate() + ", productSerialNumber=" + this.getProductSerialNumber() + ", startDate=" + this.getStartDate() + ", terminationDate=" + this.getTerminationDate() + ", agreement=" + this.getAgreement() + ", billingAccount=" + this.getBillingAccount() + ", place=" + this.getPlace() + ", product=" + this.getProduct() + ", productCharacteristic=" + this.getProductCharacteristic() + ", productOffering=" + this.getProductOffering() + ", productOrderItem=" + this.getProductOrderItem() + ", productPrice=" + this.getProductPrice() + ", productRelationship=" + this.getProductRelationship() + ", productSpecification=" + this.getProductSpecification() + ", productTerm=" + this.getProductTerm() + ", realizingResource=" + this.getRealizingResource() + ", realizingService=" + this.getRealizingService() + ", relatedParty=" + this.getRelatedParty() + ", status=" + (Object)((Object)this.getStatus()) + ", baseType=" + this.getBaseType() + ", schemaLocation=" + this.getSchemaLocation() + ", type=" + this.getType() + ")";
    }
}

