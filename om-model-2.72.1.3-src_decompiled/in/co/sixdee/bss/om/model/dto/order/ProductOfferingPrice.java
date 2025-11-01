/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 *  io.swagger.annotations.ApiModelProperty
 */
package in.co.sixdee.bss.om.model.dto.order;

import in.co.sixdee.bss.om.model.dto.order.PriceCategory;
import in.co.sixdee.bss.om.model.dto.order.PriceEntity;
import in.co.sixdee.bss.om.model.dto.order.UPCTiers;
import in.co.sixdee.bss.om.model.dto.order.UpcFrequency;
import in.co.sixdee.bss.om.model.dto.order.ValidFor;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;
import java.util.List;

@ApiModel(description="ProductPriceOffering reference. An amount, usually of money, that is asked for or allowed when a ProductOffering is bought, rented, or leased")
public class ProductOfferingPrice
implements Serializable {
    private static final long serialVersionUID = -8404126352351088702L;
    @ApiModelProperty(required=true, value="Unique identifier of a related entity.")
    private String id;
    @ApiModelProperty(value="Reference of the related entity.")
    private String href;
    @ApiModelProperty(value="Name of the related entity.")
    private String name;
    @ApiModelProperty(value="description of the related entity.")
    private String description;
    @ApiModelProperty(value="")
    private PopType popType;
    @ApiModelProperty(value="")
    private String factor;
    @ApiModelProperty(value="")
    private String prorataEnable;
    @ApiModelProperty(value="")
    private String prorataEnabledInSuspension;
    @ApiModelProperty(value="")
    private String prorataEnabledInTermination;
    @ApiModelProperty(value="")
    private String prorataEnabledInPlanChange;
    @ApiModelProperty(value="")
    private String prorataEnabledInActivation;
    @ApiModelProperty(value="")
    private ValidFor validFor;
    @ApiModelProperty(value="")
    private PriceEntity priceDetail;
    private String price;
    private PriceCategory priceCategory;
    private String versionNo;
    private UpcFrequency priceFrequency;
    private PriceType priceType;
    private PriceMode priceMode;
    private PriceCode priceCode;
    private PriceFrequency frequency;
    private String tierbased;
    private List<UPCTiers> tiers;

    public String getId() {
        return this.id;
    }

    public String getHref() {
        return this.href;
    }

    public String getName() {
        return this.name;
    }

    public String getDescription() {
        return this.description;
    }

    public PopType getPopType() {
        return this.popType;
    }

    public String getFactor() {
        return this.factor;
    }

    public String getProrataEnable() {
        return this.prorataEnable;
    }

    public String getProrataEnabledInSuspension() {
        return this.prorataEnabledInSuspension;
    }

    public String getProrataEnabledInTermination() {
        return this.prorataEnabledInTermination;
    }

    public String getProrataEnabledInPlanChange() {
        return this.prorataEnabledInPlanChange;
    }

    public String getProrataEnabledInActivation() {
        return this.prorataEnabledInActivation;
    }

    public ValidFor getValidFor() {
        return this.validFor;
    }

    public PriceEntity getPriceDetail() {
        return this.priceDetail;
    }

    public String getPrice() {
        return this.price;
    }

    public PriceCategory getPriceCategory() {
        return this.priceCategory;
    }

    public String getVersionNo() {
        return this.versionNo;
    }

    public UpcFrequency getPriceFrequency() {
        return this.priceFrequency;
    }

    public PriceType getPriceType() {
        return this.priceType;
    }

    public PriceMode getPriceMode() {
        return this.priceMode;
    }

    public PriceCode getPriceCode() {
        return this.priceCode;
    }

    public PriceFrequency getFrequency() {
        return this.frequency;
    }

    public String getTierbased() {
        return this.tierbased;
    }

    public List<UPCTiers> getTiers() {
        return this.tiers;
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

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPopType(PopType popType) {
        this.popType = popType;
    }

    public void setFactor(String factor) {
        this.factor = factor;
    }

    public void setProrataEnable(String prorataEnable) {
        this.prorataEnable = prorataEnable;
    }

    public void setProrataEnabledInSuspension(String prorataEnabledInSuspension) {
        this.prorataEnabledInSuspension = prorataEnabledInSuspension;
    }

    public void setProrataEnabledInTermination(String prorataEnabledInTermination) {
        this.prorataEnabledInTermination = prorataEnabledInTermination;
    }

    public void setProrataEnabledInPlanChange(String prorataEnabledInPlanChange) {
        this.prorataEnabledInPlanChange = prorataEnabledInPlanChange;
    }

    public void setProrataEnabledInActivation(String prorataEnabledInActivation) {
        this.prorataEnabledInActivation = prorataEnabledInActivation;
    }

    public void setValidFor(ValidFor validFor) {
        this.validFor = validFor;
    }

    public void setPriceDetail(PriceEntity priceDetail) {
        this.priceDetail = priceDetail;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public void setPriceCategory(PriceCategory priceCategory) {
        this.priceCategory = priceCategory;
    }

    public void setVersionNo(String versionNo) {
        this.versionNo = versionNo;
    }

    public void setPriceFrequency(UpcFrequency priceFrequency) {
        this.priceFrequency = priceFrequency;
    }

    public void setPriceType(PriceType priceType) {
        this.priceType = priceType;
    }

    public void setPriceMode(PriceMode priceMode) {
        this.priceMode = priceMode;
    }

    public void setPriceCode(PriceCode priceCode) {
        this.priceCode = priceCode;
    }

    public void setFrequency(PriceFrequency frequency) {
        this.frequency = frequency;
    }

    public void setTierbased(String tierbased) {
        this.tierbased = tierbased;
    }

    public void setTiers(List<UPCTiers> tiers) {
        this.tiers = tiers;
    }

    public String toString() {
        return "ProductOfferingPrice(id=" + this.getId() + ", href=" + this.getHref() + ", name=" + this.getName() + ", description=" + this.getDescription() + ", popType=" + this.getPopType() + ", factor=" + this.getFactor() + ", prorataEnable=" + this.getProrataEnable() + ", prorataEnabledInSuspension=" + this.getProrataEnabledInSuspension() + ", prorataEnabledInTermination=" + this.getProrataEnabledInTermination() + ", prorataEnabledInPlanChange=" + this.getProrataEnabledInPlanChange() + ", prorataEnabledInActivation=" + this.getProrataEnabledInActivation() + ", validFor=" + this.getValidFor() + ", priceDetail=" + this.getPriceDetail() + ", price=" + this.getPrice() + ", priceCategory=" + this.getPriceCategory() + ", versionNo=" + this.getVersionNo() + ", priceFrequency=" + this.getPriceFrequency() + ", priceType=" + this.getPriceType() + ", priceMode=" + this.getPriceMode() + ", priceCode=" + this.getPriceCode() + ", frequency=" + this.getFrequency() + ", tierbased=" + this.getTierbased() + ", tiers=" + this.getTiers() + ")";
    }

    public class PopType
    implements Serializable {
        private static final long serialVersionUID = 2830393170453027078L;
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
    }

    public class PriceType
    implements Serializable {
        private static final long serialVersionUID = -1681006038006839787L;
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
    }

    public class PriceMode
    implements Serializable {
        private static final long serialVersionUID = 4695360498732512583L;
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
    }

    public class PriceCode
    implements Serializable {
        private static final long serialVersionUID = 1032810062027216652L;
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
    }

    public class PriceFrequency
    implements Serializable {
        private static final long serialVersionUID = -4391125127963196859L;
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
    }
}

