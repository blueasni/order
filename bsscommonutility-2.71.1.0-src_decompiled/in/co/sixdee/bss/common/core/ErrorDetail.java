/*
 * Decompiled with CFR 0.152.
 */
package in.co.sixdee.bss.common.core;

import java.io.Serializable;

public class ErrorDetail
implements Serializable {
    private static final long serialVersionUID = 1L;
    private String field;
    private String message;

    public ErrorDetail() {
    }

    public ErrorDetail(String field, String message) {
        this.field = field;
        this.message = message;
    }

    public String getField() {
        return this.field;
    }

    public String getMessage() {
        return this.message;
    }

    public void setField(String field) {
        this.field = field;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}

