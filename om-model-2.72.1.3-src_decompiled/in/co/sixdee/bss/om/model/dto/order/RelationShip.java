/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 */
package in.co.sixdee.bss.om.model.dto.order;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import in.co.sixdee.bss.om.model.dto.order.CFSRef;
import java.io.Serializable;

@JsonIgnoreProperties(ignoreUnknown=true)
public class RelationShip
implements Serializable {
    private static final long serialVersionUID = 721591400489086679L;
    private CFSRef targetObject;
    private String skipSOM;

    public CFSRef getTargetObject() {
        return this.targetObject;
    }

    public String getSkipSOM() {
        return this.skipSOM;
    }

    public void setTargetObject(CFSRef targetObject) {
        this.targetObject = targetObject;
    }

    public void setSkipSOM(String skipSOM) {
        this.skipSOM = skipSOM;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof RelationShip)) {
            return false;
        }
        RelationShip other = (RelationShip)o;
        if (!other.canEqual(this)) {
            return false;
        }
        CFSRef this$targetObject = this.getTargetObject();
        CFSRef other$targetObject = other.getTargetObject();
        if (this$targetObject == null ? other$targetObject != null : !((Object)this$targetObject).equals(other$targetObject)) {
            return false;
        }
        String this$skipSOM = this.getSkipSOM();
        String other$skipSOM = other.getSkipSOM();
        return !(this$skipSOM == null ? other$skipSOM != null : !this$skipSOM.equals(other$skipSOM));
    }

    protected boolean canEqual(Object other) {
        return other instanceof RelationShip;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        CFSRef $targetObject = this.getTargetObject();
        result = result * 59 + ($targetObject == null ? 43 : ((Object)$targetObject).hashCode());
        String $skipSOM = this.getSkipSOM();
        result = result * 59 + ($skipSOM == null ? 43 : $skipSOM.hashCode());
        return result;
    }

    public String toString() {
        return "RelationShip(targetObject=" + this.getTargetObject() + ", skipSOM=" + this.getSkipSOM() + ")";
    }
}

