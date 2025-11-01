/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 *  io.swagger.annotations.ApiModelProperty
 */
package in.co.sixdee.bss.om.model.dto.order;

import in.co.sixdee.bss.om.model.dto.order.BasicInfo;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;
import java.util.List;

@ApiModel
public class AccountManagement
implements Serializable {
    private static final long serialVersionUID = -2448732833472550476L;
    private String accountId;
    private String oldRiskCategory;
    private String dunningSchedule;
    private String newRiskCategory;
    private String comment;
    private String oldBillCycleId;
    private String newBillCycleId;
    private String apnName;
    @ApiModelProperty(value="")
    private List<BasicInfo> basicInfo;

    public String getAccountId() {
        return this.accountId;
    }

    public String getOldRiskCategory() {
        return this.oldRiskCategory;
    }

    public String getDunningSchedule() {
        return this.dunningSchedule;
    }

    public String getNewRiskCategory() {
        return this.newRiskCategory;
    }

    public String getComment() {
        return this.comment;
    }

    public String getOldBillCycleId() {
        return this.oldBillCycleId;
    }

    public String getNewBillCycleId() {
        return this.newBillCycleId;
    }

    public String getApnName() {
        return this.apnName;
    }

    public List<BasicInfo> getBasicInfo() {
        return this.basicInfo;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public void setOldRiskCategory(String oldRiskCategory) {
        this.oldRiskCategory = oldRiskCategory;
    }

    public void setDunningSchedule(String dunningSchedule) {
        this.dunningSchedule = dunningSchedule;
    }

    public void setNewRiskCategory(String newRiskCategory) {
        this.newRiskCategory = newRiskCategory;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public void setOldBillCycleId(String oldBillCycleId) {
        this.oldBillCycleId = oldBillCycleId;
    }

    public void setNewBillCycleId(String newBillCycleId) {
        this.newBillCycleId = newBillCycleId;
    }

    public void setApnName(String apnName) {
        this.apnName = apnName;
    }

    public void setBasicInfo(List<BasicInfo> basicInfo) {
        this.basicInfo = basicInfo;
    }

    public String toString() {
        return "AccountManagement(accountId=" + this.getAccountId() + ", oldRiskCategory=" + this.getOldRiskCategory() + ", dunningSchedule=" + this.getDunningSchedule() + ", newRiskCategory=" + this.getNewRiskCategory() + ", comment=" + this.getComment() + ", oldBillCycleId=" + this.getOldBillCycleId() + ", newBillCycleId=" + this.getNewBillCycleId() + ", apnName=" + this.getApnName() + ", basicInfo=" + this.getBasicInfo() + ")";
    }
}

