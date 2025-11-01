/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.validation.annotation.Validated
 */
package in.co.sixdee.bss.om.model.dto.order;

import in.co.sixdee.bss.om.model.dto.order.ExtraInfo;
import java.io.Serializable;
import org.springframework.validation.annotation.Validated;

@Validated
public class ApprovalDetails
implements Serializable {
    private static final long serialVersionUID = 1L;
    private String approvalReqd;
    private ExtraInfo extraInfo;

    public String getApprovalReqd() {
        return this.approvalReqd;
    }

    public ExtraInfo getExtraInfo() {
        return this.extraInfo;
    }

    public void setApprovalReqd(String approvalReqd) {
        this.approvalReqd = approvalReqd;
    }

    public void setExtraInfo(ExtraInfo extraInfo) {
        this.extraInfo = extraInfo;
    }

    public String toString() {
        return "ApprovalDetails(approvalReqd=" + this.getApprovalReqd() + ", extraInfo=" + this.getExtraInfo() + ")";
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ApprovalDetails)) {
            return false;
        }
        ApprovalDetails other = (ApprovalDetails)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$approvalReqd = this.getApprovalReqd();
        String other$approvalReqd = other.getApprovalReqd();
        if (this$approvalReqd == null ? other$approvalReqd != null : !this$approvalReqd.equals(other$approvalReqd)) {
            return false;
        }
        ExtraInfo this$extraInfo = this.getExtraInfo();
        ExtraInfo other$extraInfo = other.getExtraInfo();
        return !(this$extraInfo == null ? other$extraInfo != null : !this$extraInfo.equals(other$extraInfo));
    }

    protected boolean canEqual(Object other) {
        return other instanceof ApprovalDetails;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $approvalReqd = this.getApprovalReqd();
        result = result * 59 + ($approvalReqd == null ? 43 : $approvalReqd.hashCode());
        ExtraInfo $extraInfo = this.getExtraInfo();
        result = result * 59 + ($extraInfo == null ? 43 : $extraInfo.hashCode());
        return result;
    }
}

