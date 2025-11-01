/*
 * Decompiled with CFR 0.152.
 */
package in.co.sixdee.bss.om.model.dto;

import java.io.Serializable;
import java.util.HashMap;

public class BatchCallBackRequestDTO
implements Serializable {
    private static final long serialVersionUID = 5870839948600212389L;
    private String batchId;
    private String batchRowSeqId;
    private String orderId;
    private String status;
    private String failureReason;
    private String batchType;
    private String accountId;
    private String approvalUser;
    private String approvalType;
    private HashMap<String, Object> data;

    public String getBatchId() {
        return this.batchId;
    }

    public String getBatchRowSeqId() {
        return this.batchRowSeqId;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public String getStatus() {
        return this.status;
    }

    public String getFailureReason() {
        return this.failureReason;
    }

    public String getBatchType() {
        return this.batchType;
    }

    public String getAccountId() {
        return this.accountId;
    }

    public String getApprovalUser() {
        return this.approvalUser;
    }

    public String getApprovalType() {
        return this.approvalType;
    }

    public HashMap<String, Object> getData() {
        return this.data;
    }

    public void setBatchId(String batchId) {
        this.batchId = batchId;
    }

    public void setBatchRowSeqId(String batchRowSeqId) {
        this.batchRowSeqId = batchRowSeqId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setFailureReason(String failureReason) {
        this.failureReason = failureReason;
    }

    public void setBatchType(String batchType) {
        this.batchType = batchType;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public void setApprovalUser(String approvalUser) {
        this.approvalUser = approvalUser;
    }

    public void setApprovalType(String approvalType) {
        this.approvalType = approvalType;
    }

    public void setData(HashMap<String, Object> data) {
        this.data = data;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof BatchCallBackRequestDTO)) {
            return false;
        }
        BatchCallBackRequestDTO other = (BatchCallBackRequestDTO)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$batchId = this.getBatchId();
        String other$batchId = other.getBatchId();
        if (this$batchId == null ? other$batchId != null : !this$batchId.equals(other$batchId)) {
            return false;
        }
        String this$batchRowSeqId = this.getBatchRowSeqId();
        String other$batchRowSeqId = other.getBatchRowSeqId();
        if (this$batchRowSeqId == null ? other$batchRowSeqId != null : !this$batchRowSeqId.equals(other$batchRowSeqId)) {
            return false;
        }
        String this$orderId = this.getOrderId();
        String other$orderId = other.getOrderId();
        if (this$orderId == null ? other$orderId != null : !this$orderId.equals(other$orderId)) {
            return false;
        }
        String this$status = this.getStatus();
        String other$status = other.getStatus();
        if (this$status == null ? other$status != null : !this$status.equals(other$status)) {
            return false;
        }
        String this$failureReason = this.getFailureReason();
        String other$failureReason = other.getFailureReason();
        if (this$failureReason == null ? other$failureReason != null : !this$failureReason.equals(other$failureReason)) {
            return false;
        }
        String this$batchType = this.getBatchType();
        String other$batchType = other.getBatchType();
        if (this$batchType == null ? other$batchType != null : !this$batchType.equals(other$batchType)) {
            return false;
        }
        String this$accountId = this.getAccountId();
        String other$accountId = other.getAccountId();
        if (this$accountId == null ? other$accountId != null : !this$accountId.equals(other$accountId)) {
            return false;
        }
        String this$approvalUser = this.getApprovalUser();
        String other$approvalUser = other.getApprovalUser();
        if (this$approvalUser == null ? other$approvalUser != null : !this$approvalUser.equals(other$approvalUser)) {
            return false;
        }
        String this$approvalType = this.getApprovalType();
        String other$approvalType = other.getApprovalType();
        if (this$approvalType == null ? other$approvalType != null : !this$approvalType.equals(other$approvalType)) {
            return false;
        }
        HashMap<String, Object> this$data = this.getData();
        HashMap<String, Object> other$data = other.getData();
        return !(this$data == null ? other$data != null : !((Object)this$data).equals(other$data));
    }

    protected boolean canEqual(Object other) {
        return other instanceof BatchCallBackRequestDTO;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $batchId = this.getBatchId();
        result = result * 59 + ($batchId == null ? 43 : $batchId.hashCode());
        String $batchRowSeqId = this.getBatchRowSeqId();
        result = result * 59 + ($batchRowSeqId == null ? 43 : $batchRowSeqId.hashCode());
        String $orderId = this.getOrderId();
        result = result * 59 + ($orderId == null ? 43 : $orderId.hashCode());
        String $status = this.getStatus();
        result = result * 59 + ($status == null ? 43 : $status.hashCode());
        String $failureReason = this.getFailureReason();
        result = result * 59 + ($failureReason == null ? 43 : $failureReason.hashCode());
        String $batchType = this.getBatchType();
        result = result * 59 + ($batchType == null ? 43 : $batchType.hashCode());
        String $accountId = this.getAccountId();
        result = result * 59 + ($accountId == null ? 43 : $accountId.hashCode());
        String $approvalUser = this.getApprovalUser();
        result = result * 59 + ($approvalUser == null ? 43 : $approvalUser.hashCode());
        String $approvalType = this.getApprovalType();
        result = result * 59 + ($approvalType == null ? 43 : $approvalType.hashCode());
        HashMap<String, Object> $data = this.getData();
        result = result * 59 + ($data == null ? 43 : ((Object)$data).hashCode());
        return result;
    }

    public String toString() {
        return "BatchCallBackRequestDTO(batchId=" + this.getBatchId() + ", batchRowSeqId=" + this.getBatchRowSeqId() + ", orderId=" + this.getOrderId() + ", status=" + this.getStatus() + ", failureReason=" + this.getFailureReason() + ", batchType=" + this.getBatchType() + ", accountId=" + this.getAccountId() + ", approvalUser=" + this.getApprovalUser() + ", approvalType=" + this.getApprovalType() + ", data=" + this.getData() + ")";
    }
}

