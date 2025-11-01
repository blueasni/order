/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 */
package in.co.sixdee.bss.om.model.dto.order;

import in.co.sixdee.bss.om.model.dto.order.CFSCharacteristicRef;
import in.co.sixdee.bss.om.model.dto.order.ValidFor;
import io.swagger.annotations.ApiModel;
import java.io.Serializable;
import java.util.List;

@ApiModel
public class CFSRef
implements Serializable {
    private static final long serialVersionUID = -5260320797948155473L;
    private String id;
    private String name;
    private String href;
    private String serviceType;
    private String serviceClass;
    private String transportType;
    private String serviceCategory;
    private ValidFor validFor;
    private List<CFSCharacteristicRef> characteristics;
    private String skipSom;
    private String provisioningStatus;
    private String type;

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getHref() {
        return this.href;
    }

    public String getServiceType() {
        return this.serviceType;
    }

    public String getServiceClass() {
        return this.serviceClass;
    }

    public String getTransportType() {
        return this.transportType;
    }

    public String getServiceCategory() {
        return this.serviceCategory;
    }

    public ValidFor getValidFor() {
        return this.validFor;
    }

    public List<CFSCharacteristicRef> getCharacteristics() {
        return this.characteristics;
    }

    public String getSkipSom() {
        return this.skipSom;
    }

    public String getProvisioningStatus() {
        return this.provisioningStatus;
    }

    public String getType() {
        return this.type;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setHref(String href) {
        this.href = href;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public void setServiceClass(String serviceClass) {
        this.serviceClass = serviceClass;
    }

    public void setTransportType(String transportType) {
        this.transportType = transportType;
    }

    public void setServiceCategory(String serviceCategory) {
        this.serviceCategory = serviceCategory;
    }

    public void setValidFor(ValidFor validFor) {
        this.validFor = validFor;
    }

    public void setCharacteristics(List<CFSCharacteristicRef> characteristics) {
        this.characteristics = characteristics;
    }

    public void setSkipSom(String skipSom) {
        this.skipSom = skipSom;
    }

    public void setProvisioningStatus(String provisioningStatus) {
        this.provisioningStatus = provisioningStatus;
    }

    public void setType(String type) {
        this.type = type;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof CFSRef)) {
            return false;
        }
        CFSRef other = (CFSRef)o;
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
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) {
            return false;
        }
        String this$href = this.getHref();
        String other$href = other.getHref();
        if (this$href == null ? other$href != null : !this$href.equals(other$href)) {
            return false;
        }
        String this$serviceType = this.getServiceType();
        String other$serviceType = other.getServiceType();
        if (this$serviceType == null ? other$serviceType != null : !this$serviceType.equals(other$serviceType)) {
            return false;
        }
        String this$serviceClass = this.getServiceClass();
        String other$serviceClass = other.getServiceClass();
        if (this$serviceClass == null ? other$serviceClass != null : !this$serviceClass.equals(other$serviceClass)) {
            return false;
        }
        String this$transportType = this.getTransportType();
        String other$transportType = other.getTransportType();
        if (this$transportType == null ? other$transportType != null : !this$transportType.equals(other$transportType)) {
            return false;
        }
        String this$serviceCategory = this.getServiceCategory();
        String other$serviceCategory = other.getServiceCategory();
        if (this$serviceCategory == null ? other$serviceCategory != null : !this$serviceCategory.equals(other$serviceCategory)) {
            return false;
        }
        ValidFor this$validFor = this.getValidFor();
        ValidFor other$validFor = other.getValidFor();
        if (this$validFor == null ? other$validFor != null : !this$validFor.equals(other$validFor)) {
            return false;
        }
        List<CFSCharacteristicRef> this$characteristics = this.getCharacteristics();
        List<CFSCharacteristicRef> other$characteristics = other.getCharacteristics();
        if (this$characteristics == null ? other$characteristics != null : !((Object)this$characteristics).equals(other$characteristics)) {
            return false;
        }
        String this$skipSom = this.getSkipSom();
        String other$skipSom = other.getSkipSom();
        if (this$skipSom == null ? other$skipSom != null : !this$skipSom.equals(other$skipSom)) {
            return false;
        }
        String this$provisioningStatus = this.getProvisioningStatus();
        String other$provisioningStatus = other.getProvisioningStatus();
        if (this$provisioningStatus == null ? other$provisioningStatus != null : !this$provisioningStatus.equals(other$provisioningStatus)) {
            return false;
        }
        String this$type = this.getType();
        String other$type = other.getType();
        return !(this$type == null ? other$type != null : !this$type.equals(other$type));
    }

    protected boolean canEqual(Object other) {
        return other instanceof CFSRef;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $id = this.getId();
        result = result * 59 + ($id == null ? 43 : $id.hashCode());
        String $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        String $href = this.getHref();
        result = result * 59 + ($href == null ? 43 : $href.hashCode());
        String $serviceType = this.getServiceType();
        result = result * 59 + ($serviceType == null ? 43 : $serviceType.hashCode());
        String $serviceClass = this.getServiceClass();
        result = result * 59 + ($serviceClass == null ? 43 : $serviceClass.hashCode());
        String $transportType = this.getTransportType();
        result = result * 59 + ($transportType == null ? 43 : $transportType.hashCode());
        String $serviceCategory = this.getServiceCategory();
        result = result * 59 + ($serviceCategory == null ? 43 : $serviceCategory.hashCode());
        ValidFor $validFor = this.getValidFor();
        result = result * 59 + ($validFor == null ? 43 : $validFor.hashCode());
        List<CFSCharacteristicRef> $characteristics = this.getCharacteristics();
        result = result * 59 + ($characteristics == null ? 43 : ((Object)$characteristics).hashCode());
        String $skipSom = this.getSkipSom();
        result = result * 59 + ($skipSom == null ? 43 : $skipSom.hashCode());
        String $provisioningStatus = this.getProvisioningStatus();
        result = result * 59 + ($provisioningStatus == null ? 43 : $provisioningStatus.hashCode());
        String $type = this.getType();
        result = result * 59 + ($type == null ? 43 : $type.hashCode());
        return result;
    }

    public String toString() {
        return "CFSRef(id=" + this.getId() + ", name=" + this.getName() + ", href=" + this.getHref() + ", serviceType=" + this.getServiceType() + ", serviceClass=" + this.getServiceClass() + ", transportType=" + this.getTransportType() + ", serviceCategory=" + this.getServiceCategory() + ", validFor=" + this.getValidFor() + ", characteristics=" + this.getCharacteristics() + ", skipSom=" + this.getSkipSom() + ", provisioningStatus=" + this.getProvisioningStatus() + ", type=" + this.getType() + ")";
    }
}

