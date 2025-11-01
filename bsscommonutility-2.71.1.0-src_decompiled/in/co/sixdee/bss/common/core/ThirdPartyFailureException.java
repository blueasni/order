/*
 * Decompiled with CFR 0.152.
 */
package in.co.sixdee.bss.common.core;

public class ThirdPartyFailureException
extends RuntimeException {
    private static final long serialVersionUID = 1L;
    private String statusValue;
    private String response;
    private String httpStatus;

    public ThirdPartyFailureException(String httpStatus, String statusValue, String response) {
        this.httpStatus = httpStatus;
        this.statusValue = statusValue;
        this.response = response;
    }

    public String getHttpStatus() {
        return this.httpStatus;
    }

    public String getResponse() {
        return this.response;
    }

    public String getStatusValue() {
        return this.statusValue;
    }
}

