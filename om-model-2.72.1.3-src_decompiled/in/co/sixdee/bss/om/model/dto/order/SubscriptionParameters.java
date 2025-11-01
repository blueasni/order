/*
 * Decompiled with CFR 0.152.
 */
package in.co.sixdee.bss.om.model.dto.order;

import java.io.Serializable;

public class SubscriptionParameters
implements Serializable {
    private String paramName;
    private String paramId;
    private String paramReferenceId;
    private String paramSeq;
    private String paramSystem;
    private String paramValue;
    private String status;

    public String getParamName() {
        return this.paramName;
    }

    public String getParamId() {
        return this.paramId;
    }

    public String getParamReferenceId() {
        return this.paramReferenceId;
    }

    public String getParamSeq() {
        return this.paramSeq;
    }

    public String getParamSystem() {
        return this.paramSystem;
    }

    public String getParamValue() {
        return this.paramValue;
    }

    public String getStatus() {
        return this.status;
    }

    public void setParamName(String paramName) {
        this.paramName = paramName;
    }

    public void setParamId(String paramId) {
        this.paramId = paramId;
    }

    public void setParamReferenceId(String paramReferenceId) {
        this.paramReferenceId = paramReferenceId;
    }

    public void setParamSeq(String paramSeq) {
        this.paramSeq = paramSeq;
    }

    public void setParamSystem(String paramSystem) {
        this.paramSystem = paramSystem;
    }

    public void setParamValue(String paramValue) {
        this.paramValue = paramValue;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String toString() {
        return "SubscriptionParameters(paramName=" + this.getParamName() + ", paramId=" + this.getParamId() + ", paramReferenceId=" + this.getParamReferenceId() + ", paramSeq=" + this.getParamSeq() + ", paramSystem=" + this.getParamSystem() + ", paramValue=" + this.getParamValue() + ", status=" + this.getStatus() + ")";
    }
}

