/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 */
package in.co.sixdee.bss.om.model.dto.order;

import io.swagger.annotations.ApiModel;
import java.io.Serializable;

@ApiModel(description="Service  details reference.")
public class ServiceDetails
implements Serializable {
    private String serviceId;
    private String serviceSeqId;
    private String nccCallReqd;
    private String status;
    private String ocsServiceSeqId;
    private String networkServiceId;

    public String toString() {
        return "ServiceDetails(serviceId=" + this.getServiceId() + ", serviceSeqId=" + this.getServiceSeqId() + ", nccCallReqd=" + this.getNccCallReqd() + ", status=" + this.getStatus() + ", ocsServiceSeqId=" + this.getOcsServiceSeqId() + ", networkServiceId=" + this.getNetworkServiceId() + ")";
    }

    public String getServiceId() {
        return this.serviceId;
    }

    public String getServiceSeqId() {
        return this.serviceSeqId;
    }

    public String getNccCallReqd() {
        return this.nccCallReqd;
    }

    public String getStatus() {
        return this.status;
    }

    public String getOcsServiceSeqId() {
        return this.ocsServiceSeqId;
    }

    public String getNetworkServiceId() {
        return this.networkServiceId;
    }

    public void setServiceId(String serviceId) {
        this.serviceId = serviceId;
    }

    public void setServiceSeqId(String serviceSeqId) {
        this.serviceSeqId = serviceSeqId;
    }

    public void setNccCallReqd(String nccCallReqd) {
        this.nccCallReqd = nccCallReqd;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setOcsServiceSeqId(String ocsServiceSeqId) {
        this.ocsServiceSeqId = ocsServiceSeqId;
    }

    public void setNetworkServiceId(String networkServiceId) {
        this.networkServiceId = networkServiceId;
    }
}

