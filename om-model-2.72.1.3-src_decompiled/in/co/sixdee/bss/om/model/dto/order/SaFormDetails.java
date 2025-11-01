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
public class SaFormDetails
implements Serializable {
    private static final long serialVersionUID = 1L;
    private String opportunityName;
    private String opportunityOwnerUser;
    private String opportunityOwnerEmailId;
    private String saFormId;
    private String saFormFileName;
    private String saFormFilePath;
    private String activityType;

    public String getOpportunityName() {
        return this.opportunityName;
    }

    public String getOpportunityOwnerUser() {
        return this.opportunityOwnerUser;
    }

    public String getOpportunityOwnerEmailId() {
        return this.opportunityOwnerEmailId;
    }

    public String getSaFormId() {
        return this.saFormId;
    }

    public String getSaFormFileName() {
        return this.saFormFileName;
    }

    public String getSaFormFilePath() {
        return this.saFormFilePath;
    }

    public String getActivityType() {
        return this.activityType;
    }

    public void setOpportunityName(String opportunityName) {
        this.opportunityName = opportunityName;
    }

    public void setOpportunityOwnerUser(String opportunityOwnerUser) {
        this.opportunityOwnerUser = opportunityOwnerUser;
    }

    public void setOpportunityOwnerEmailId(String opportunityOwnerEmailId) {
        this.opportunityOwnerEmailId = opportunityOwnerEmailId;
    }

    public void setSaFormId(String saFormId) {
        this.saFormId = saFormId;
    }

    public void setSaFormFileName(String saFormFileName) {
        this.saFormFileName = saFormFileName;
    }

    public void setSaFormFilePath(String saFormFilePath) {
        this.saFormFilePath = saFormFilePath;
    }

    public void setActivityType(String activityType) {
        this.activityType = activityType;
    }

    public String toString() {
        return "SaFormDetails(opportunityName=" + this.getOpportunityName() + ", opportunityOwnerUser=" + this.getOpportunityOwnerUser() + ", opportunityOwnerEmailId=" + this.getOpportunityOwnerEmailId() + ", saFormId=" + this.getSaFormId() + ", saFormFileName=" + this.getSaFormFileName() + ", saFormFilePath=" + this.getSaFormFilePath() + ", activityType=" + this.getActivityType() + ")";
    }
}

