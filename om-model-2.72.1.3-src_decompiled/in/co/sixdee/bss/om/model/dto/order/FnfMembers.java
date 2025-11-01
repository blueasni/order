/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 */
package in.co.sixdee.bss.om.model.dto.order;

import io.swagger.annotations.ApiModel;
import java.io.Serializable;

@ApiModel
public class FnfMembers
implements Serializable {
    private String serviceId;
    private String oldFnfMemberId;
    private String newFnfMemberId;
    private String fnfSerialNo;
    private String fnfType;

    public String getServiceId() {
        return this.serviceId;
    }

    public String getOldFnfMemberId() {
        return this.oldFnfMemberId;
    }

    public String getNewFnfMemberId() {
        return this.newFnfMemberId;
    }

    public String getFnfSerialNo() {
        return this.fnfSerialNo;
    }

    public String getFnfType() {
        return this.fnfType;
    }

    public void setServiceId(String serviceId) {
        this.serviceId = serviceId;
    }

    public void setOldFnfMemberId(String oldFnfMemberId) {
        this.oldFnfMemberId = oldFnfMemberId;
    }

    public void setNewFnfMemberId(String newFnfMemberId) {
        this.newFnfMemberId = newFnfMemberId;
    }

    public void setFnfSerialNo(String fnfSerialNo) {
        this.fnfSerialNo = fnfSerialNo;
    }

    public void setFnfType(String fnfType) {
        this.fnfType = fnfType;
    }

    public String toString() {
        return "FnfMembers(serviceId=" + this.getServiceId() + ", oldFnfMemberId=" + this.getOldFnfMemberId() + ", newFnfMemberId=" + this.getNewFnfMemberId() + ", fnfSerialNo=" + this.getFnfSerialNo() + ", fnfType=" + this.getFnfType() + ")";
    }
}

