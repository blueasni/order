/*
 * Decompiled with CFR 0.152.
 */
package in.co.sixdee.bss.om.model.dto.enrichment;

public class ProfileInfo {
    private String profileId;
    private String profileType;
    private String subscriberCategory;
    private String subscriberSubCategory;
    private String biometricId;

    public String getProfileId() {
        return this.profileId;
    }

    public String getProfileType() {
        return this.profileType;
    }

    public String getSubscriberCategory() {
        return this.subscriberCategory;
    }

    public String getSubscriberSubCategory() {
        return this.subscriberSubCategory;
    }

    public String getBiometricId() {
        return this.biometricId;
    }

    public void setProfileId(String profileId) {
        this.profileId = profileId;
    }

    public void setProfileType(String profileType) {
        this.profileType = profileType;
    }

    public void setSubscriberCategory(String subscriberCategory) {
        this.subscriberCategory = subscriberCategory;
    }

    public void setSubscriberSubCategory(String subscriberSubCategory) {
        this.subscriberSubCategory = subscriberSubCategory;
    }

    public void setBiometricId(String biometricId) {
        this.biometricId = biometricId;
    }
}

