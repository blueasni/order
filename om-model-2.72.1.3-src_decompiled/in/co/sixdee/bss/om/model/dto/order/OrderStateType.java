/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonCreator
 *  com.fasterxml.jackson.annotation.JsonValue
 */
package in.co.sixdee.bss.om.model.dto.order;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum OrderStateType {
    ACKNOWLEDGED("Acknowledged"),
    REJECTED("Rejected"),
    PENDING("Pending"),
    HELD("Held"),
    INPROGRESS("InProgress"),
    CANCELLED("Cancelled"),
    COMPLETED("Completed"),
    FAILED("Failed"),
    PARTIAL("Partial"),
    ASSESSINGCANCELLATION("AssessingCancellation"),
    PENDINGCANCELLATION("PendingCancellation");

    private String value;

    private OrderStateType(String value) {
        this.value = value;
    }

    @JsonValue
    public String toString() {
        return String.valueOf(this.value);
    }

    @JsonCreator
    public static OrderStateType fromValue(String text) {
        for (OrderStateType b : OrderStateType.values()) {
            if (!String.valueOf(b.value).equals(text)) continue;
            return b;
        }
        return null;
    }
}

