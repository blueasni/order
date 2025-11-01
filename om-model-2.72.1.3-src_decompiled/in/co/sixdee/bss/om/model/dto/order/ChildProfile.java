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
public class ChildProfile
implements Serializable {
    private static final long serialVersionUID = -7798653015542135570L;
    private String profileId;

    public String getProfileId() {
        return this.profileId;
    }

    public void setProfileId(String profileId) {
        this.profileId = profileId;
    }

    public String toString() {
        return "ChildProfile(profileId=" + this.getProfileId() + ")";
    }
}

