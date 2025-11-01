/*
 * Decompiled with CFR 0.152.
 */
package in.co.sixdee.bss.common.core;

import in.co.sixdee.bss.common.constants.ApiConstants;
import java.util.List;

public class CommonException
extends RuntimeException {
    private static final long serialVersionUID = 1L;
    private ApiConstants.HttpConstants status;
    private String message;
    private List<String> errors;

    public CommonException(ApiConstants.HttpConstants status, String message, List<String> errors) {
        this.status = status;
        this.message = message;
        this.errors = errors;
    }

    public CommonException(ApiConstants.HttpConstants status, String message, String error) {
        this.status = status;
        this.message = message;
        this.errors = List.of(error);
    }

    public CommonException(ApiConstants.HttpConstants status, String message) {
        this.status = status;
        this.message = message;
    }

    public CommonException(String msg) {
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

