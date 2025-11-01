/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 */
package in.co.sixdee.bss.om.model.dto.sm;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;

public class Offer
implements Serializable {
    private static final long serialVersionUID = 1L;
    private String id;
    private String subscriptionId;
    private String activationDate;
    private String groupId;
    private String bandWidth;
    @JsonProperty(value="subscriptionStatus")
    private String status;

    public String getId() {
        return this.id;
    }

    public String getSubscriptionId() {
        return this.subscriptionId;
    }

    public String getActivationDate() {
        return this.activationDate;
    }

    public String getGroupId() {
        return this.groupId;
    }

    public String getBandWidth() {
        return this.bandWidth;
    }

    public String getStatus() {
        return this.status;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setSubscriptionId(String subscriptionId) {
        this.subscriptionId = subscriptionId;
    }

    public void setActivationDate(String activationDate) {
        this.activationDate = activationDate;
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }

    public void setBandWidth(String bandWidth) {
        this.bandWidth = bandWidth;
    }

    @JsonProperty(value="subscriptionStatus")
    public void setStatus(String status) {
        this.status = status;
    }
}

