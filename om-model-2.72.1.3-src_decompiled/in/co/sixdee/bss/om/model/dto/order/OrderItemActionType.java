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

public enum OrderItemActionType {
    ADD("add"),
    MODIFY("modify"),
    DELETE("delete"),
    NOCHANGE("noChange"),
    SUSPEND("suspend"),
    RESUME("resume"),
    RENEW("renew");

    private String value;

    private OrderItemActionType(String value) {
        this.value = value;
    }

    @JsonValue
    public String toString() {
        return String.valueOf(this.value);
    }

    @JsonCreator
    public static OrderItemActionType fromValue(String text) {
        for (OrderItemActionType b : OrderItemActionType.values()) {
            if (!String.valueOf(b.value).equals(text)) continue;
            return b;
        }
        return null;
    }
}

