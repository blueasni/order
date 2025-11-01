/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  io.swagger.annotations.ApiModel
 *  io.swagger.annotations.ApiModelProperty
 */
package in.co.sixdee.bss.om.model.dto.order;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;

@ApiModel(description="Related Entity reference. A related party defines party or party role linked to a specific entity.")
public class RelatedParty
implements Serializable {
    private static final long serialVersionUID = -4999110690978660898L;
    @ApiModelProperty(required=true, value="Unique identifier of a related entity.")
    private String id;
    @ApiModelProperty(value="Reference of the related entity.")
    private String href;
    @ApiModelProperty(value="Name of the related entity.")
    private String name;
    @ApiModelProperty(value="Role played by the related party")
    private String role;
    @JsonProperty(value="@type")
    @ApiModelProperty(value="Type of the related party")
    private String type = null;
    @JsonProperty(value="@referredType")
    @ApiModelProperty(value="referred Type of the related party")
    private String referredType = null;
    private String alternatePhoneNumber;
    private String city;
    private String country;
    private String dateOfBirth;
    private String emailAddress;
    private String organisation;
    private String phoneNumber;
    private String postCode;
    private String stateOrProvince;
    private String street1;
    private String street2;

    public String getId() {
        return this.id;
    }

    public String getHref() {
        return this.href;
    }

    public String getName() {
        return this.name;
    }

    public String getRole() {
        return this.role;
    }

    public String getType() {
        return this.type;
    }

    public String getReferredType() {
        return this.referredType;
    }

    public String getAlternatePhoneNumber() {
        return this.alternatePhoneNumber;
    }

    public String getCity() {
        return this.city;
    }

    public String getCountry() {
        return this.country;
    }

    public String getDateOfBirth() {
        return this.dateOfBirth;
    }

    public String getEmailAddress() {
        return this.emailAddress;
    }

    public String getOrganisation() {
        return this.organisation;
    }

    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public String getPostCode() {
        return this.postCode;
    }

    public String getStateOrProvince() {
        return this.stateOrProvince;
    }

    public String getStreet1() {
        return this.street1;
    }

    public String getStreet2() {
        return this.street2;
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

    public void setRole(String role) {
        this.role = role;
    }

    @JsonProperty(value="@type")
    public void setType(String type) {
        this.type = type;
    }

    @JsonProperty(value="@referredType")
    public void setReferredType(String referredType) {
        this.referredType = referredType;
    }

    public void setAlternatePhoneNumber(String alternatePhoneNumber) {
        this.alternatePhoneNumber = alternatePhoneNumber;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public void setEmailAddress(String emailAddress) {
        this.emailAddress = emailAddress;
    }

    public void setOrganisation(String organisation) {
        this.organisation = organisation;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setPostCode(String postCode) {
        this.postCode = postCode;
    }

    public void setStateOrProvince(String stateOrProvince) {
        this.stateOrProvince = stateOrProvince;
    }

    public void setStreet1(String street1) {
        this.street1 = street1;
    }

    public void setStreet2(String street2) {
        this.street2 = street2;
    }

    public String toString() {
        return "RelatedParty(id=" + this.getId() + ", href=" + this.getHref() + ", name=" + this.getName() + ", role=" + this.getRole() + ", type=" + this.getType() + ", referredType=" + this.getReferredType() + ", alternatePhoneNumber=" + this.getAlternatePhoneNumber() + ", city=" + this.getCity() + ", country=" + this.getCountry() + ", dateOfBirth=" + this.getDateOfBirth() + ", emailAddress=" + this.getEmailAddress() + ", organisation=" + this.getOrganisation() + ", phoneNumber=" + this.getPhoneNumber() + ", postCode=" + this.getPostCode() + ", stateOrProvince=" + this.getStateOrProvince() + ", street1=" + this.getStreet1() + ", street2=" + this.getStreet2() + ")";
    }
}

