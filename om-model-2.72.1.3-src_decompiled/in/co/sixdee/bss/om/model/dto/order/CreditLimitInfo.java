/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 */
package in.co.sixdee.bss.om.model.dto.order;

import io.swagger.annotations.ApiModel;
import java.io.Serializable;

@ApiModel
public class CreditLimitInfo
implements Serializable {
    private static final long serialVersionUID = 1L;
    private String creditLimit;
    private String creditClass;
    private String comment;

    public String getCreditLimit() {
        return this.creditLimit;
    }

    public String getCreditClass() {
        return this.creditClass;
    }

    public String getComment() {
        return this.comment;
    }

    public void setCreditLimit(String creditLimit) {
        this.creditLimit = creditLimit;
    }

    public void setCreditClass(String creditClass) {
        this.creditClass = creditClass;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public String toString() {
        return "CreditLimitInfo(creditLimit=" + this.getCreditLimit() + ", creditClass=" + this.getCreditClass() + ", comment=" + this.getComment() + ")";
    }
}

