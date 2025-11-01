/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 */
package in.co.sixdee.bss.om.model.dto.order;

import in.co.sixdee.bss.om.model.dto.order.Subscription;
import io.swagger.annotations.ApiModel;
import java.io.Serializable;
import java.util.List;

@ApiModel
public class StarterPack
implements Serializable {
    private static final long serialVersionUID = 1L;
    private String chargingPattern;
    private String serviceId;
    private String imsi;
    private String iccid;
    private String ki;
    private String serviceName;
    private String status;
    private String expiryDate;
    private List<Subscription> subscriptions;
    private String algoId;
    private String kdbId;

    public String getChargingPattern() {
        return this.chargingPattern;
    }

    public String getServiceId() {
        return this.serviceId;
    }

    public String getImsi() {
        return this.imsi;
    }

    public String getIccid() {
        return this.iccid;
    }

    public String getKi() {
        return this.ki;
    }

    public String getServiceName() {
        return this.serviceName;
    }

    public String getStatus() {
        return this.status;
    }

    public String getExpiryDate() {
        return this.expiryDate;
    }

    public List<Subscription> getSubscriptions() {
        return this.subscriptions;
    }

    public String getAlgoId() {
        return this.algoId;
    }

    public String getKdbId() {
        return this.kdbId;
    }

    public void setChargingPattern(String chargingPattern) {
        this.chargingPattern = chargingPattern;
    }

    public void setServiceId(String serviceId) {
        this.serviceId = serviceId;
    }

    public void setImsi(String imsi) {
        this.imsi = imsi;
    }

    public void setIccid(String iccid) {
        this.iccid = iccid;
    }

    public void setKi(String ki) {
        this.ki = ki;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate;
    }

    public void setSubscriptions(List<Subscription> subscriptions) {
        this.subscriptions = subscriptions;
    }

    public void setAlgoId(String algoId) {
        this.algoId = algoId;
    }

    public void setKdbId(String kdbId) {
        this.kdbId = kdbId;
    }

    public String toString() {
        return "StarterPack(chargingPattern=" + this.getChargingPattern() + ", serviceId=" + this.getServiceId() + ", imsi=" + this.getImsi() + ", iccid=" + this.getIccid() + ", ki=" + this.getKi() + ", serviceName=" + this.getServiceName() + ", status=" + this.getStatus() + ", expiryDate=" + this.getExpiryDate() + ", subscriptions=" + this.getSubscriptions() + ", algoId=" + this.getAlgoId() + ", kdbId=" + this.getKdbId() + ")";
    }
}

