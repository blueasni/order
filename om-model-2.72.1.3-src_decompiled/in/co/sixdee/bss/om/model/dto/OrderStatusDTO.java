/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 */
package in.co.sixdee.bss.om.model.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.io.Serializable;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown=true)
public class OrderStatusDTO
implements Serializable {
    private static final long serialVersionUID = 1L;
    private String orderId;
    private String subOrderId;
    private String stageId;
    private String entityType;
    private String oldStatus;
    private String newStatus;
    private String statusReason;
    private List<SubOrders> subOrders;

    public String getOrderId() {
        return this.orderId;
    }

    public String getSubOrderId() {
        return this.subOrderId;
    }

    public String getStageId() {
        return this.stageId;
    }

    public String getEntityType() {
        return this.entityType;
    }

    public String getOldStatus() {
        return this.oldStatus;
    }

    public String getNewStatus() {
        return this.newStatus;
    }

    public String getStatusReason() {
        return this.statusReason;
    }

    public List<SubOrders> getSubOrders() {
        return this.subOrders;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public void setSubOrderId(String subOrderId) {
        this.subOrderId = subOrderId;
    }

    public void setStageId(String stageId) {
        this.stageId = stageId;
    }

    public void setEntityType(String entityType) {
        this.entityType = entityType;
    }

    public void setOldStatus(String oldStatus) {
        this.oldStatus = oldStatus;
    }

    public void setNewStatus(String newStatus) {
        this.newStatus = newStatus;
    }

    public void setStatusReason(String statusReason) {
        this.statusReason = statusReason;
    }

    public void setSubOrders(List<SubOrders> subOrders) {
        this.subOrders = subOrders;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof OrderStatusDTO)) {
            return false;
        }
        OrderStatusDTO other = (OrderStatusDTO)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$orderId = this.getOrderId();
        String other$orderId = other.getOrderId();
        if (this$orderId == null ? other$orderId != null : !this$orderId.equals(other$orderId)) {
            return false;
        }
        String this$subOrderId = this.getSubOrderId();
        String other$subOrderId = other.getSubOrderId();
        if (this$subOrderId == null ? other$subOrderId != null : !this$subOrderId.equals(other$subOrderId)) {
            return false;
        }
        String this$stageId = this.getStageId();
        String other$stageId = other.getStageId();
        if (this$stageId == null ? other$stageId != null : !this$stageId.equals(other$stageId)) {
            return false;
        }
        String this$entityType = this.getEntityType();
        String other$entityType = other.getEntityType();
        if (this$entityType == null ? other$entityType != null : !this$entityType.equals(other$entityType)) {
            return false;
        }
        String this$oldStatus = this.getOldStatus();
        String other$oldStatus = other.getOldStatus();
        if (this$oldStatus == null ? other$oldStatus != null : !this$oldStatus.equals(other$oldStatus)) {
            return false;
        }
        String this$newStatus = this.getNewStatus();
        String other$newStatus = other.getNewStatus();
        if (this$newStatus == null ? other$newStatus != null : !this$newStatus.equals(other$newStatus)) {
            return false;
        }
        String this$statusReason = this.getStatusReason();
        String other$statusReason = other.getStatusReason();
        if (this$statusReason == null ? other$statusReason != null : !this$statusReason.equals(other$statusReason)) {
            return false;
        }
        List<SubOrders> this$subOrders = this.getSubOrders();
        List<SubOrders> other$subOrders = other.getSubOrders();
        return !(this$subOrders == null ? other$subOrders != null : !((Object)this$subOrders).equals(other$subOrders));
    }

    protected boolean canEqual(Object other) {
        return other instanceof OrderStatusDTO;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $orderId = this.getOrderId();
        result = result * 59 + ($orderId == null ? 43 : $orderId.hashCode());
        String $subOrderId = this.getSubOrderId();
        result = result * 59 + ($subOrderId == null ? 43 : $subOrderId.hashCode());
        String $stageId = this.getStageId();
        result = result * 59 + ($stageId == null ? 43 : $stageId.hashCode());
        String $entityType = this.getEntityType();
        result = result * 59 + ($entityType == null ? 43 : $entityType.hashCode());
        String $oldStatus = this.getOldStatus();
        result = result * 59 + ($oldStatus == null ? 43 : $oldStatus.hashCode());
        String $newStatus = this.getNewStatus();
        result = result * 59 + ($newStatus == null ? 43 : $newStatus.hashCode());
        String $statusReason = this.getStatusReason();
        result = result * 59 + ($statusReason == null ? 43 : $statusReason.hashCode());
        List<SubOrders> $subOrders = this.getSubOrders();
        result = result * 59 + ($subOrders == null ? 43 : ((Object)$subOrders).hashCode());
        return result;
    }

    public String toString() {
        return "OrderStatusDTO(orderId=" + this.getOrderId() + ", subOrderId=" + this.getSubOrderId() + ", stageId=" + this.getStageId() + ", entityType=" + this.getEntityType() + ", oldStatus=" + this.getOldStatus() + ", newStatus=" + this.getNewStatus() + ", statusReason=" + this.getStatusReason() + ", subOrders=" + this.getSubOrders() + ")";
    }

    @JsonIgnoreProperties(ignoreUnknown=true)
    public static class SubOrders
    implements Serializable {
        private static final long serialVersionUID = 1L;
        private String orderId;
        private String subOrderId;
        private String entityType;
        private String oldStatus;
        private String newStatus;
        private String statusReason;
        private List<OrderStages> orderStages;

        public String getOrderId() {
            return this.orderId;
        }

        public String getSubOrderId() {
            return this.subOrderId;
        }

        public String getEntityType() {
            return this.entityType;
        }

        public String getOldStatus() {
            return this.oldStatus;
        }

        public String getNewStatus() {
            return this.newStatus;
        }

        public String getStatusReason() {
            return this.statusReason;
        }

        public List<OrderStages> getOrderStages() {
            return this.orderStages;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }

        public void setSubOrderId(String subOrderId) {
            this.subOrderId = subOrderId;
        }

        public void setEntityType(String entityType) {
            this.entityType = entityType;
        }

        public void setOldStatus(String oldStatus) {
            this.oldStatus = oldStatus;
        }

        public void setNewStatus(String newStatus) {
            this.newStatus = newStatus;
        }

        public void setStatusReason(String statusReason) {
            this.statusReason = statusReason;
        }

        public void setOrderStages(List<OrderStages> orderStages) {
            this.orderStages = orderStages;
        }

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof SubOrders)) {
                return false;
            }
            SubOrders other = (SubOrders)o;
            if (!other.canEqual(this)) {
                return false;
            }
            String this$orderId = this.getOrderId();
            String other$orderId = other.getOrderId();
            if (this$orderId == null ? other$orderId != null : !this$orderId.equals(other$orderId)) {
                return false;
            }
            String this$subOrderId = this.getSubOrderId();
            String other$subOrderId = other.getSubOrderId();
            if (this$subOrderId == null ? other$subOrderId != null : !this$subOrderId.equals(other$subOrderId)) {
                return false;
            }
            String this$entityType = this.getEntityType();
            String other$entityType = other.getEntityType();
            if (this$entityType == null ? other$entityType != null : !this$entityType.equals(other$entityType)) {
                return false;
            }
            String this$oldStatus = this.getOldStatus();
            String other$oldStatus = other.getOldStatus();
            if (this$oldStatus == null ? other$oldStatus != null : !this$oldStatus.equals(other$oldStatus)) {
                return false;
            }
            String this$newStatus = this.getNewStatus();
            String other$newStatus = other.getNewStatus();
            if (this$newStatus == null ? other$newStatus != null : !this$newStatus.equals(other$newStatus)) {
                return false;
            }
            String this$statusReason = this.getStatusReason();
            String other$statusReason = other.getStatusReason();
            if (this$statusReason == null ? other$statusReason != null : !this$statusReason.equals(other$statusReason)) {
                return false;
            }
            List<OrderStages> this$orderStages = this.getOrderStages();
            List<OrderStages> other$orderStages = other.getOrderStages();
            return !(this$orderStages == null ? other$orderStages != null : !((Object)this$orderStages).equals(other$orderStages));
        }

        protected boolean canEqual(Object other) {
            return other instanceof SubOrders;
        }

        public int hashCode() {
            int PRIME = 59;
            int result = 1;
            String $orderId = this.getOrderId();
            result = result * 59 + ($orderId == null ? 43 : $orderId.hashCode());
            String $subOrderId = this.getSubOrderId();
            result = result * 59 + ($subOrderId == null ? 43 : $subOrderId.hashCode());
            String $entityType = this.getEntityType();
            result = result * 59 + ($entityType == null ? 43 : $entityType.hashCode());
            String $oldStatus = this.getOldStatus();
            result = result * 59 + ($oldStatus == null ? 43 : $oldStatus.hashCode());
            String $newStatus = this.getNewStatus();
            result = result * 59 + ($newStatus == null ? 43 : $newStatus.hashCode());
            String $statusReason = this.getStatusReason();
            result = result * 59 + ($statusReason == null ? 43 : $statusReason.hashCode());
            List<OrderStages> $orderStages = this.getOrderStages();
            result = result * 59 + ($orderStages == null ? 43 : ((Object)$orderStages).hashCode());
            return result;
        }

        public String toString() {
            return "OrderStatusDTO.SubOrders(orderId=" + this.getOrderId() + ", subOrderId=" + this.getSubOrderId() + ", entityType=" + this.getEntityType() + ", oldStatus=" + this.getOldStatus() + ", newStatus=" + this.getNewStatus() + ", statusReason=" + this.getStatusReason() + ", orderStages=" + this.getOrderStages() + ")";
        }

        @JsonIgnoreProperties(ignoreUnknown=true)
        public static class OrderStages
        implements Serializable {
            private static final long serialVersionUID = 1L;
            private String orderId;
            private String subOrderId;
            private String stageId;
            private String entityType;
            private String oldStatus;
            private String newStatus;
            private String statusReason;
            private String failureCode;
            private String failureReason;

            public String getOrderId() {
                return this.orderId;
            }

            public String getSubOrderId() {
                return this.subOrderId;
            }

            public String getStageId() {
                return this.stageId;
            }

            public String getEntityType() {
                return this.entityType;
            }

            public String getOldStatus() {
                return this.oldStatus;
            }

            public String getNewStatus() {
                return this.newStatus;
            }

            public String getStatusReason() {
                return this.statusReason;
            }

            public String getFailureCode() {
                return this.failureCode;
            }

            public String getFailureReason() {
                return this.failureReason;
            }

            public void setOrderId(String orderId) {
                this.orderId = orderId;
            }

            public void setSubOrderId(String subOrderId) {
                this.subOrderId = subOrderId;
            }

            public void setStageId(String stageId) {
                this.stageId = stageId;
            }

            public void setEntityType(String entityType) {
                this.entityType = entityType;
            }

            public void setOldStatus(String oldStatus) {
                this.oldStatus = oldStatus;
            }

            public void setNewStatus(String newStatus) {
                this.newStatus = newStatus;
            }

            public void setStatusReason(String statusReason) {
                this.statusReason = statusReason;
            }

            public void setFailureCode(String failureCode) {
                this.failureCode = failureCode;
            }

            public void setFailureReason(String failureReason) {
                this.failureReason = failureReason;
            }

            public boolean equals(Object o) {
                if (o == this) {
                    return true;
                }
                if (!(o instanceof OrderStages)) {
                    return false;
                }
                OrderStages other = (OrderStages)o;
                if (!other.canEqual(this)) {
                    return false;
                }
                String this$orderId = this.getOrderId();
                String other$orderId = other.getOrderId();
                if (this$orderId == null ? other$orderId != null : !this$orderId.equals(other$orderId)) {
                    return false;
                }
                String this$subOrderId = this.getSubOrderId();
                String other$subOrderId = other.getSubOrderId();
                if (this$subOrderId == null ? other$subOrderId != null : !this$subOrderId.equals(other$subOrderId)) {
                    return false;
                }
                String this$stageId = this.getStageId();
                String other$stageId = other.getStageId();
                if (this$stageId == null ? other$stageId != null : !this$stageId.equals(other$stageId)) {
                    return false;
                }
                String this$entityType = this.getEntityType();
                String other$entityType = other.getEntityType();
                if (this$entityType == null ? other$entityType != null : !this$entityType.equals(other$entityType)) {
                    return false;
                }
                String this$oldStatus = this.getOldStatus();
                String other$oldStatus = other.getOldStatus();
                if (this$oldStatus == null ? other$oldStatus != null : !this$oldStatus.equals(other$oldStatus)) {
                    return false;
                }
                String this$newStatus = this.getNewStatus();
                String other$newStatus = other.getNewStatus();
                if (this$newStatus == null ? other$newStatus != null : !this$newStatus.equals(other$newStatus)) {
                    return false;
                }
                String this$statusReason = this.getStatusReason();
                String other$statusReason = other.getStatusReason();
                if (this$statusReason == null ? other$statusReason != null : !this$statusReason.equals(other$statusReason)) {
                    return false;
                }
                String this$failureCode = this.getFailureCode();
                String other$failureCode = other.getFailureCode();
                if (this$failureCode == null ? other$failureCode != null : !this$failureCode.equals(other$failureCode)) {
                    return false;
                }
                String this$failureReason = this.getFailureReason();
                String other$failureReason = other.getFailureReason();
                return !(this$failureReason == null ? other$failureReason != null : !this$failureReason.equals(other$failureReason));
            }

            protected boolean canEqual(Object other) {
                return other instanceof OrderStages;
            }

            public int hashCode() {
                int PRIME = 59;
                int result = 1;
                String $orderId = this.getOrderId();
                result = result * 59 + ($orderId == null ? 43 : $orderId.hashCode());
                String $subOrderId = this.getSubOrderId();
                result = result * 59 + ($subOrderId == null ? 43 : $subOrderId.hashCode());
                String $stageId = this.getStageId();
                result = result * 59 + ($stageId == null ? 43 : $stageId.hashCode());
                String $entityType = this.getEntityType();
                result = result * 59 + ($entityType == null ? 43 : $entityType.hashCode());
                String $oldStatus = this.getOldStatus();
                result = result * 59 + ($oldStatus == null ? 43 : $oldStatus.hashCode());
                String $newStatus = this.getNewStatus();
                result = result * 59 + ($newStatus == null ? 43 : $newStatus.hashCode());
                String $statusReason = this.getStatusReason();
                result = result * 59 + ($statusReason == null ? 43 : $statusReason.hashCode());
                String $failureCode = this.getFailureCode();
                result = result * 59 + ($failureCode == null ? 43 : $failureCode.hashCode());
                String $failureReason = this.getFailureReason();
                result = result * 59 + ($failureReason == null ? 43 : $failureReason.hashCode());
                return result;
            }

            public String toString() {
                return "OrderStatusDTO.SubOrders.OrderStages(orderId=" + this.getOrderId() + ", subOrderId=" + this.getSubOrderId() + ", stageId=" + this.getStageId() + ", entityType=" + this.getEntityType() + ", oldStatus=" + this.getOldStatus() + ", newStatus=" + this.getNewStatus() + ", statusReason=" + this.getStatusReason() + ", failureCode=" + this.getFailureCode() + ", failureReason=" + this.getFailureReason() + ")";
            }
        }
    }
}

