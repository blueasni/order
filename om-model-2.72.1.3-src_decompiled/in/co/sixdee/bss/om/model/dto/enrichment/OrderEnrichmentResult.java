/*
 * Decompiled with CFR 0.152.
 */
package in.co.sixdee.bss.om.model.dto.enrichment;

import in.co.sixdee.bss.om.model.dto.enrichment.AccountInfo;
import in.co.sixdee.bss.om.model.dto.enrichment.ProfileInfo;
import in.co.sixdee.bss.om.model.dto.enrichment.ServiceInfo;
import in.co.sixdee.bss.om.model.dto.order.Order;

public class OrderEnrichmentResult {
    private Order order;
    private ProfileInfo profileInfo;
    private AccountInfo accountInfo;
    private ServiceInfo serviceInfo;

    public Order getOrder() {
        return this.order;
    }

    public ProfileInfo getProfileInfo() {
        return this.profileInfo;
    }

    public AccountInfo getAccountInfo() {
        return this.accountInfo;
    }

    public ServiceInfo getServiceInfo() {
        return this.serviceInfo;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public void setProfileInfo(ProfileInfo profileInfo) {
        this.profileInfo = profileInfo;
    }

    public void setAccountInfo(AccountInfo accountInfo) {
        this.accountInfo = accountInfo;
    }

    public void setServiceInfo(ServiceInfo serviceInfo) {
        this.serviceInfo = serviceInfo;
    }
}

