/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 */
package in.co.sixdee.bss.om.model.dto.order;

import io.swagger.annotations.ApiModel;
import java.io.Serializable;

@ApiModel(description="Bucket Details")
public class BucketDetails
implements Serializable {
    private static final long serialVersionUID = 1L;
    private String bucketId;
    private String amount;
    private String adjustAction;
    private String bucketName;
    private String bucketUnit;
    private String bucketValue;

    public String toString() {
        return "BucketDetails(bucketId=" + this.getBucketId() + ", amount=" + this.getAmount() + ", adjustAction=" + this.getAdjustAction() + ", bucketName=" + this.getBucketName() + ", bucketUnit=" + this.getBucketUnit() + ", bucketValue=" + this.getBucketValue() + ")";
    }

    public String getBucketId() {
        return this.bucketId;
    }

    public String getAmount() {
        return this.amount;
    }

    public String getAdjustAction() {
        return this.adjustAction;
    }

    public String getBucketName() {
        return this.bucketName;
    }

    public String getBucketUnit() {
        return this.bucketUnit;
    }

    public String getBucketValue() {
        return this.bucketValue;
    }

    public void setBucketId(String bucketId) {
        this.bucketId = bucketId;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public void setAdjustAction(String adjustAction) {
        this.adjustAction = adjustAction;
    }

    public void setBucketName(String bucketName) {
        this.bucketName = bucketName;
    }

    public void setBucketUnit(String bucketUnit) {
        this.bucketUnit = bucketUnit;
    }

    public void setBucketValue(String bucketValue) {
        this.bucketValue = bucketValue;
    }
}

