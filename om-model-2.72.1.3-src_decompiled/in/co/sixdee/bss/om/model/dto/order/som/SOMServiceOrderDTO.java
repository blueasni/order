/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 */
package in.co.sixdee.bss.om.model.dto.order.som;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import in.co.sixdee.bss.om.model.dto.order.Characteristic;
import in.co.sixdee.bss.om.model.dto.order.ProductSpecification;
import in.co.sixdee.bss.om.model.dto.order.RelatedParty;
import in.co.sixdee.bss.om.model.dto.productorder.OrderItemRelationship;
import java.io.Serializable;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown=true)
public class SOMServiceOrderDTO
implements Serializable {
    private static final long serialVersionUID = 1L;
    private String externalId;
    private String externalServiceId;
    private String category;
    private String priority;
    private String description;
    private String requestedCompletionDate;
    private String requestedStartDate;
    private String orderType;
    @JsonProperty(value="@type")
    private String type = null;
    private List<ServiceOrderItem> serviceOrderItem;
    private List<RelatedParty> relatedParty;

    public String getExternalId() {
        return this.externalId;
    }

    public String getExternalServiceId() {
        return this.externalServiceId;
    }

    public String getCategory() {
        return this.category;
    }

    public String getPriority() {
        return this.priority;
    }

    public String getDescription() {
        return this.description;
    }

    public String getRequestedCompletionDate() {
        return this.requestedCompletionDate;
    }

    public String getRequestedStartDate() {
        return this.requestedStartDate;
    }

    public String getOrderType() {
        return this.orderType;
    }

    public String getType() {
        return this.type;
    }

    public List<ServiceOrderItem> getServiceOrderItem() {
        return this.serviceOrderItem;
    }

    public List<RelatedParty> getRelatedParty() {
        return this.relatedParty;
    }

    public void setExternalId(String externalId) {
        this.externalId = externalId;
    }

    public void setExternalServiceId(String externalServiceId) {
        this.externalServiceId = externalServiceId;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setRequestedCompletionDate(String requestedCompletionDate) {
        this.requestedCompletionDate = requestedCompletionDate;
    }

    public void setRequestedStartDate(String requestedStartDate) {
        this.requestedStartDate = requestedStartDate;
    }

    public void setOrderType(String orderType) {
        this.orderType = orderType;
    }

    @JsonProperty(value="@type")
    public void setType(String type) {
        this.type = type;
    }

    public void setServiceOrderItem(List<ServiceOrderItem> serviceOrderItem) {
        this.serviceOrderItem = serviceOrderItem;
    }

    public void setRelatedParty(List<RelatedParty> relatedParty) {
        this.relatedParty = relatedParty;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof SOMServiceOrderDTO)) {
            return false;
        }
        SOMServiceOrderDTO other = (SOMServiceOrderDTO)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$externalId = this.getExternalId();
        String other$externalId = other.getExternalId();
        if (this$externalId == null ? other$externalId != null : !this$externalId.equals(other$externalId)) {
            return false;
        }
        String this$externalServiceId = this.getExternalServiceId();
        String other$externalServiceId = other.getExternalServiceId();
        if (this$externalServiceId == null ? other$externalServiceId != null : !this$externalServiceId.equals(other$externalServiceId)) {
            return false;
        }
        String this$category = this.getCategory();
        String other$category = other.getCategory();
        if (this$category == null ? other$category != null : !this$category.equals(other$category)) {
            return false;
        }
        String this$priority = this.getPriority();
        String other$priority = other.getPriority();
        if (this$priority == null ? other$priority != null : !this$priority.equals(other$priority)) {
            return false;
        }
        String this$description = this.getDescription();
        String other$description = other.getDescription();
        if (this$description == null ? other$description != null : !this$description.equals(other$description)) {
            return false;
        }
        String this$requestedCompletionDate = this.getRequestedCompletionDate();
        String other$requestedCompletionDate = other.getRequestedCompletionDate();
        if (this$requestedCompletionDate == null ? other$requestedCompletionDate != null : !this$requestedCompletionDate.equals(other$requestedCompletionDate)) {
            return false;
        }
        String this$requestedStartDate = this.getRequestedStartDate();
        String other$requestedStartDate = other.getRequestedStartDate();
        if (this$requestedStartDate == null ? other$requestedStartDate != null : !this$requestedStartDate.equals(other$requestedStartDate)) {
            return false;
        }
        String this$orderType = this.getOrderType();
        String other$orderType = other.getOrderType();
        if (this$orderType == null ? other$orderType != null : !this$orderType.equals(other$orderType)) {
            return false;
        }
        String this$type = this.getType();
        String other$type = other.getType();
        if (this$type == null ? other$type != null : !this$type.equals(other$type)) {
            return false;
        }
        List<ServiceOrderItem> this$serviceOrderItem = this.getServiceOrderItem();
        List<ServiceOrderItem> other$serviceOrderItem = other.getServiceOrderItem();
        if (this$serviceOrderItem == null ? other$serviceOrderItem != null : !((Object)this$serviceOrderItem).equals(other$serviceOrderItem)) {
            return false;
        }
        List<RelatedParty> this$relatedParty = this.getRelatedParty();
        List<RelatedParty> other$relatedParty = other.getRelatedParty();
        return !(this$relatedParty == null ? other$relatedParty != null : !((Object)this$relatedParty).equals(other$relatedParty));
    }

    protected boolean canEqual(Object other) {
        return other instanceof SOMServiceOrderDTO;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $externalId = this.getExternalId();
        result = result * 59 + ($externalId == null ? 43 : $externalId.hashCode());
        String $externalServiceId = this.getExternalServiceId();
        result = result * 59 + ($externalServiceId == null ? 43 : $externalServiceId.hashCode());
        String $category = this.getCategory();
        result = result * 59 + ($category == null ? 43 : $category.hashCode());
        String $priority = this.getPriority();
        result = result * 59 + ($priority == null ? 43 : $priority.hashCode());
        String $description = this.getDescription();
        result = result * 59 + ($description == null ? 43 : $description.hashCode());
        String $requestedCompletionDate = this.getRequestedCompletionDate();
        result = result * 59 + ($requestedCompletionDate == null ? 43 : $requestedCompletionDate.hashCode());
        String $requestedStartDate = this.getRequestedStartDate();
        result = result * 59 + ($requestedStartDate == null ? 43 : $requestedStartDate.hashCode());
        String $orderType = this.getOrderType();
        result = result * 59 + ($orderType == null ? 43 : $orderType.hashCode());
        String $type = this.getType();
        result = result * 59 + ($type == null ? 43 : $type.hashCode());
        List<ServiceOrderItem> $serviceOrderItem = this.getServiceOrderItem();
        result = result * 59 + ($serviceOrderItem == null ? 43 : ((Object)$serviceOrderItem).hashCode());
        List<RelatedParty> $relatedParty = this.getRelatedParty();
        result = result * 59 + ($relatedParty == null ? 43 : ((Object)$relatedParty).hashCode());
        return result;
    }

    public String toString() {
        return "SOMServiceOrderDTO(externalId=" + this.getExternalId() + ", externalServiceId=" + this.getExternalServiceId() + ", category=" + this.getCategory() + ", priority=" + this.getPriority() + ", description=" + this.getDescription() + ", requestedCompletionDate=" + this.getRequestedCompletionDate() + ", requestedStartDate=" + this.getRequestedStartDate() + ", orderType=" + this.getOrderType() + ", type=" + this.getType() + ", serviceOrderItem=" + this.getServiceOrderItem() + ", relatedParty=" + this.getRelatedParty() + ")";
    }

    @JsonIgnoreProperties(ignoreUnknown=true)
    public static class OrderItem
    implements Serializable {
        private static final long serialVersionUID = 1L;
        private String itemId;

        public String getItemId() {
            return this.itemId;
        }

        public void setItemId(String itemId) {
            this.itemId = itemId;
        }

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof OrderItem)) {
                return false;
            }
            OrderItem other = (OrderItem)o;
            if (!other.canEqual(this)) {
                return false;
            }
            String this$itemId = this.getItemId();
            String other$itemId = other.getItemId();
            return !(this$itemId == null ? other$itemId != null : !this$itemId.equals(other$itemId));
        }

        protected boolean canEqual(Object other) {
            return other instanceof OrderItem;
        }

        public int hashCode() {
            int PRIME = 59;
            int result = 1;
            String $itemId = this.getItemId();
            result = result * 59 + ($itemId == null ? 43 : $itemId.hashCode());
            return result;
        }

        public String toString() {
            return "SOMServiceOrderDTO.OrderItem(itemId=" + this.getItemId() + ")";
        }
    }

    @JsonIgnoreProperties(ignoreUnknown=true)
    public static class SOMService
    implements Serializable {
        private static final long serialVersionUID = 1L;
        private String id;
        private String href;
        private String category;
        private String name;
        private String state;
        private String type;
        private List<Characteristic> serviceCharacteristic;
        private ProductSpecification serviceSpecification;
        private List<OrderItemRelationship> serviceOrderItemRelationship;

        public String getId() {
            return this.id;
        }

        public String getHref() {
            return this.href;
        }

        public String getCategory() {
            return this.category;
        }

        public String getName() {
            return this.name;
        }

        public String getState() {
            return this.state;
        }

        public String getType() {
            return this.type;
        }

        public List<Characteristic> getServiceCharacteristic() {
            return this.serviceCharacteristic;
        }

        public ProductSpecification getServiceSpecification() {
            return this.serviceSpecification;
        }

        public List<OrderItemRelationship> getServiceOrderItemRelationship() {
            return this.serviceOrderItemRelationship;
        }

        public void setId(String id) {
            this.id = id;
        }

        public void setHref(String href) {
            this.href = href;
        }

        public void setCategory(String category) {
            this.category = category;
        }

        public void setName(String name) {
            this.name = name;
        }

        public void setState(String state) {
            this.state = state;
        }

        public void setType(String type) {
            this.type = type;
        }

        public void setServiceCharacteristic(List<Characteristic> serviceCharacteristic) {
            this.serviceCharacteristic = serviceCharacteristic;
        }

        public void setServiceSpecification(ProductSpecification serviceSpecification) {
            this.serviceSpecification = serviceSpecification;
        }

        public void setServiceOrderItemRelationship(List<OrderItemRelationship> serviceOrderItemRelationship) {
            this.serviceOrderItemRelationship = serviceOrderItemRelationship;
        }

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof SOMService)) {
                return false;
            }
            SOMService other = (SOMService)o;
            if (!other.canEqual(this)) {
                return false;
            }
            String this$id = this.getId();
            String other$id = other.getId();
            if (this$id == null ? other$id != null : !this$id.equals(other$id)) {
                return false;
            }
            String this$href = this.getHref();
            String other$href = other.getHref();
            if (this$href == null ? other$href != null : !this$href.equals(other$href)) {
                return false;
            }
            String this$category = this.getCategory();
            String other$category = other.getCategory();
            if (this$category == null ? other$category != null : !this$category.equals(other$category)) {
                return false;
            }
            String this$name = this.getName();
            String other$name = other.getName();
            if (this$name == null ? other$name != null : !this$name.equals(other$name)) {
                return false;
            }
            String this$state = this.getState();
            String other$state = other.getState();
            if (this$state == null ? other$state != null : !this$state.equals(other$state)) {
                return false;
            }
            String this$type = this.getType();
            String other$type = other.getType();
            if (this$type == null ? other$type != null : !this$type.equals(other$type)) {
                return false;
            }
            List<Characteristic> this$serviceCharacteristic = this.getServiceCharacteristic();
            List<Characteristic> other$serviceCharacteristic = other.getServiceCharacteristic();
            if (this$serviceCharacteristic == null ? other$serviceCharacteristic != null : !((Object)this$serviceCharacteristic).equals(other$serviceCharacteristic)) {
                return false;
            }
            ProductSpecification this$serviceSpecification = this.getServiceSpecification();
            ProductSpecification other$serviceSpecification = other.getServiceSpecification();
            if (this$serviceSpecification == null ? other$serviceSpecification != null : !this$serviceSpecification.equals(other$serviceSpecification)) {
                return false;
            }
            List<OrderItemRelationship> this$serviceOrderItemRelationship = this.getServiceOrderItemRelationship();
            List<OrderItemRelationship> other$serviceOrderItemRelationship = other.getServiceOrderItemRelationship();
            return !(this$serviceOrderItemRelationship == null ? other$serviceOrderItemRelationship != null : !((Object)this$serviceOrderItemRelationship).equals(other$serviceOrderItemRelationship));
        }

        protected boolean canEqual(Object other) {
            return other instanceof SOMService;
        }

        public int hashCode() {
            int PRIME = 59;
            int result = 1;
            String $id = this.getId();
            result = result * 59 + ($id == null ? 43 : $id.hashCode());
            String $href = this.getHref();
            result = result * 59 + ($href == null ? 43 : $href.hashCode());
            String $category = this.getCategory();
            result = result * 59 + ($category == null ? 43 : $category.hashCode());
            String $name = this.getName();
            result = result * 59 + ($name == null ? 43 : $name.hashCode());
            String $state = this.getState();
            result = result * 59 + ($state == null ? 43 : $state.hashCode());
            String $type = this.getType();
            result = result * 59 + ($type == null ? 43 : $type.hashCode());
            List<Characteristic> $serviceCharacteristic = this.getServiceCharacteristic();
            result = result * 59 + ($serviceCharacteristic == null ? 43 : ((Object)$serviceCharacteristic).hashCode());
            ProductSpecification $serviceSpecification = this.getServiceSpecification();
            result = result * 59 + ($serviceSpecification == null ? 43 : $serviceSpecification.hashCode());
            List<OrderItemRelationship> $serviceOrderItemRelationship = this.getServiceOrderItemRelationship();
            result = result * 59 + ($serviceOrderItemRelationship == null ? 43 : ((Object)$serviceOrderItemRelationship).hashCode());
            return result;
        }

        public String toString() {
            return "SOMServiceOrderDTO.SOMService(id=" + this.getId() + ", href=" + this.getHref() + ", category=" + this.getCategory() + ", name=" + this.getName() + ", state=" + this.getState() + ", type=" + this.getType() + ", serviceCharacteristic=" + this.getServiceCharacteristic() + ", serviceSpecification=" + this.getServiceSpecification() + ", serviceOrderItemRelationship=" + this.getServiceOrderItemRelationship() + ")";
        }
    }

    @JsonIgnoreProperties(ignoreUnknown=true)
    public static class ServiceOrderItem
    implements Serializable {
        private static final long serialVersionUID = 1L;
        private String id;
        private String action;
        @JsonProperty(value="@type")
        private String type = null;
        private SOMService service;

        public String getId() {
            return this.id;
        }

        public String getAction() {
            return this.action;
        }

        public String getType() {
            return this.type;
        }

        public SOMService getService() {
            return this.service;
        }

        public void setId(String id) {
            this.id = id;
        }

        public void setAction(String action) {
            this.action = action;
        }

        @JsonProperty(value="@type")
        public void setType(String type) {
            this.type = type;
        }

        public void setService(SOMService service) {
            this.service = service;
        }

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof ServiceOrderItem)) {
                return false;
            }
            ServiceOrderItem other = (ServiceOrderItem)o;
            if (!other.canEqual(this)) {
                return false;
            }
            String this$id = this.getId();
            String other$id = other.getId();
            if (this$id == null ? other$id != null : !this$id.equals(other$id)) {
                return false;
            }
            String this$action = this.getAction();
            String other$action = other.getAction();
            if (this$action == null ? other$action != null : !this$action.equals(other$action)) {
                return false;
            }
            String this$type = this.getType();
            String other$type = other.getType();
            if (this$type == null ? other$type != null : !this$type.equals(other$type)) {
                return false;
            }
            SOMService this$service = this.getService();
            SOMService other$service = other.getService();
            return !(this$service == null ? other$service != null : !((Object)this$service).equals(other$service));
        }

        protected boolean canEqual(Object other) {
            return other instanceof ServiceOrderItem;
        }

        public int hashCode() {
            int PRIME = 59;
            int result = 1;
            String $id = this.getId();
            result = result * 59 + ($id == null ? 43 : $id.hashCode());
            String $action = this.getAction();
            result = result * 59 + ($action == null ? 43 : $action.hashCode());
            String $type = this.getType();
            result = result * 59 + ($type == null ? 43 : $type.hashCode());
            SOMService $service = this.getService();
            result = result * 59 + ($service == null ? 43 : ((Object)$service).hashCode());
            return result;
        }

        public String toString() {
            return "SOMServiceOrderDTO.ServiceOrderItem(id=" + this.getId() + ", action=" + this.getAction() + ", type=" + this.getType() + ", service=" + this.getService() + ")";
        }
    }
}

