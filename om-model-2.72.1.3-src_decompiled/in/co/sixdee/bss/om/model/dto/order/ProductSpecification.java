/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  io.swagger.annotations.ApiModel
 *  io.swagger.annotations.ApiModelProperty
 */
package in.co.sixdee.bss.om.model.dto.order;

import com.fasterxml.jackson.annotation.JsonProperty;
import in.co.sixdee.bss.om.model.dto.order.CFSRef;
import in.co.sixdee.bss.om.model.dto.order.RelationShip;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;
import java.util.List;

@ApiModel(description="ProductOffering reference. A product offering represents entities that are orderable from the provider of the catalog, this resource includes pricing information.")
public class ProductSpecification
implements Serializable {
    private static final long serialVersionUID = 1831089276368538774L;
    @ApiModelProperty(required=true, value="Unique identifier of a related entity.")
    private String id;
    @ApiModelProperty(value="Reference of the related entity.")
    private String href;
    @ApiModelProperty(value="Name of the related entity.")
    private String name;
    @ApiModelProperty(value="Version of the related entity.")
    private String version;
    @ApiModelProperty(value="Version of the related entity.")
    private String poType;
    @JsonProperty(value="@type")
    private String atType;
    private List<CFSRef> cfss;
    @JsonProperty(value="prs")
    private List<CFSRef> prss;
    @JsonProperty(value="lrs")
    private List<CFSRef> lrss;
    private SpecificationType type;
    @JsonProperty(value="releationships")
    private List<RelationShip> relationships;
    private ServiceType serviceType;
    private ProductFamily productFamily;

    public String getId() {
        return this.id;
    }

    public String getHref() {
        return this.href;
    }

    public String getName() {
        return this.name;
    }

    public String getVersion() {
        return this.version;
    }

    public String getPoType() {
        return this.poType;
    }

    public String getAtType() {
        return this.atType;
    }

    public List<CFSRef> getCfss() {
        return this.cfss;
    }

    public List<CFSRef> getPrss() {
        return this.prss;
    }

    public List<CFSRef> getLrss() {
        return this.lrss;
    }

    public SpecificationType getType() {
        return this.type;
    }

    public List<RelationShip> getRelationships() {
        return this.relationships;
    }

    public ServiceType getServiceType() {
        return this.serviceType;
    }

    public ProductFamily getProductFamily() {
        return this.productFamily;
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

    public void setVersion(String version) {
        this.version = version;
    }

    public void setPoType(String poType) {
        this.poType = poType;
    }

    @JsonProperty(value="@type")
    public void setAtType(String atType) {
        this.atType = atType;
    }

    public void setCfss(List<CFSRef> cfss) {
        this.cfss = cfss;
    }

    @JsonProperty(value="prs")
    public void setPrss(List<CFSRef> prss) {
        this.prss = prss;
    }

    @JsonProperty(value="lrs")
    public void setLrss(List<CFSRef> lrss) {
        this.lrss = lrss;
    }

    public void setType(SpecificationType type) {
        this.type = type;
    }

    @JsonProperty(value="releationships")
    public void setRelationships(List<RelationShip> relationships) {
        this.relationships = relationships;
    }

    public void setServiceType(ServiceType serviceType) {
        this.serviceType = serviceType;
    }

    public void setProductFamily(ProductFamily productFamily) {
        this.productFamily = productFamily;
    }

    public String toString() {
        return "ProductSpecification(id=" + this.getId() + ", href=" + this.getHref() + ", name=" + this.getName() + ", version=" + this.getVersion() + ", poType=" + this.getPoType() + ", atType=" + this.getAtType() + ", cfss=" + this.getCfss() + ", prss=" + this.getPrss() + ", lrss=" + this.getLrss() + ", type=" + this.getType() + ", relationships=" + this.getRelationships() + ", serviceType=" + this.getServiceType() + ", productFamily=" + this.getProductFamily() + ")";
    }

    public class SpecificationType {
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

    public class ServiceType {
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

    public class ProductFamily {
        private String id;

        public String getId() {
            return this.id;
        }

        public void setId(String id) {
            this.id = id;
        }
    }
}

