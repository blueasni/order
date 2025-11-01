/*
 * Decompiled with CFR 0.152.
 */
package in.co.sixdee.bss.om.model.dto.order;

import in.co.sixdee.bss.om.model.dto.order.Subscription;
import java.io.Serializable;
import java.util.List;

public class Cart
implements Serializable {
    private static final long serialVersionUID = -5783379961052118430L;
    private String basePlanId;
    private List<Subscription> subscriptions;
    private List<Subscription> compatibleAddons;
    private List<Subscription> inCompatibleAddons;

    public String getBasePlanId() {
        return this.basePlanId;
    }

    public List<Subscription> getSubscriptions() {
        return this.subscriptions;
    }

    public List<Subscription> getCompatibleAddons() {
        return this.compatibleAddons;
    }

    public List<Subscription> getInCompatibleAddons() {
        return this.inCompatibleAddons;
    }

    public void setBasePlanId(String basePlanId) {
        this.basePlanId = basePlanId;
    }

    public void setSubscriptions(List<Subscription> subscriptions) {
        this.subscriptions = subscriptions;
    }

    public void setCompatibleAddons(List<Subscription> compatibleAddons) {
        this.compatibleAddons = compatibleAddons;
    }

    public void setInCompatibleAddons(List<Subscription> inCompatibleAddons) {
        this.inCompatibleAddons = inCompatibleAddons;
    }

    public String toString() {
        return "Cart(basePlanId=" + this.getBasePlanId() + ", subscriptions=" + this.getSubscriptions() + ", compatibleAddons=" + this.getCompatibleAddons() + ", inCompatibleAddons=" + this.getInCompatibleAddons() + ")";
    }
}

