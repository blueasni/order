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
public class ServiceFee
implements Serializable {
    private static final long serialVersionUID = 1L;
    private String serviceId;
    private String serviceSeqId;
    private String chargeAmount;
    private String fromDate;
    private String toDate;
    private String chargeCode;
    private String feeCategory;
    private String serviceFeeId;
    private String serviceChargeDesc;

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ServiceFee)) {
            return false;
        }
        ServiceFee other = (ServiceFee)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$serviceId = this.getServiceId();
        String other$serviceId = other.getServiceId();
        if (this$serviceId == null ? other$serviceId != null : !this$serviceId.equals(other$serviceId)) {
            return false;
        }
        String this$serviceSeqId = this.getServiceSeqId();
        String other$serviceSeqId = other.getServiceSeqId();
        if (this$serviceSeqId == null ? other$serviceSeqId != null : !this$serviceSeqId.equals(other$serviceSeqId)) {
            return false;
        }
        String this$chargeAmount = this.getChargeAmount();
        String other$chargeAmount = other.getChargeAmount();
        if (this$chargeAmount == null ? other$chargeAmount != null : !this$chargeAmount.equals(other$chargeAmount)) {
            return false;
        }
        String this$fromDate = this.getFromDate();
        String other$fromDate = other.getFromDate();
        if (this$fromDate == null ? other$fromDate != null : !this$fromDate.equals(other$fromDate)) {
            return false;
        }
        String this$toDate = this.getToDate();
        String other$toDate = other.getToDate();
        if (this$toDate == null ? other$toDate != null : !this$toDate.equals(other$toDate)) {
            return false;
        }
        String this$chargeCode = this.getChargeCode();
        String other$chargeCode = other.getChargeCode();
        if (this$chargeCode == null ? other$chargeCode != null : !this$chargeCode.equals(other$chargeCode)) {
            return false;
        }
        String this$feeCategory = this.getFeeCategory();
        String other$feeCategory = other.getFeeCategory();
        if (this$feeCategory == null ? other$feeCategory != null : !this$feeCategory.equals(other$feeCategory)) {
            return false;
        }
        String this$serviceFeeId = this.getServiceFeeId();
        String other$serviceFeeId = other.getServiceFeeId();
        if (this$serviceFeeId == null ? other$serviceFeeId != null : !this$serviceFeeId.equals(other$serviceFeeId)) {
            return false;
        }
        String this$serviceChargeDesc = this.getServiceChargeDesc();
        String other$serviceChargeDesc = other.getServiceChargeDesc();
        return !(this$serviceChargeDesc == null ? other$serviceChargeDesc != null : !this$serviceChargeDesc.equals(other$serviceChargeDesc));
    }

    protected boolean canEqual(Object other) {
        return other instanceof ServiceFee;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $serviceId = this.getServiceId();
        result = result * 59 + ($serviceId == null ? 43 : $serviceId.hashCode());
        String $serviceSeqId = this.getServiceSeqId();
        result = result * 59 + ($serviceSeqId == null ? 43 : $serviceSeqId.hashCode());
        String $chargeAmount = this.getChargeAmount();
        result = result * 59 + ($chargeAmount == null ? 43 : $chargeAmount.hashCode());
        String $fromDate = this.getFromDate();
        result = result * 59 + ($fromDate == null ? 43 : $fromDate.hashCode());
        String $toDate = this.getToDate();
        result = result * 59 + ($toDate == null ? 43 : $toDate.hashCode());
        String $chargeCode = this.getChargeCode();
        result = result * 59 + ($chargeCode == null ? 43 : $chargeCode.hashCode());
        String $feeCategory = this.getFeeCategory();
        result = result * 59 + ($feeCategory == null ? 43 : $feeCategory.hashCode());
        String $serviceFeeId = this.getServiceFeeId();
        result = result * 59 + ($serviceFeeId == null ? 43 : $serviceFeeId.hashCode());
        String $serviceChargeDesc = this.getServiceChargeDesc();
        result = result * 59 + ($serviceChargeDesc == null ? 43 : $serviceChargeDesc.hashCode());
        return result;
    }

    public String getServiceId() {
        return this.serviceId;
    }

    public String getServiceSeqId() {
        return this.serviceSeqId;
    }

    public String getChargeAmount() {
        return this.chargeAmount;
    }

    public String getFromDate() {
        return this.fromDate;
    }

    public String getToDate() {
        return this.toDate;
    }

    public String getChargeCode() {
        return this.chargeCode;
    }

    public String getFeeCategory() {
        return this.feeCategory;
    }

    public String getServiceFeeId() {
        return this.serviceFeeId;
    }

    public String getServiceChargeDesc() {
        return this.serviceChargeDesc;
    }

    public void setServiceId(String serviceId) {
        this.serviceId = serviceId;
    }

    public void setServiceSeqId(String serviceSeqId) {
        this.serviceSeqId = serviceSeqId;
    }

    public void setChargeAmount(String chargeAmount) {
        this.chargeAmount = chargeAmount;
    }

    public void setFromDate(String fromDate) {
        this.fromDate = fromDate;
    }

    public void setToDate(String toDate) {
        this.toDate = toDate;
    }

    public void setChargeCode(String chargeCode) {
        this.chargeCode = chargeCode;
    }

    public void setFeeCategory(String feeCategory) {
        this.feeCategory = feeCategory;
    }

    public void setServiceFeeId(String serviceFeeId) {
        this.serviceFeeId = serviceFeeId;
    }

    public void setServiceChargeDesc(String serviceChargeDesc) {
        this.serviceChargeDesc = serviceChargeDesc;
    }

    public String toString() {
        return "ServiceFee(serviceId=" + this.getServiceId() + ", serviceSeqId=" + this.getServiceSeqId() + ", chargeAmount=" + this.getChargeAmount() + ", fromDate=" + this.getFromDate() + ", toDate=" + this.getToDate() + ", chargeCode=" + this.getChargeCode() + ", feeCategory=" + this.getFeeCategory() + ", serviceFeeId=" + this.getServiceFeeId() + ", serviceChargeDesc=" + this.getServiceChargeDesc() + ")";
    }
}

