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
public class CreditRefund
implements Serializable {
    private static final long serialVersionUID = 1L;
    private String serviceId;
    private String refundRequested;
    private String chargeCode;
    private String approvalStatus;
    private String comment;
    private String printDisable;
    private String accountId;
    private String refundDate;
    private String toDate;
    private String refundId;
    private String fromDate;
    private String creditAmountBefore;
    private String creditAmountAfter;
    private String balanceBefore;
    private String balanceAfter;
    private String approveDate;
    private String refundType;
    private String destinationAccountId;

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof CreditRefund)) {
            return false;
        }
        CreditRefund other = (CreditRefund)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$serviceId = this.getServiceId();
        String other$serviceId = other.getServiceId();
        if (this$serviceId == null ? other$serviceId != null : !this$serviceId.equals(other$serviceId)) {
            return false;
        }
        String this$refundRequested = this.getRefundRequested();
        String other$refundRequested = other.getRefundRequested();
        if (this$refundRequested == null ? other$refundRequested != null : !this$refundRequested.equals(other$refundRequested)) {
            return false;
        }
        String this$chargeCode = this.getChargeCode();
        String other$chargeCode = other.getChargeCode();
        if (this$chargeCode == null ? other$chargeCode != null : !this$chargeCode.equals(other$chargeCode)) {
            return false;
        }
        String this$approvalStatus = this.getApprovalStatus();
        String other$approvalStatus = other.getApprovalStatus();
        if (this$approvalStatus == null ? other$approvalStatus != null : !this$approvalStatus.equals(other$approvalStatus)) {
            return false;
        }
        String this$comment = this.getComment();
        String other$comment = other.getComment();
        if (this$comment == null ? other$comment != null : !this$comment.equals(other$comment)) {
            return false;
        }
        String this$printDisable = this.getPrintDisable();
        String other$printDisable = other.getPrintDisable();
        if (this$printDisable == null ? other$printDisable != null : !this$printDisable.equals(other$printDisable)) {
            return false;
        }
        String this$accountId = this.getAccountId();
        String other$accountId = other.getAccountId();
        if (this$accountId == null ? other$accountId != null : !this$accountId.equals(other$accountId)) {
            return false;
        }
        String this$refundDate = this.getRefundDate();
        String other$refundDate = other.getRefundDate();
        if (this$refundDate == null ? other$refundDate != null : !this$refundDate.equals(other$refundDate)) {
            return false;
        }
        String this$toDate = this.getToDate();
        String other$toDate = other.getToDate();
        if (this$toDate == null ? other$toDate != null : !this$toDate.equals(other$toDate)) {
            return false;
        }
        String this$refundId = this.getRefundId();
        String other$refundId = other.getRefundId();
        if (this$refundId == null ? other$refundId != null : !this$refundId.equals(other$refundId)) {
            return false;
        }
        String this$fromDate = this.getFromDate();
        String other$fromDate = other.getFromDate();
        if (this$fromDate == null ? other$fromDate != null : !this$fromDate.equals(other$fromDate)) {
            return false;
        }
        String this$creditAmountBefore = this.getCreditAmountBefore();
        String other$creditAmountBefore = other.getCreditAmountBefore();
        if (this$creditAmountBefore == null ? other$creditAmountBefore != null : !this$creditAmountBefore.equals(other$creditAmountBefore)) {
            return false;
        }
        String this$creditAmountAfter = this.getCreditAmountAfter();
        String other$creditAmountAfter = other.getCreditAmountAfter();
        if (this$creditAmountAfter == null ? other$creditAmountAfter != null : !this$creditAmountAfter.equals(other$creditAmountAfter)) {
            return false;
        }
        String this$balanceBefore = this.getBalanceBefore();
        String other$balanceBefore = other.getBalanceBefore();
        if (this$balanceBefore == null ? other$balanceBefore != null : !this$balanceBefore.equals(other$balanceBefore)) {
            return false;
        }
        String this$balanceAfter = this.getBalanceAfter();
        String other$balanceAfter = other.getBalanceAfter();
        if (this$balanceAfter == null ? other$balanceAfter != null : !this$balanceAfter.equals(other$balanceAfter)) {
            return false;
        }
        String this$approveDate = this.getApproveDate();
        String other$approveDate = other.getApproveDate();
        if (this$approveDate == null ? other$approveDate != null : !this$approveDate.equals(other$approveDate)) {
            return false;
        }
        String this$refundType = this.getRefundType();
        String other$refundType = other.getRefundType();
        if (this$refundType == null ? other$refundType != null : !this$refundType.equals(other$refundType)) {
            return false;
        }
        String this$destinationAccountId = this.getDestinationAccountId();
        String other$destinationAccountId = other.getDestinationAccountId();
        return !(this$destinationAccountId == null ? other$destinationAccountId != null : !this$destinationAccountId.equals(other$destinationAccountId));
    }

    protected boolean canEqual(Object other) {
        return other instanceof CreditRefund;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $serviceId = this.getServiceId();
        result = result * 59 + ($serviceId == null ? 43 : $serviceId.hashCode());
        String $refundRequested = this.getRefundRequested();
        result = result * 59 + ($refundRequested == null ? 43 : $refundRequested.hashCode());
        String $chargeCode = this.getChargeCode();
        result = result * 59 + ($chargeCode == null ? 43 : $chargeCode.hashCode());
        String $approvalStatus = this.getApprovalStatus();
        result = result * 59 + ($approvalStatus == null ? 43 : $approvalStatus.hashCode());
        String $comment = this.getComment();
        result = result * 59 + ($comment == null ? 43 : $comment.hashCode());
        String $printDisable = this.getPrintDisable();
        result = result * 59 + ($printDisable == null ? 43 : $printDisable.hashCode());
        String $accountId = this.getAccountId();
        result = result * 59 + ($accountId == null ? 43 : $accountId.hashCode());
        String $refundDate = this.getRefundDate();
        result = result * 59 + ($refundDate == null ? 43 : $refundDate.hashCode());
        String $toDate = this.getToDate();
        result = result * 59 + ($toDate == null ? 43 : $toDate.hashCode());
        String $refundId = this.getRefundId();
        result = result * 59 + ($refundId == null ? 43 : $refundId.hashCode());
        String $fromDate = this.getFromDate();
        result = result * 59 + ($fromDate == null ? 43 : $fromDate.hashCode());
        String $creditAmountBefore = this.getCreditAmountBefore();
        result = result * 59 + ($creditAmountBefore == null ? 43 : $creditAmountBefore.hashCode());
        String $creditAmountAfter = this.getCreditAmountAfter();
        result = result * 59 + ($creditAmountAfter == null ? 43 : $creditAmountAfter.hashCode());
        String $balanceBefore = this.getBalanceBefore();
        result = result * 59 + ($balanceBefore == null ? 43 : $balanceBefore.hashCode());
        String $balanceAfter = this.getBalanceAfter();
        result = result * 59 + ($balanceAfter == null ? 43 : $balanceAfter.hashCode());
        String $approveDate = this.getApproveDate();
        result = result * 59 + ($approveDate == null ? 43 : $approveDate.hashCode());
        String $refundType = this.getRefundType();
        result = result * 59 + ($refundType == null ? 43 : $refundType.hashCode());
        String $destinationAccountId = this.getDestinationAccountId();
        result = result * 59 + ($destinationAccountId == null ? 43 : $destinationAccountId.hashCode());
        return result;
    }

    public String getServiceId() {
        return this.serviceId;
    }

    public String getRefundRequested() {
        return this.refundRequested;
    }

    public String getChargeCode() {
        return this.chargeCode;
    }

    public String getApprovalStatus() {
        return this.approvalStatus;
    }

    public String getComment() {
        return this.comment;
    }

    public String getPrintDisable() {
        return this.printDisable;
    }

    public String getAccountId() {
        return this.accountId;
    }

    public String getRefundDate() {
        return this.refundDate;
    }

    public String getToDate() {
        return this.toDate;
    }

    public String getRefundId() {
        return this.refundId;
    }

    public String getFromDate() {
        return this.fromDate;
    }

    public String getCreditAmountBefore() {
        return this.creditAmountBefore;
    }

    public String getCreditAmountAfter() {
        return this.creditAmountAfter;
    }

    public String getBalanceBefore() {
        return this.balanceBefore;
    }

    public String getBalanceAfter() {
        return this.balanceAfter;
    }

    public String getApproveDate() {
        return this.approveDate;
    }

    public String getRefundType() {
        return this.refundType;
    }

    public String getDestinationAccountId() {
        return this.destinationAccountId;
    }

    public void setServiceId(String serviceId) {
        this.serviceId = serviceId;
    }

    public void setRefundRequested(String refundRequested) {
        this.refundRequested = refundRequested;
    }

    public void setChargeCode(String chargeCode) {
        this.chargeCode = chargeCode;
    }

    public void setApprovalStatus(String approvalStatus) {
        this.approvalStatus = approvalStatus;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public void setPrintDisable(String printDisable) {
        this.printDisable = printDisable;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public void setRefundDate(String refundDate) {
        this.refundDate = refundDate;
    }

    public void setToDate(String toDate) {
        this.toDate = toDate;
    }

    public void setRefundId(String refundId) {
        this.refundId = refundId;
    }

    public void setFromDate(String fromDate) {
        this.fromDate = fromDate;
    }

    public void setCreditAmountBefore(String creditAmountBefore) {
        this.creditAmountBefore = creditAmountBefore;
    }

    public void setCreditAmountAfter(String creditAmountAfter) {
        this.creditAmountAfter = creditAmountAfter;
    }

    public void setBalanceBefore(String balanceBefore) {
        this.balanceBefore = balanceBefore;
    }

    public void setBalanceAfter(String balanceAfter) {
        this.balanceAfter = balanceAfter;
    }

    public void setApproveDate(String approveDate) {
        this.approveDate = approveDate;
    }

    public void setRefundType(String refundType) {
        this.refundType = refundType;
    }

    public void setDestinationAccountId(String destinationAccountId) {
        this.destinationAccountId = destinationAccountId;
    }

    public String toString() {
        return "CreditRefund(serviceId=" + this.getServiceId() + ", refundRequested=" + this.getRefundRequested() + ", chargeCode=" + this.getChargeCode() + ", approvalStatus=" + this.getApprovalStatus() + ", comment=" + this.getComment() + ", printDisable=" + this.getPrintDisable() + ", accountId=" + this.getAccountId() + ", refundDate=" + this.getRefundDate() + ", toDate=" + this.getToDate() + ", refundId=" + this.getRefundId() + ", fromDate=" + this.getFromDate() + ", creditAmountBefore=" + this.getCreditAmountBefore() + ", creditAmountAfter=" + this.getCreditAmountAfter() + ", balanceBefore=" + this.getBalanceBefore() + ", balanceAfter=" + this.getBalanceAfter() + ", approveDate=" + this.getApproveDate() + ", refundType=" + this.getRefundType() + ", destinationAccountId=" + this.getDestinationAccountId() + ")";
    }
}

