/*
 * Decompiled with CFR 0.152.
 */
package in.co.sixdee.bss.om.model.dto;

import java.io.Serializable;
import java.util.Set;

public class WorkflowRequest
implements Serializable {
    private static final long serialVersionUID = 7842041272462555005L;
    private String orderId;
    private String subOrderId;
    private String externalId;
    private String action;
    private String stageId;
    private Set<Orders> orders;
    private String batchId;

    public String getOrderId() {
        return this.orderId;
    }

    public String getSubOrderId() {
        return this.subOrderId;
    }

    public String getExternalId() {
        return this.externalId;
    }

    public String getAction() {
        return this.action;
    }

    public String getStageId() {
        return this.stageId;
    }

    public Set<Orders> getOrders() {
        return this.orders;
    }

    public String getBatchId() {
        return this.batchId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public void setSubOrderId(String subOrderId) {
        this.subOrderId = subOrderId;
    }

    public void setExternalId(String externalId) {
        this.externalId = externalId;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public void setStageId(String stageId) {
        this.stageId = stageId;
    }

    public void setOrders(Set<Orders> orders) {
        this.orders = orders;
    }

    public void setBatchId(String batchId) {
        this.batchId = batchId;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof WorkflowRequest)) {
            return false;
        }
        WorkflowRequest other = (WorkflowRequest)o;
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
        String this$externalId = this.getExternalId();
        String other$externalId = other.getExternalId();
        if (this$externalId == null ? other$externalId != null : !this$externalId.equals(other$externalId)) {
            return false;
        }
        String this$action = this.getAction();
        String other$action = other.getAction();
        if (this$action == null ? other$action != null : !this$action.equals(other$action)) {
            return false;
        }
        String this$stageId = this.getStageId();
        String other$stageId = other.getStageId();
        if (this$stageId == null ? other$stageId != null : !this$stageId.equals(other$stageId)) {
            return false;
        }
        Set<Orders> this$orders = this.getOrders();
        Set<Orders> other$orders = other.getOrders();
        if (this$orders == null ? other$orders != null : !((Object)this$orders).equals(other$orders)) {
            return false;
        }
        String this$batchId = this.getBatchId();
        String other$batchId = other.getBatchId();
        return !(this$batchId == null ? other$batchId != null : !this$batchId.equals(other$batchId));
    }

    protected boolean canEqual(Object other) {
        return other instanceof WorkflowRequest;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $orderId = this.getOrderId();
        result = result * 59 + ($orderId == null ? 43 : $orderId.hashCode());
        String $subOrderId = this.getSubOrderId();
        result = result * 59 + ($subOrderId == null ? 43 : $subOrderId.hashCode());
        String $externalId = this.getExternalId();
        result = result * 59 + ($externalId == null ? 43 : $externalId.hashCode());
        String $action = this.getAction();
        result = result * 59 + ($action == null ? 43 : $action.hashCode());
        String $stageId = this.getStageId();
        result = result * 59 + ($stageId == null ? 43 : $stageId.hashCode());
        Set<Orders> $orders = this.getOrders();
        result = result * 59 + ($orders == null ? 43 : ((Object)$orders).hashCode());
        String $batchId = this.getBatchId();
        result = result * 59 + ($batchId == null ? 43 : $batchId.hashCode());
        return result;
    }

    public String toString() {
        return "WorkflowRequest(orderId=" + this.getOrderId() + ", subOrderId=" + this.getSubOrderId() + ", externalId=" + this.getExternalId() + ", action=" + this.getAction() + ", stageId=" + this.getStageId() + ", orders=" + this.getOrders() + ", batchId=" + this.getBatchId() + ")";
    }

    public static class SubOrders
    implements Serializable {
        private static final long serialVersionUID = 1L;
        private String subOrderId;
        private String statusReason;

        public String getSubOrderId() {
            return this.subOrderId;
        }

        public String getStatusReason() {
            return this.statusReason;
        }

        public void setSubOrderId(String subOrderId) {
            this.subOrderId = subOrderId;
        }

        public void setStatusReason(String statusReason) {
            this.statusReason = statusReason;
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
            String this$subOrderId = this.getSubOrderId();
            String other$subOrderId = other.getSubOrderId();
            if (this$subOrderId == null ? other$subOrderId != null : !this$subOrderId.equals(other$subOrderId)) {
                return false;
            }
            String this$statusReason = this.getStatusReason();
            String other$statusReason = other.getStatusReason();
            return !(this$statusReason == null ? other$statusReason != null : !this$statusReason.equals(other$statusReason));
        }

        protected boolean canEqual(Object other) {
            return other instanceof SubOrders;
        }

        public int hashCode() {
            int PRIME = 59;
            int result = 1;
            String $subOrderId = this.getSubOrderId();
            result = result * 59 + ($subOrderId == null ? 43 : $subOrderId.hashCode());
            String $statusReason = this.getStatusReason();
            result = result * 59 + ($statusReason == null ? 43 : $statusReason.hashCode());
            return result;
        }

        public String toString() {
            return "WorkflowRequest.SubOrders(subOrderId=" + this.getSubOrderId() + ", statusReason=" + this.getStatusReason() + ")";
        }
    }

    public static class Orders
    implements Serializable {
        private static final long serialVersionUID = 1L;
        private String orderId;
        private String orderType;
        private String state;
        private String statusReason;
        private Set<SubOrders> subOrders;

        public String getOrderId() {
            return this.orderId;
        }

        public String getOrderType() {
            return this.orderType;
        }

        public String getState() {
            return this.state;
        }

        public String getStatusReason() {
            return this.statusReason;
        }

        public Set<SubOrders> getSubOrders() {
            return this.subOrders;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }

        public void setOrderType(String orderType) {
            this.orderType = orderType;
        }

        public void setState(String state) {
            this.state = state;
        }

        public void setStatusReason(String statusReason) {
            this.statusReason = statusReason;
        }

        public void setSubOrders(Set<SubOrders> subOrders) {
            this.subOrders = subOrders;
        }

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof Orders)) {
                return false;
            }
            Orders other = (Orders)o;
            if (!other.canEqual(this)) {
                return false;
            }
            String this$orderId = this.getOrderId();
            String other$orderId = other.getOrderId();
            if (this$orderId == null ? other$orderId != null : !this$orderId.equals(other$orderId)) {
                return false;
            }
            String this$orderType = this.getOrderType();
            String other$orderType = other.getOrderType();
            if (this$orderType == null ? other$orderType != null : !this$orderType.equals(other$orderType)) {
                return false;
            }
            String this$state = this.getState();
            String other$state = other.getState();
            if (this$state == null ? other$state != null : !this$state.equals(other$state)) {
                return false;
            }
            String this$statusReason = this.getStatusReason();
            String other$statusReason = other.getStatusReason();
            if (this$statusReason == null ? other$statusReason != null : !this$statusReason.equals(other$statusReason)) {
                return false;
            }
            Set<SubOrders> this$subOrders = this.getSubOrders();
            Set<SubOrders> other$subOrders = other.getSubOrders();
            return !(this$subOrders == null ? other$subOrders != null : !((Object)this$subOrders).equals(other$subOrders));
        }

        protected boolean canEqual(Object other) {
            return other instanceof Orders;
        }

        public int hashCode() {
            int PRIME = 59;
            int result = 1;
            String $orderId = this.getOrderId();
            result = result * 59 + ($orderId == null ? 43 : $orderId.hashCode());
            String $orderType = this.getOrderType();
            result = result * 59 + ($orderType == null ? 43 : $orderType.hashCode());
            String $state = this.getState();
            result = result * 59 + ($state == null ? 43 : $state.hashCode());
            String $statusReason = this.getStatusReason();
            result = result * 59 + ($statusReason == null ? 43 : $statusReason.hashCode());
            Set<SubOrders> $subOrders = this.getSubOrders();
            result = result * 59 + ($subOrders == null ? 43 : ((Object)$subOrders).hashCode());
            return result;
        }

        public String toString() {
            return "WorkflowRequest.Orders(orderId=" + this.getOrderId() + ", orderType=" + this.getOrderType() + ", state=" + this.getState() + ", statusReason=" + this.getStatusReason() + ", subOrders=" + this.getSubOrders() + ")";
        }
    }
}

