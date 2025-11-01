/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonFormat
 *  lombok.Generated
 *  org.springframework.format.annotation.DateTimeFormat
 *  org.springframework.format.annotation.DateTimeFormat$ISO
 */
package in.co.sixdee.bss.om.model.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
import java.util.Date;
import lombok.Generated;
import org.springframework.format.annotation.DateTimeFormat;

@Generated
public class OrderDTO
implements Serializable {
    private static final long serialVersionUID = 1L;
    private String orderId;
    private String parentOrderId;
    private String type;
    private String externalId;
    private String category;
    private String description;
    @DateTimeFormat(iso=DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern="yyyy-MM-dd'T'HH:mm:ss.SSS'Z'")
    private Date orderDate;
    private Date completionDate;
    private Date requestedCompletionDate;
    private Date cancellationDate;
    private String state;
    private String stateReason;
    private String customerId;
    private String customerName;
    private String billingAccountId;
    private String serviceId;
    private String channel;

    public String getOrderId() {
        return this.orderId;
    }

    public String getParentOrderId() {
        return this.parentOrderId;
    }

    public String getType() {
        return this.type;
    }

    public String getExternalId() {
        return this.externalId;
    }

    public String getCategory() {
        return this.category;
    }

    public String getDescription() {
        return this.description;
    }

    public Date getOrderDate() {
        return this.orderDate;
    }

    public Date getCompletionDate() {
        return this.completionDate;
    }

    public Date getRequestedCompletionDate() {
        return this.requestedCompletionDate;
    }

    public Date getCancellationDate() {
        return this.cancellationDate;
    }

    public String getState() {
        return this.state;
    }

    public String getStateReason() {
        return this.stateReason;
    }

    public String getCustomerId() {
        return this.customerId;
    }

    public String getCustomerName() {
        return this.customerName;
    }

    public String getBillingAccountId() {
        return this.billingAccountId;
    }

    public String getServiceId() {
        return this.serviceId;
    }

    public String getChannel() {
        return this.channel;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public void setParentOrderId(String parentOrderId) {
        this.parentOrderId = parentOrderId;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setExternalId(String externalId) {
        this.externalId = externalId;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @JsonFormat(pattern="yyyy-MM-dd'T'HH:mm:ss.SSS'Z'")
    public void setOrderDate(Date orderDate) {
        this.orderDate = orderDate;
    }

    public void setCompletionDate(Date completionDate) {
        this.completionDate = completionDate;
    }

    public void setRequestedCompletionDate(Date requestedCompletionDate) {
        this.requestedCompletionDate = requestedCompletionDate;
    }

    public void setCancellationDate(Date cancellationDate) {
        this.cancellationDate = cancellationDate;
    }

    public void setState(String state) {
        this.state = state;
    }

    public void setStateReason(String stateReason) {
        this.stateReason = stateReason;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setBillingAccountId(String billingAccountId) {
        this.billingAccountId = billingAccountId;
    }

    public void setServiceId(String serviceId) {
        this.serviceId = serviceId;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof OrderDTO)) {
            return false;
        }
        OrderDTO other = (OrderDTO)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$orderId = this.getOrderId();
        String other$orderId = other.getOrderId();
        if (this$orderId == null ? other$orderId != null : !this$orderId.equals(other$orderId)) {
            return false;
        }
        String this$parentOrderId = this.getParentOrderId();
        String other$parentOrderId = other.getParentOrderId();
        if (this$parentOrderId == null ? other$parentOrderId != null : !this$parentOrderId.equals(other$parentOrderId)) {
            return false;
        }
        String this$type = this.getType();
        String other$type = other.getType();
        if (this$type == null ? other$type != null : !this$type.equals(other$type)) {
            return false;
        }
        String this$externalId = this.getExternalId();
        String other$externalId = other.getExternalId();
        if (this$externalId == null ? other$externalId != null : !this$externalId.equals(other$externalId)) {
            return false;
        }
        String this$category = this.getCategory();
        String other$category = other.getCategory();
        if (this$category == null ? other$category != null : !this$category.equals(other$category)) {
            return false;
        }
        String this$description = this.getDescription();
        String other$description = other.getDescription();
        if (this$description == null ? other$description != null : !this$description.equals(other$description)) {
            return false;
        }
        Date this$orderDate = this.getOrderDate();
        Date other$orderDate = other.getOrderDate();
        if (this$orderDate == null ? other$orderDate != null : !((Object)this$orderDate).equals(other$orderDate)) {
            return false;
        }
        Date this$completionDate = this.getCompletionDate();
        Date other$completionDate = other.getCompletionDate();
        if (this$completionDate == null ? other$completionDate != null : !((Object)this$completionDate).equals(other$completionDate)) {
            return false;
        }
        Date this$requestedCompletionDate = this.getRequestedCompletionDate();
        Date other$requestedCompletionDate = other.getRequestedCompletionDate();
        if (this$requestedCompletionDate == null ? other$requestedCompletionDate != null : !((Object)this$requestedCompletionDate).equals(other$requestedCompletionDate)) {
            return false;
        }
        Date this$cancellationDate = this.getCancellationDate();
        Date other$cancellationDate = other.getCancellationDate();
        if (this$cancellationDate == null ? other$cancellationDate != null : !((Object)this$cancellationDate).equals(other$cancellationDate)) {
            return false;
        }
        String this$state = this.getState();
        String other$state = other.getState();
        if (this$state == null ? other$state != null : !this$state.equals(other$state)) {
            return false;
        }
        String this$stateReason = this.getStateReason();
        String other$stateReason = other.getStateReason();
        if (this$stateReason == null ? other$stateReason != null : !this$stateReason.equals(other$stateReason)) {
            return false;
        }
        String this$customerId = this.getCustomerId();
        String other$customerId = other.getCustomerId();
        if (this$customerId == null ? other$customerId != null : !this$customerId.equals(other$customerId)) {
            return false;
        }
        String this$customerName = this.getCustomerName();
        String other$customerName = other.getCustomerName();
        if (this$customerName == null ? other$customerName != null : !this$customerName.equals(other$customerName)) {
            return false;
        }
        String this$billingAccountId = this.getBillingAccountId();
        String other$billingAccountId = other.getBillingAccountId();
        if (this$billingAccountId == null ? other$billingAccountId != null : !this$billingAccountId.equals(other$billingAccountId)) {
            return false;
        }
        String this$serviceId = this.getServiceId();
        String other$serviceId = other.getServiceId();
        if (this$serviceId == null ? other$serviceId != null : !this$serviceId.equals(other$serviceId)) {
            return false;
        }
        String this$channel = this.getChannel();
        String other$channel = other.getChannel();
        return !(this$channel == null ? other$channel != null : !this$channel.equals(other$channel));
    }

    protected boolean canEqual(Object other) {
        return other instanceof OrderDTO;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $orderId = this.getOrderId();
        result = result * 59 + ($orderId == null ? 43 : $orderId.hashCode());
        String $parentOrderId = this.getParentOrderId();
        result = result * 59 + ($parentOrderId == null ? 43 : $parentOrderId.hashCode());
        String $type = this.getType();
        result = result * 59 + ($type == null ? 43 : $type.hashCode());
        String $externalId = this.getExternalId();
        result = result * 59 + ($externalId == null ? 43 : $externalId.hashCode());
        String $category = this.getCategory();
        result = result * 59 + ($category == null ? 43 : $category.hashCode());
        String $description = this.getDescription();
        result = result * 59 + ($description == null ? 43 : $description.hashCode());
        Date $orderDate = this.getOrderDate();
        result = result * 59 + ($orderDate == null ? 43 : ((Object)$orderDate).hashCode());
        Date $completionDate = this.getCompletionDate();
        result = result * 59 + ($completionDate == null ? 43 : ((Object)$completionDate).hashCode());
        Date $requestedCompletionDate = this.getRequestedCompletionDate();
        result = result * 59 + ($requestedCompletionDate == null ? 43 : ((Object)$requestedCompletionDate).hashCode());
        Date $cancellationDate = this.getCancellationDate();
        result = result * 59 + ($cancellationDate == null ? 43 : ((Object)$cancellationDate).hashCode());
        String $state = this.getState();
        result = result * 59 + ($state == null ? 43 : $state.hashCode());
        String $stateReason = this.getStateReason();
        result = result * 59 + ($stateReason == null ? 43 : $stateReason.hashCode());
        String $customerId = this.getCustomerId();
        result = result * 59 + ($customerId == null ? 43 : $customerId.hashCode());
        String $customerName = this.getCustomerName();
        result = result * 59 + ($customerName == null ? 43 : $customerName.hashCode());
        String $billingAccountId = this.getBillingAccountId();
        result = result * 59 + ($billingAccountId == null ? 43 : $billingAccountId.hashCode());
        String $serviceId = this.getServiceId();
        result = result * 59 + ($serviceId == null ? 43 : $serviceId.hashCode());
        String $channel = this.getChannel();
        result = result * 59 + ($channel == null ? 43 : $channel.hashCode());
        return result;
    }

    public String toString() {
        return "OrderDTO(orderId=" + this.getOrderId() + ", parentOrderId=" + this.getParentOrderId() + ", type=" + this.getType() + ", externalId=" + this.getExternalId() + ", category=" + this.getCategory() + ", description=" + this.getDescription() + ", orderDate=" + this.getOrderDate() + ", completionDate=" + this.getCompletionDate() + ", requestedCompletionDate=" + this.getRequestedCompletionDate() + ", cancellationDate=" + this.getCancellationDate() + ", state=" + this.getState() + ", stateReason=" + this.getStateReason() + ", customerId=" + this.getCustomerId() + ", customerName=" + this.getCustomerName() + ", billingAccountId=" + this.getBillingAccountId() + ", serviceId=" + this.getServiceId() + ", channel=" + this.getChannel() + ")";
    }
}

