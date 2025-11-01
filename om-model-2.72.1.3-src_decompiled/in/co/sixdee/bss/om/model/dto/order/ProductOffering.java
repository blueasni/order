/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 *  io.swagger.annotations.ApiModelProperty
 */
package in.co.sixdee.bss.om.model.dto.order;

import in.co.sixdee.bss.om.model.dto.order.EligibilityOffers;
import in.co.sixdee.bss.om.model.dto.order.ProductOfferGroup;
import in.co.sixdee.bss.om.model.dto.order.ProductOfferingPrice;
import in.co.sixdee.bss.om.model.dto.order.ProductSpecification;
import in.co.sixdee.bss.om.model.dto.order.Subscription;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;
import java.util.List;

@ApiModel(description="ProductOffering reference. A product offering represents entities that are orderable from the provider of the catalog, this resource includes pricing information.")
public class ProductOffering
implements Serializable {
    private static final long serialVersionUID = -6263633278962209347L;
    @ApiModelProperty(required=true, value="Unique identifier of a related entity.")
    private String id;
    @ApiModelProperty(value="Reference of the related entity.")
    private String href;
    @ApiModelProperty(value="Name of the related entity.")
    private String name;
    @ApiModelProperty(value="Version of the related entity.")
    private String versionNo;
    @ApiModelProperty(value="")
    private ProductSpecification productSpecification;
    @ApiModelProperty(value="")
    private List<ProductOfferingPrice> productOfferingPrice;
    private List<EligibilityOffers> eligibilityOffers;
    private EligibilityOffers.PoStatus eligibilityType;
    private String poId;
    private ProductOfferGroup productOfferGroup;
    private List<ProductSpecification> productSpecifications;
    private EligibilityOffers.PoStatus poStatus;
    private Subscription subscription;
    @ApiModelProperty(value="Content Provider Id.")
    private String partner;
    private String marketingDescription;
    private String description;
    private List<ProductOffering> success;
    private List<ProductSubType> productSubType;

    public String getId() {
        return this.id;
    }

    public String getHref() {
        return this.href;
    }

    public String getName() {
        return this.name;
    }

    public String getVersionNo() {
        return this.versionNo;
    }

    public ProductSpecification getProductSpecification() {
        return this.productSpecification;
    }

    public List<ProductOfferingPrice> getProductOfferingPrice() {
        return this.productOfferingPrice;
    }

    public List<EligibilityOffers> getEligibilityOffers() {
        return this.eligibilityOffers;
    }

    public EligibilityOffers.PoStatus getEligibilityType() {
        return this.eligibilityType;
    }

    public String getPoId() {
        return this.poId;
    }

    public ProductOfferGroup getProductOfferGroup() {
        return this.productOfferGroup;
    }

    public List<ProductSpecification> getProductSpecifications() {
        return this.productSpecifications;
    }

    public EligibilityOffers.PoStatus getPoStatus() {
        return this.poStatus;
    }

    public Subscription getSubscription() {
        return this.subscription;
    }

    public String getPartner() {
        return this.partner;
    }

    public String getMarketingDescription() {
        return this.marketingDescription;
    }

    public String getDescription() {
        return this.description;
    }

    public List<ProductOffering> getSuccess() {
        return this.success;
    }

    public List<ProductSubType> getProductSubType() {
        return this.productSubType;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setHref(String href) {
        this.href = href;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setVersionNo(String versionNo) {
        this.versionNo = versionNo;
    }

    public void setProductSpecification(ProductSpecification productSpecification) {
        this.productSpecification = productSpecification;
    }

    public void setProductOfferingPrice(List<ProductOfferingPrice> productOfferingPrice) {
        this.productOfferingPrice = productOfferingPrice;
    }

    public void setEligibilityOffers(List<EligibilityOffers> eligibilityOffers) {
        this.eligibilityOffers = eligibilityOffers;
    }

    public void setEligibilityType(EligibilityOffers.PoStatus eligibilityType) {
        this.eligibilityType = eligibilityType;
    }

    public void setPoId(String poId) {
        this.poId = poId;
    }

    public void setProductOfferGroup(ProductOfferGroup productOfferGroup) {
        this.productOfferGroup = productOfferGroup;
    }

    public void setProductSpecifications(List<ProductSpecification> productSpecifications) {
        this.productSpecifications = productSpecifications;
    }

    public void setPoStatus(EligibilityOffers.PoStatus poStatus) {
        this.poStatus = poStatus;
    }

    public void setSubscription(Subscription subscription) {
        this.subscription = subscription;
    }

    public void setPartner(String partner) {
        this.partner = partner;
    }

    public void setMarketingDescription(String marketingDescription) {
        this.marketingDescription = marketingDescription;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setSuccess(List<ProductOffering> success) {
        this.success = success;
    }

    public void setProductSubType(List<ProductSubType> productSubType) {
        this.productSubType = productSubType;
    }

    public String toString() {
        return "ProductOffering(id=" + this.getId() + ", href=" + this.getHref() + ", name=" + this.getName() + ", versionNo=" + this.getVersionNo() + ", productSpecification=" + this.getProductSpecification() + ", productOfferingPrice=" + this.getProductOfferingPrice() + ", eligibilityOffers=" + this.getEligibilityOffers() + ", eligibilityType=" + this.getEligibilityType() + ", poId=" + this.getPoId() + ", productOfferGroup=" + this.getProductOfferGroup() + ", productSpecifications=" + this.getProductSpecifications() + ", poStatus=" + this.getPoStatus() + ", subscription=" + this.getSubscription() + ", partner=" + this.getPartner() + ", marketingDescription=" + this.getMarketingDescription() + ", description=" + this.getDescription() + ", success=" + this.getSuccess() + ", productSubType=" + this.getProductSubType() + ")";
    }

    public static class ProductSubType
    implements Serializable {
        private static final long serialVersionUID = 1L;
        private String id;
        private String name;

        public String getId() {
            return this.id;
        }

        public String getName() {
            return this.name;
        }

        public void setId(String id) {
            this.id = id;
        }

        public void setName(String name) {
            this.name = name;
        }

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof ProductSubType)) {
                return false;
            }
            ProductSubType other = (ProductSubType)o;
            if (!other.canEqual(this)) {
                return false;
            }
            String this$id = this.getId();
            String other$id = other.getId();
            if (this$id == null ? other$id != null : !this$id.equals(other$id)) {
                return false;
            }
            String this$name = this.getName();
            String other$name = other.getName();
            return !(this$name == null ? other$name != null : !this$name.equals(other$name));
        }

        protected boolean canEqual(Object other) {
            return other instanceof ProductSubType;
        }

        public int hashCode() {
            int PRIME = 59;
            int result = 1;
            String $id = this.getId();
            result = result * 59 + ($id == null ? 43 : $id.hashCode());
            String $name = this.getName();
            result = result * 59 + ($name == null ? 43 : $name.hashCode());
            return result;
        }

        public String toString() {
            return "ProductOffering.ProductSubType(id=" + this.getId() + ", name=" + this.getName() + ")";
        }
    }
}

