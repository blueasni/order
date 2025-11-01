/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 */
package in.co.sixdee.bss.om.model.dto.order;

import io.swagger.annotations.ApiModel;
import java.io.Serializable;

@ApiModel(description="Contact reference. A BillingAccount is a detailed description of a billable account")
public class Contact
implements Serializable {
    private static final long serialVersionUID = -267034057910164488L;
    private String contactId;
    private String contactType;
    private String status;
    private String notificationPref;

    public String toString() {
        return "Contact(contactId=" + this.getContactId() + ", contactType=" + this.getContactType() + ", status=" + this.getStatus() + ", notificationPref=" + this.getNotificationPref() + ")";
    }

    public String getContactId() {
        return this.contactId;
    }

    public String getContactType() {
        return this.contactType;
    }

    public String getStatus() {
        return this.status;
    }

    public String getNotificationPref() {
        return this.notificationPref;
    }

    public void setContactId(String contactId) {
        this.contactId = contactId;
    }

    public void setContactType(String contactType) {
        this.contactType = contactType;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setNotificationPref(String notificationPref) {
        this.notificationPref = notificationPref;
    }
}

