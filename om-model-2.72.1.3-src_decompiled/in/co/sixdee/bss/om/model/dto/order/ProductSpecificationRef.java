/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  io.swagger.annotations.ApiModel
 */
package in.co.sixdee.bss.om.model.dto.order;

import com.fasterxml.jackson.annotation.JsonProperty;
import in.co.sixdee.bss.om.model.dto.order.CFSRef;
import in.co.sixdee.bss.om.model.dto.order.TargetProductSchema;
import io.swagger.annotations.ApiModel;
import java.io.Serializable;
import java.util.List;

@ApiModel(description="Product specification reference: A ProductSpecification is a detailed description of a tangible or intangible object made available externally in the form of a ProductOffering to customers or other parties playing a party role.")
public class ProductSpecificationRef
implements Serializable {
    private static final long serialVersionUID = -5787273954987409012L;
    private String id;
    private String href;
    private String name;
    private String version;
    private TargetProductSchema targetProductSchema;
    private String baseType;
    private String schemaLocation;
    private String type;
    private String referredType;
    private String poType;
    private String autoRenewal;
    private List<CFSRef> cfss;
    @JsonProperty(value="prs")
    private List<CFSRef> prss;
    @JsonProperty(value="lrs")
    private List<CFSRef> lrss;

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

    public TargetProductSchema getTargetProductSchema() {
        return this.targetProductSchema;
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

    public String getReferredType() {
        return this.referredType;
    }

    public String getPoType() {
        return this.poType;
    }

    public String getAutoRenewal() {
        return this.autoRenewal;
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

    public void setTargetProductSchema(TargetProductSchema targetProductSchema) {
        this.targetProductSchema = targetProductSchema;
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

    public void setReferredType(String referredType) {
        this.referredType = referredType;
    }

    public void setPoType(String poType) {
        this.poType = poType;
    }

    public void setAutoRenewal(String autoRenewal) {
        this.autoRenewal = autoRenewal;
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

    public String toString() {
        return "ProductSpecificationRef(id=" + this.getId() + ", href=" + this.getHref() + ", name=" + this.getName() + ", version=" + this.getVersion() + ", targetProductSchema=" + this.getTargetProductSchema() + ", baseType=" + this.getBaseType() + ", schemaLocation=" + this.getSchemaLocation() + ", type=" + this.getType() + ", referredType=" + this.getReferredType() + ", poType=" + this.getPoType() + ", autoRenewal=" + this.getAutoRenewal() + ", cfss=" + this.getCfss() + ", prss=" + this.getPrss() + ", lrss=" + this.getLrss() + ")";
    }
}

