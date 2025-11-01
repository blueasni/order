/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 */
package in.co.sixdee.bss.om.model.dto.order;

import in.co.sixdee.bss.om.model.dto.order.ContactMedium;
import in.co.sixdee.bss.om.model.dto.order.Contract;
import in.co.sixdee.bss.om.model.dto.order.OrderCharges;
import in.co.sixdee.bss.om.model.dto.order.Service;
import in.co.sixdee.bss.om.model.dto.order.Subscription;
import io.swagger.annotations.ApiModel;
import java.io.Serializable;
import java.util.List;

@ApiModel
public class ServiceGroups
implements Serializable {
    private static final long serialVersionUID = -2317982767772173067L;
    private List<OrderCharges> orderCharges;
    private List<Service> services;
    private String primaryNumber;
    private List<Subscription> subscriptions;
    private List<ContactMedium> contactMedium;
    private String id;
    private String creditLimit;
    private String creditClass;
    private Contract contract;
    private String msisdnCategoryId;
    private String msisdnCategory;
    private String serviceGroupId;

    public String toString() {
        return "ServiceGroups(orderCharges=" + this.getOrderCharges() + ", services=" + this.getServices() + ", primaryNumber=" + this.getPrimaryNumber() + ", subscriptions=" + this.getSubscriptions() + ", contactMedium=" + this.getContactMedium() + ", id=" + this.getId() + ", creditLimit=" + this.getCreditLimit() + ", creditClass=" + this.getCreditClass() + ", contract=" + this.getContract() + ", msisdnCategoryId=" + this.getMsisdnCategoryId() + ", msisdnCategory=" + this.getMsisdnCategory() + ", serviceGroupId=" + this.getServiceGroupId() + ")";
    }

    public List<OrderCharges> getOrderCharges() {
        return this.orderCharges;
    }

    public List<Service> getServices() {
        return this.services;
    }

    public String getPrimaryNumber() {
        return this.primaryNumber;
    }

    public List<Subscription> getSubscriptions() {
        return this.subscriptions;
    }

    public List<ContactMedium> getContactMedium() {
        return this.contactMedium;
    }

    public String getId() {
        return this.id;
    }

    public String getCreditLimit() {
        return this.creditLimit;
    }

    public String getCreditClass() {
        return this.creditClass;
    }

    public Contract getContract() {
        return this.contract;
    }

    public String getMsisdnCategoryId() {
        return this.msisdnCategoryId;
    }

    public String getMsisdnCategory() {
        return this.msisdnCategory;
    }

    public String getServiceGroupId() {
        return this.serviceGroupId;
    }

    public void setOrderCharges(List<OrderCharges> orderCharges) {
        this.orderCharges = orderCharges;
    }

    public void setServices(List<Service> services) {
        this.services = services;
    }

    public void setPrimaryNumber(String primaryNumber) {
        this.primaryNumber = primaryNumber;
    }

    public void setSubscriptions(List<Subscription> subscriptions) {
        this.subscriptions = subscriptions;
    }

    public void setContactMedium(List<ContactMedium> contactMedium) {
        this.contactMedium = contactMedium;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setCreditLimit(String creditLimit) {
        this.creditLimit = creditLimit;
    }

    public void setCreditClass(String creditClass) {
        this.creditClass = creditClass;
    }

    public void setContract(Contract contract) {
        this.contract = contract;
    }

    public void setMsisdnCategoryId(String msisdnCategoryId) {
        this.msisdnCategoryId = msisdnCategoryId;
    }

    public void setMsisdnCategory(String msisdnCategory) {
        this.msisdnCategory = msisdnCategory;
    }

    public void setServiceGroupId(String serviceGroupId) {
        this.serviceGroupId = serviceGroupId;
    }
}

