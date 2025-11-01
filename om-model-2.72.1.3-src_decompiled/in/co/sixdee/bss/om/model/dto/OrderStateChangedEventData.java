/*
 * Decompiled with CFR 0.152.
 */
package in.co.sixdee.bss.om.model.dto;

public class OrderStateChangedEventData {
    private String orderId;
    private String subOrderId;
    private String state;
    private String stateReason;
    private String stageName;
    private boolean commonStage;

    public OrderStateChangedEventData(Builder builder) {
        this.orderId = builder.orderId;
        this.subOrderId = builder.subOrderId;
        this.state = builder.state;
        this.stateReason = builder.stateReason;
        this.stageName = builder.stageName;
        this.commonStage = builder.commonStage;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public String getSubOrderId() {
        return this.subOrderId;
    }

    public String getState() {
        return this.state;
    }

    public String getStateReason() {
        return this.stateReason;
    }

    public String getStageName() {
        return this.stageName;
    }

    public boolean isCommonStage() {
        return this.commonStage;
    }

    public static class Builder {
        private String orderId;
        private String subOrderId;
        private String state;
        private String stateReason;
        private String stageName;
        private boolean commonStage;

        private Builder() {
        }

        public static Builder newInstance() {
            return new Builder();
        }

        public Builder orderId(String orderId) {
            this.orderId = orderId;
            return this;
        }

        public Builder subOrderId(String subOrderId) {
            this.subOrderId = subOrderId;
            return this;
        }

        public Builder state(String state) {
            this.state = state;
            return this;
        }

        public Builder stateReason(String stateReason) {
            this.stateReason = stateReason;
            return this;
        }

        public Builder stageName(String stageName) {
            this.stageName = stageName;
            return this;
        }

        public Builder commonStage(boolean commonStage) {
            this.commonStage = commonStage;
            return this;
        }

        public OrderStateChangedEventData build() {
            return new OrderStateChangedEventData(this);
        }
    }
}

