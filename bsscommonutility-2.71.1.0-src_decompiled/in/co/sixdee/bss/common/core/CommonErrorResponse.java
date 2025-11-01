/*
 * Decompiled with CFR 0.152.
 */
package in.co.sixdee.bss.common.core;

import in.co.sixdee.bss.common.core.ErrorDetail;
import in.co.sixdee.bss.common.core.PendingOrders;
import java.util.List;

public class CommonErrorResponse {
    private final String traceId;
    private final String requestId;
    private final String timestamp;
    private final String code;
    private final String status;
    private final String message;
    private final String orderId;
    private final List<ErrorDetail> errors;
    private final List<PendingOrders> pendingOrders;

    public CommonErrorResponse(Builder builder) {
        this.requestId = builder.requestId;
        this.timestamp = builder.timestamp;
        this.code = builder.code;
        this.status = builder.status;
        this.message = builder.message;
        this.errors = builder.errors;
        this.traceId = builder.traceId;
        this.pendingOrders = builder.pendingOrders;
        this.orderId = builder.orderId;
    }

    public String getTraceId() {
        return this.traceId;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public String getTimestamp() {
        return this.timestamp;
    }

    public String getCode() {
        return this.code;
    }

    public String getStatus() {
        return this.status;
    }

    public String getMessage() {
        return this.message;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public List<ErrorDetail> getErrors() {
        return this.errors;
    }

    public List<PendingOrders> getPendingOrders() {
        return this.pendingOrders;
    }

    public String toString() {
        return "CommonErrorResponse(traceId=" + this.getTraceId() + ", requestId=" + this.getRequestId() + ", timestamp=" + this.getTimestamp() + ", code=" + this.getCode() + ", status=" + this.getStatus() + ", message=" + this.getMessage() + ", orderId=" + this.getOrderId() + ", errors=" + this.getErrors() + ", pendingOrders=" + this.getPendingOrders() + ")";
    }

    public static class Builder {
        private String requestId;
        private String timestamp;
        private String code;
        private String status;
        private String message;
        private String traceId;
        private String orderId;
        private List<ErrorDetail> errors;
        private List<PendingOrders> pendingOrders;

        public static Builder getInstance() {
            return new Builder();
        }

        private Builder() {
        }

        public Builder setRequestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public Builder setTraceId(String traceId) {
            this.traceId = traceId;
            return this;
        }

        public Builder setTimestamp(String timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        public Builder setCode(String code) {
            this.code = code;
            return this;
        }

        public Builder setStatus(String status) {
            this.status = status;
            return this;
        }

        public Builder setMessage(String message) {
            this.message = message;
            return this;
        }

        public Builder setErrors(List<ErrorDetail> errors) {
            this.errors = errors;
            return this;
        }

        public Builder setPendingOrders(List<PendingOrders> pendingOrders) {
            this.pendingOrders = pendingOrders;
            return this;
        }

        public Builder setOrderId(String orderId) {
            this.orderId = orderId;
            return this;
        }

        public CommonErrorResponse build() {
            return new CommonErrorResponse(this);
        }
    }
}

