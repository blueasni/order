/*
 * Decompiled with CFR 0.152.
 */
package in.co.sixdee.bss.common.vaidation;

import in.co.sixdee.bss.common.constants.ApiConstants;
import java.util.Arrays;
import java.util.List;

public class SchemaNotFoundException
extends RuntimeException {
    private static final long serialVersionUID = 1L;
    private ApiConstants.HttpConstants status;
    private String message;
    private List<String> errors;

    public SchemaNotFoundException(ApiConstants.HttpConstants status, String message, List<String> errors) {
        this.status = status;
        this.message = message;
        this.errors = errors;
    }

    public SchemaNotFoundException(ApiConstants.HttpConstants status, String message, String error) {
        this.status = status;
        this.message = message;
        this.errors = Arrays.asList(error);
    }

    public SchemaNotFoundException(ApiConstants.HttpConstants status, String message) {
        this.status = status;
        this.message = message;
    }

    public SchemaNotFoundException(String msg) {
        this.message = msg;
    }

    public ApiConstants.HttpConstants getStatus() {
        return this.status;
    }

    public void setStatus(ApiConstants.HttpConstants status) {
        this.status = status;
    }

    @Override
    public String getMessage() {
        return this.message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public List<String> getErrors() {
        return this.errors;
    }

    public void setErrors(List<String> errors) {
        this.errors = errors;
    }
}

