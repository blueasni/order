/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 *  io.swagger.annotations.ApiModelProperty
 */
package in.co.sixdee.bss.om.model.dto.order;

import in.co.sixdee.bss.om.model.dto.order.Attachment;
import in.co.sixdee.bss.om.model.dto.order.BillingAccount;
import in.co.sixdee.bss.om.model.dto.order.Characteristic;
import in.co.sixdee.bss.om.model.dto.order.ContactMedium;
import in.co.sixdee.bss.om.model.dto.order.IndividualIdentification;
import in.co.sixdee.bss.om.model.dto.order.LanguageAbility;
import in.co.sixdee.bss.om.model.dto.order.RelatedParty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;
import java.util.List;

@ApiModel(description="Customer Profile reference.")
public class ProfileRef
implements Serializable {
    private static final long serialVersionUID = 1L;
    @ApiModelProperty(required=true, value="Unique identifier of the customer profile")
    private String id;
    @ApiModelProperty(value="Reference of the customer profile")
    private String href;
    @ApiModelProperty(value="name of the customer")
    private String name;
    @ApiModelProperty(value="")
    private String profileType;
    @ApiModelProperty(value="")
    private String subscriberCategory;
    @ApiModelProperty(value="")
    private String subscriberSuCategory;
    @ApiModelProperty(value="")
    private String givenName;
    @ApiModelProperty(value="")
    private String birthDate;
    @ApiModelProperty(value="")
    private String familyName;
    @ApiModelProperty(value="")
    private String gender;
    @ApiModelProperty(value="")
    private String middleName;
    @ApiModelProperty(value="")
    private String nationality;
    @ApiModelProperty(value="")
    private String title;
    @ApiModelProperty(value="")
    private List<Characteristic> partyCharacteristic;
    @ApiModelProperty(value="")
    private List<LanguageAbility> languageAbility;
    @ApiModelProperty(value="")
    private List<ContactMedium> contactMedium;
    @ApiModelProperty(value="")
    private List<IndividualIdentification> individualIdentification;
    @ApiModelProperty(value="")
    private String profileId;
    @ApiModelProperty(value="")
    private BillingAccount account;
    @ApiModelProperty(value="")
    private String serviceId;
    @ApiModelProperty(value="")
    private List<Attachment> attachments;
    @ApiModelProperty(value="")
    private List<RelatedParty> relatedParty;
    @ApiModelProperty(value="")
    private String accountId;
    @ApiModelProperty(value="")
    private String localizedBirthDate;
    @ApiModelProperty(value="")
    private String salesId;
    private String sourceProfileId;
    private String age;
    private String overrideServiceCountValidation;

    public String toString() {
        return "ProfileRef(id=" + this.getId() + ", href=" + this.getHref() + ", name=" + this.getName() + ", profileType=" + this.getProfileType() + ", subscriberCategory=" + this.getSubscriberCategory() + ", subscriberSuCategory=" + this.getSubscriberSuCategory() + ", givenName=" + this.getGivenName() + ", birthDate=" + this.getBirthDate() + ", familyName=" + this.getFamilyName() + ", gender=" + this.getGender() + ", middleName=" + this.getMiddleName() + ", nationality=" + this.getNationality() + ", title=" + this.getTitle() + ", partyCharacteristic=" + this.getPartyCharacteristic() + ", languageAbility=" + this.getLanguageAbility() + ", contactMedium=" + this.getContactMedium() + ", individualIdentification=" + this.getIndividualIdentification() + ", profileId=" + this.getProfileId() + ", account=" + this.getAccount() + ", serviceId=" + this.getServiceId() + ", attachments=" + this.getAttachments() + ", relatedParty=" + this.getRelatedParty() + ", accountId=" + this.getAccountId() + ", localizedBirthDate=" + this.getLocalizedBirthDate() + ", salesId=" + this.getSalesId() + ", sourceProfileId=" + this.getSourceProfileId() + ", age=" + this.getAge() + ", overrideServiceCountValidation=" + this.getOverrideServiceCountValidation() + ")";
    }

    public String getId() {
        return this.id;
    }

    public String getHref() {
        return this.href;
    }

    public String getName() {
        return this.name;
    }

    public String getProfileType() {
        return this.profileType;
    }

    public String getSubscriberCategory() {
        return this.subscriberCategory;
    }

    public String getSubscriberSuCategory() {
        return this.subscriberSuCategory;
    }

    public String getGivenName() {
        return this.givenName;
    }

    public String getBirthDate() {
        return this.birthDate;
    }

    public String getFamilyName() {
        return this.familyName;
    }

    public String getGender() {
        return this.gender;
    }

    public String getMiddleName() {
        return this.middleName;
    }

    public String getNationality() {
        return this.nationality;
    }

    public String getTitle() {
        return this.title;
    }

    public List<Characteristic> getPartyCharacteristic() {
        return this.partyCharacteristic;
    }

    public List<LanguageAbility> getLanguageAbility() {
        return this.languageAbility;
    }

    public List<ContactMedium> getContactMedium() {
        return this.contactMedium;
    }

    public List<IndividualIdentification> getIndividualIdentification() {
        return this.individualIdentification;
    }

    public String getProfileId() {
        return this.profileId;
    }

    public BillingAccount getAccount() {
        return this.account;
    }

    public String getServiceId() {
        return this.serviceId;
    }

    public List<Attachment> getAttachments() {
        return this.attachments;
    }

    public List<RelatedParty> getRelatedParty() {
        return this.relatedParty;
    }

    public String getAccountId() {
        return this.accountId;
    }

    public String getLocalizedBirthDate() {
        return this.localizedBirthDate;
    }

    public String getSalesId() {
        return this.salesId;
    }

    public String getSourceProfileId() {
        return this.sourceProfileId;
    }

    public String getAge() {
        return this.age;
    }

    public String getOverrideServiceCountValidation() {
        return this.overrideServiceCountValidation;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setHref(String href) {
        this.href = href;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setProfileType(String profileType) {
        this.profileType = profileType;
    }

    public void setSubscriberCategory(String subscriberCategory) {
        this.subscriberCategory = subscriberCategory;
    }

    public void setSubscriberSuCategory(String subscriberSuCategory) {
        this.subscriberSuCategory = subscriberSuCategory;
    }

    public void setGivenName(String givenName) {
        this.givenName = givenName;
    }

    public void setBirthDate(String birthDate) {
        this.birthDate = birthDate;
    }

    public void setFamilyName(String familyName) {
        this.familyName = familyName;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setPartyCharacteristic(List<Characteristic> partyCharacteristic) {
        this.partyCharacteristic = partyCharacteristic;
    }

    public void setLanguageAbility(List<LanguageAbility> languageAbility) {
        this.languageAbility = languageAbility;
    }

    public void setContactMedium(List<ContactMedium> contactMedium) {
        this.contactMedium = contactMedium;
    }

    public void setIndividualIdentification(List<IndividualIdentification> individualIdentification) {
        this.individualIdentification = individualIdentification;
    }

    public void setProfileId(String profileId) {
        this.profileId = profileId;
    }

    public void setAccount(BillingAccount account) {
        this.account = account;
    }

    public void setServiceId(String serviceId) {
        this.serviceId = serviceId;
    }

    public void setAttachments(List<Attachment> attachments) {
        this.attachments = attachments;
    }

    public void setRelatedParty(List<RelatedParty> relatedParty) {
        this.relatedParty = relatedParty;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public void setLocalizedBirthDate(String localizedBirthDate) {
        this.localizedBirthDate = localizedBirthDate;
    }

    public void setSalesId(String salesId) {
        this.salesId = salesId;
    }

    public void setSourceProfileId(String sourceProfileId) {
        this.sourceProfileId = sourceProfileId;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public void setOverrideServiceCountValidation(String overrideServiceCountValidation) {
        this.overrideServiceCountValidation = overrideServiceCountValidation;
    }
}

