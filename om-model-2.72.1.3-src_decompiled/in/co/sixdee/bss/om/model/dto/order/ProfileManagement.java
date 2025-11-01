/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 */
package in.co.sixdee.bss.om.model.dto.order;

import in.co.sixdee.bss.om.model.dto.order.BasicInfo;
import in.co.sixdee.bss.om.model.dto.order.ChildProfile;
import in.co.sixdee.bss.om.model.dto.order.ContactMedium;
import io.swagger.annotations.ApiModel;
import java.io.Serializable;
import java.util.List;

@ApiModel
public class ProfileManagement
implements Serializable {
    private static final long serialVersionUID = -7798653015542135570L;
    private String profileId;
    private List<BasicInfo> basicInfo;
    private List<ContactMedium> contactMedium;
    private List<ChildProfile> childProfiles;

    public String getProfileId() {
        return this.profileId;
    }

    public List<BasicInfo> getBasicInfo() {
        return this.basicInfo;
    }

    public List<ContactMedium> getContactMedium() {
        return this.contactMedium;
    }

    public List<ChildProfile> getChildProfiles() {
        return this.childProfiles;
    }

    public void setProfileId(String profileId) {
        this.profileId = profileId;
    }

    public void setBasicInfo(List<BasicInfo> basicInfo) {
        this.basicInfo = basicInfo;
    }

    public void setContactMedium(List<ContactMedium> contactMedium) {
        this.contactMedium = contactMedium;
    }

    public void setChildProfiles(List<ChildProfile> childProfiles) {
        this.childProfiles = childProfiles;
    }

    public String toString() {
        return "ProfileManagement(profileId=" + this.getProfileId() + ", basicInfo=" + this.getBasicInfo() + ", contactMedium=" + this.getContactMedium() + ", childProfiles=" + this.getChildProfiles() + ")";
    }
}

