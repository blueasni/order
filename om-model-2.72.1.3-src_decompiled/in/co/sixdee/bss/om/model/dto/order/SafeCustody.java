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
public class SafeCustody
implements Serializable {
    private static final long serialVersionUID = 1L;
    private String immediateCancelSuspension;
    private String safeCustodyId;
    private String reasonCode;
    private String suspensionChargeApply;
    private String startDate;
    private String endDate;
    private String noOfCycle;
    private String discountAmount;

    public String getImmediateCancelSuspension() {
        return this.immediateCancelSuspension;
    }

    public String getSafeCustodyId() {
        return this.safeCustodyId;
    }

    public String getReasonCode() {
        return this.reasonCode;
    }

    public String getSuspensionChargeApply() {
        return this.suspensionChargeApply;
    }

    public String getStartDate() {
        return this.startDate;
    }

    public String getEndDate() {
        return this.endDate;
    }

    public String getNoOfCycle() {
        return this.noOfCycle;
    }

    public String getDiscountAmount() {
        return this.discountAmount;
    }

    public void setImmediateCancelSuspension(String immediateCancelSuspension) {
        this.immediateCancelSuspension = immediateCancelSuspension;
    }

    public void setSafeCustodyId(String safeCustodyId) {
        this.safeCustodyId = safeCustodyId;
    }

    public void setReasonCode(String reasonCode) {
        this.reasonCode = reasonCode;
    }

    public void setSuspensionChargeApply(String suspensionChargeApply) {
        this.suspensionChargeApply = suspensionChargeApply;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public void setNoOfCycle(String noOfCycle) {
        this.noOfCycle = noOfCycle;
    }

    public void setDiscountAmount(String discountAmount) {
        this.discountAmount = discountAmount;
    }

    public String toString() {
        return "SafeCustody(immediateCancelSuspension=" + this.getImmediateCancelSuspension() + ", safeCustodyId=" + this.getSafeCustodyId() + ", reasonCode=" + this.getReasonCode() + ", suspensionChargeApply=" + this.getSuspensionChargeApply() + ", startDate=" + this.getStartDate() + ", endDate=" + this.getEndDate() + ", noOfCycle=" + this.getNoOfCycle() + ", discountAmount=" + this.getDiscountAmount() + ")";
    }
}

