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
import javax.validation.constraints.NotNull;

@ApiModel(description="BillingService reference. A BillingService is a detailed description of a billable service")
public class BillingServiceRef
implements Serializable {
    private static final long serialVersionUID = 4057452382295246560L;
    @JsonProperty(value="id")
    private String id = null;
    @JsonProperty(value="href")
    private String href = null;
    @JsonProperty(value="name")
    private String name = null;
    @JsonProperty(value="@baseType")
    private String baseType = null;
    @JsonProperty(value="@schemaLocation")
    private String schemaLocation = null;
    @JsonProperty(value="@type")
    private String type = null;
    @JsonProperty(value="@referredType")
    private String referredType = null;
    @JsonProperty(value="status")
    private String status;
    @JsonProperty(value="serviceType")
    private String serviceType;

    public BillingServiceRef id(String id) {
        this.id = id;
        return this;
    }

    @ApiModelProperty(required=true, value="Unique identifier of the billing account")
    @NotNull
    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public BillingServiceRef href(String href) {
        this.href = href;
        return this;
    }

    @ApiModelProperty(value="Reference of the billing account")
    public String getHref() {
        return this.href;
    }

    public void setHref(String href) {
        this.href = href;
    }

    public BillingServiceRef name(String name) {
        this.name = name;
        return this;
    }

    @ApiModelProperty(value="Name of the billing account")
    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BillingServiceRef baseType(String baseType) {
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

    public BillingServiceRef schemaLocation(String schemaLocation) {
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

    public BillingServiceRef type(String type) {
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

    public BillingServiceRef referredType(String referredType) {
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

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getServiceType() {
        return this.serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    private String toIndentedString(Object o) {
        if (o == null) {
            return "null";
        }
        return o.toString().replace("\n", "\n    ");
    }

    public String toString() {
        return "BillingServiceRef(id=" + this.getId() + ", href=" + this.getHref() + ", name=" + this.getName() + ", baseType=" + this.getBaseType() + ", schemaLocation=" + this.getSchemaLocation() + ", type=" + this.getType() + ", referredType=" + this.getReferredType() + ", status=" + this.getStatus() + ", serviceType=" + this.getServiceType() + ")";
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof BillingServiceRef)) {
            return false;
        }
        BillingServiceRef other = (BillingServiceRef)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$id = this.getId();
        String other$id = other.getId();
        if (this$id == null ? other$id != null : !this$id.equals(other$id)) {
            return false;
        }
        String this$href = this.getHref();
        String other$href = other.getHref();
        if (this$href == null ? other$href != null : !this$href.equals(other$href)) {
            return false;
        }
        String this$name = this.getName();
        String other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) {
            return false;
        }
        String this$baseType = this.getBaseType();
        String other$baseType = other.getBaseType();
        if (this$baseType == null ? other$baseType != null : !this$baseType.equals(other$baseType)) {
            return false;
        }
        String this$schemaLocation = this.getSchemaLocation();
        String other$schemaLocation = other.getSchemaLocation();
        if (this$schemaLocation == null ? other$schemaLocation != null : !this$schemaLocation.equals(other$schemaLocation)) {
            return false;
        }
        String this$type = this.getType();
        String other$type = other.getType();
        if (this$type == null ? other$type != null : !this$type.equals(other$type)) {
            return false;
        }
        String this$referredType = this.getReferredType();
        String other$referredType = other.getReferredType();
        if (this$referredType == null ? other$referredType != null : !this$referredType.equals(other$referredType)) {
            return false;
        }
        String this$status = this.getStatus();
        String other$status = other.getStatus();
        if (this$status == null ? other$status != null : !this$status.equals(other$status)) {
            return false;
        }
        String this$serviceType = this.getServiceType();
        String other$serviceType = other.getServiceType();
        return !(this$serviceType == null ? other$serviceType != null : !this$serviceType.equals(other$serviceType));
    }

    protected boolean canEqual(Object other) {
        return other instanceof BillingServiceRef;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $id = this.getId();
        result = result * 59 + ($id == null ? 43 : $id.hashCode());
        String $href = this.getHref();
        result = result * 59 + ($href == null ? 43 : $href.hashCode());
        String $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        String $baseType = this.getBaseType();
        result = result * 59 + ($baseType == null ? 43 : $baseType.hashCode());
        String $schemaLocation = this.getSchemaLocation();
        result = result * 59 + ($schemaLocation == null ? 43 : $schemaLocation.hashCode());
        String $type = this.getType();
        result = result * 59 + ($type == null ? 43 : $type.hashCode());
        String $referredType = this.getReferredType();
        result = result * 59 + ($referredType == null ? 43 : $referredType.hashCode());
        String $status = this.getStatus();
        result = result * 59 + ($status == null ? 43 : $status.hashCode());
        String $serviceType = this.getServiceType();
        result = result * 59 + ($serviceType == null ? 43 : $serviceType.hashCode());
        return result;
    }
}

