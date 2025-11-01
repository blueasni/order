/*
 * Decompiled with CFR 0.152.
 */
package in.co.sixdee.bss.common.vaidation;

import in.co.sixdee.bss.common.core.ErrorDetail;
import java.util.List;

public class RequestValidationException
extends RuntimeException {
    private static final long serialVersionUID = 1L;
    private List<ErrorDetail> errorDetails;
    private String msg;

    public RequestValidationException(String msg) {
        super(msg);
        this.msg = msg;
    }

    public RequestValidationException(String msg, List<ErrorDetail> errorDetails) {
        super(msg);
        this.msg = msg;
        this.errorDetails = errorDetails;
    }

    public List<ErrorDetail> getErrorDetails() {
        return this.errorDetails;
    }

    public String getMsg() {
        return this.msg;
    }
}

