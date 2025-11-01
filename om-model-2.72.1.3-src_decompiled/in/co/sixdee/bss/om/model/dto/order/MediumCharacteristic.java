/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 *  org.springframework.validation.annotation.Validated
 */
package in.co.sixdee.bss.om.model.dto.order;

import io.swagger.annotations.ApiModel;
import java.io.Serializable;
import org.springframework.validation.annotation.Validated;

@ApiModel(description="Contact Medium reference. A BillingService is a detailed description of a billable service")
@Validated
public class MediumCharacteristic
implements Serializable {
    private static final long serialVersionUID = 1L;
    private String city;
    private String country;
    private String emailAddress;
    private String faxNumber;
    private String phoneNumber;
    private String postCode;
    private String stateOrProvince;
    private String street1;
    private String street2;
    private String type;
    private String contactType;
    private String smsNumber;
    private String permanentAddress;
    private String residentialAddress;
    private String socialMediaAddress;
    private String companyContactNumber;
    private String alternateSmsNumber;
    private String altPhoneNumber;
    private String addrLine1;
    private String addrLine2;
    private String addrLine3;
    private String addrLine4;
    private String addrLine5;
    private String addrLine6;
    private String addrLine7;
    private String addrLine8;
    private String addrLine9;
    private String addrLine10;
    private String addrLine11;
    private String addressId;

    public String toString() {
        return "MediumCharacteristic(city=" + this.getCity() + ", country=" + this.getCountry() + ", emailAddress=" + this.getEmailAddress() + ", faxNumber=" + this.getFaxNumber() + ", phoneNumber=" + this.getPhoneNumber() + ", postCode=" + this.getPostCode() + ", stateOrProvince=" + this.getStateOrProvince() + ", street1=" + this.getStreet1() + ", street2=" + this.getStreet2() + ", type=" + this.getType() + ", contactType=" + this.getContactType() + ", smsNumber=" + this.getSmsNumber() + ", permanentAddress=" + this.getPermanentAddress() + ", residentialAddress=" + this.getResidentialAddress() + ", socialMediaAddress=" + this.getSocialMediaAddress() + ", companyContactNumber=" + this.getCompanyContactNumber() + ", alternateSmsNumber=" + this.getAlternateSmsNumber() + ", altPhoneNumber=" + this.getAltPhoneNumber() + ", addrLine1=" + this.getAddrLine1() + ", addrLine2=" + this.getAddrLine2() + ", addrLine3=" + this.getAddrLine3() + ", addrLine4=" + this.getAddrLine4() + ", addrLine5=" + this.getAddrLine5() + ", addrLine6=" + this.getAddrLine6() + ", addrLine7=" + this.getAddrLine7() + ", addrLine8=" + this.getAddrLine8() + ", addrLine9=" + this.getAddrLine9() + ", addrLine10=" + this.getAddrLine10() + ", addrLine11=" + this.getAddrLine11() + ", addressId=" + this.getAddressId() + ")";
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof MediumCharacteristic)) {
            return false;
        }
        MediumCharacteristic other = (MediumCharacteristic)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$city = this.getCity();
        String other$city = other.getCity();
        if (this$city == null ? other$city != null : !this$city.equals(other$city)) {
            return false;
        }
        String this$country = this.getCountry();
        String other$country = other.getCountry();
        if (this$country == null ? other$country != null : !this$country.equals(other$country)) {
            return false;
        }
        String this$emailAddress = this.getEmailAddress();
        String other$emailAddress = other.getEmailAddress();
        if (this$emailAddress == null ? other$emailAddress != null : !this$emailAddress.equals(other$emailAddress)) {
            return false;
        }
        String this$faxNumber = this.getFaxNumber();
        String other$faxNumber = other.getFaxNumber();
        if (this$faxNumber == null ? other$faxNumber != null : !this$faxNumber.equals(other$faxNumber)) {
            return false;
        }
        String this$phoneNumber = this.getPhoneNumber();
        String other$phoneNumber = other.getPhoneNumber();
        if (this$phoneNumber == null ? other$phoneNumber != null : !this$phoneNumber.equals(other$phoneNumber)) {
            return false;
        }
        String this$postCode = this.getPostCode();
        String other$postCode = other.getPostCode();
        if (this$postCode == null ? other$postCode != null : !this$postCode.equals(other$postCode)) {
            return false;
        }
        String this$stateOrProvince = this.getStateOrProvince();
        String other$stateOrProvince = other.getStateOrProvince();
        if (this$stateOrProvince == null ? other$stateOrProvince != null : !this$stateOrProvince.equals(other$stateOrProvince)) {
            return false;
        }
        String this$street1 = this.getStreet1();
        String other$street1 = other.getStreet1();
        if (this$street1 == null ? other$street1 != null : !this$street1.equals(other$street1)) {
            return false;
        }
        String this$street2 = this.getStreet2();
        String other$street2 = other.getStreet2();
        if (this$street2 == null ? other$street2 != null : !this$street2.equals(other$street2)) {
            return false;
        }
        String this$type = this.getType();
        String other$type = other.getType();
        if (this$type == null ? other$type != null : !this$type.equals(other$type)) {
            return false;
        }
        String this$contactType = this.getContactType();
        String other$contactType = other.getContactType();
        if (this$contactType == null ? other$contactType != null : !this$contactType.equals(other$contactType)) {
            return false;
        }
        String this$smsNumber = this.getSmsNumber();
        String other$smsNumber = other.getSmsNumber();
        if (this$smsNumber == null ? other$smsNumber != null : !this$smsNumber.equals(other$smsNumber)) {
            return false;
        }
        String this$permanentAddress = this.getPermanentAddress();
        String other$permanentAddress = other.getPermanentAddress();
        if (this$permanentAddress == null ? other$permanentAddress != null : !this$permanentAddress.equals(other$permanentAddress)) {
            return false;
        }
        String this$residentialAddress = this.getResidentialAddress();
        String other$residentialAddress = other.getResidentialAddress();
        if (this$residentialAddress == null ? other$residentialAddress != null : !this$residentialAddress.equals(other$residentialAddress)) {
            return false;
        }
        String this$socialMediaAddress = this.getSocialMediaAddress();
        String other$socialMediaAddress = other.getSocialMediaAddress();
        if (this$socialMediaAddress == null ? other$socialMediaAddress != null : !this$socialMediaAddress.equals(other$socialMediaAddress)) {
            return false;
        }
        String this$companyContactNumber = this.getCompanyContactNumber();
        String other$companyContactNumber = other.getCompanyContactNumber();
        if (this$companyContactNumber == null ? other$companyContactNumber != null : !this$companyContactNumber.equals(other$companyContactNumber)) {
            return false;
        }
        String this$alternateSmsNumber = this.getAlternateSmsNumber();
        String other$alternateSmsNumber = other.getAlternateSmsNumber();
        if (this$alternateSmsNumber == null ? other$alternateSmsNumber != null : !this$alternateSmsNumber.equals(other$alternateSmsNumber)) {
            return false;
        }
        String this$altPhoneNumber = this.getAltPhoneNumber();
        String other$altPhoneNumber = other.getAltPhoneNumber();
        if (this$altPhoneNumber == null ? other$altPhoneNumber != null : !this$altPhoneNumber.equals(other$altPhoneNumber)) {
            return false;
        }
        String this$addrLine1 = this.getAddrLine1();
        String other$addrLine1 = other.getAddrLine1();
        if (this$addrLine1 == null ? other$addrLine1 != null : !this$addrLine1.equals(other$addrLine1)) {
            return false;
        }
        String this$addrLine2 = this.getAddrLine2();
        String other$addrLine2 = other.getAddrLine2();
        if (this$addrLine2 == null ? other$addrLine2 != null : !this$addrLine2.equals(other$addrLine2)) {
            return false;
        }
        String this$addrLine3 = this.getAddrLine3();
        String other$addrLine3 = other.getAddrLine3();
        if (this$addrLine3 == null ? other$addrLine3 != null : !this$addrLine3.equals(other$addrLine3)) {
            return false;
        }
        String this$addrLine4 = this.getAddrLine4();
        String other$addrLine4 = other.getAddrLine4();
        if (this$addrLine4 == null ? other$addrLine4 != null : !this$addrLine4.equals(other$addrLine4)) {
            return false;
        }
        String this$addrLine5 = this.getAddrLine5();
        String other$addrLine5 = other.getAddrLine5();
        if (this$addrLine5 == null ? other$addrLine5 != null : !this$addrLine5.equals(other$addrLine5)) {
            return false;
        }
        String this$addrLine6 = this.getAddrLine6();
        String other$addrLine6 = other.getAddrLine6();
        if (this$addrLine6 == null ? other$addrLine6 != null : !this$addrLine6.equals(other$addrLine6)) {
            return false;
        }
        String this$addrLine7 = this.getAddrLine7();
        String other$addrLine7 = other.getAddrLine7();
        if (this$addrLine7 == null ? other$addrLine7 != null : !this$addrLine7.equals(other$addrLine7)) {
            return false;
        }
        String this$addrLine8 = this.getAddrLine8();
        String other$addrLine8 = other.getAddrLine8();
        if (this$addrLine8 == null ? other$addrLine8 != null : !this$addrLine8.equals(other$addrLine8)) {
            return false;
        }
        String this$addrLine9 = this.getAddrLine9();
        String other$addrLine9 = other.getAddrLine9();
        if (this$addrLine9 == null ? other$addrLine9 != null : !this$addrLine9.equals(other$addrLine9)) {
            return false;
        }
        String this$addrLine10 = this.getAddrLine10();
        String other$addrLine10 = other.getAddrLine10();
        if (this$addrLine10 == null ? other$addrLine10 != null : !this$addrLine10.equals(other$addrLine10)) {
            return false;
        }
        String this$addrLine11 = this.getAddrLine11();
        String other$addrLine11 = other.getAddrLine11();
        if (this$addrLine11 == null ? other$addrLine11 != null : !this$addrLine11.equals(other$addrLine11)) {
            return false;
        }
        String this$addressId = this.getAddressId();
        String other$addressId = other.getAddressId();
        return !(this$addressId == null ? other$addressId != null : !this$addressId.equals(other$addressId));
    }

    protected boolean canEqual(Object other) {
        return other instanceof MediumCharacteristic;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $city = this.getCity();
        result = result * 59 + ($city == null ? 43 : $city.hashCode());
        String $country = this.getCountry();
        result = result * 59 + ($country == null ? 43 : $country.hashCode());
        String $emailAddress = this.getEmailAddress();
        result = result * 59 + ($emailAddress == null ? 43 : $emailAddress.hashCode());
        String $faxNumber = this.getFaxNumber();
        result = result * 59 + ($faxNumber == null ? 43 : $faxNumber.hashCode());
        String $phoneNumber = this.getPhoneNumber();
        result = result * 59 + ($phoneNumber == null ? 43 : $phoneNumber.hashCode());
        String $postCode = this.getPostCode();
        result = result * 59 + ($postCode == null ? 43 : $postCode.hashCode());
        String $stateOrProvince = this.getStateOrProvince();
        result = result * 59 + ($stateOrProvince == null ? 43 : $stateOrProvince.hashCode());
        String $street1 = this.getStreet1();
        result = result * 59 + ($street1 == null ? 43 : $street1.hashCode());
        String $street2 = this.getStreet2();
        result = result * 59 + ($street2 == null ? 43 : $street2.hashCode());
        String $type = this.getType();
        result = result * 59 + ($type == null ? 43 : $type.hashCode());
        String $contactType = this.getContactType();
        result = result * 59 + ($contactType == null ? 43 : $contactType.hashCode());
        String $smsNumber = this.getSmsNumber();
        result = result * 59 + ($smsNumber == null ? 43 : $smsNumber.hashCode());
        String $permanentAddress = this.getPermanentAddress();
        result = result * 59 + ($permanentAddress == null ? 43 : $permanentAddress.hashCode());
        String $residentialAddress = this.getResidentialAddress();
        result = result * 59 + ($residentialAddress == null ? 43 : $residentialAddress.hashCode());
        String $socialMediaAddress = this.getSocialMediaAddress();
        result = result * 59 + ($socialMediaAddress == null ? 43 : $socialMediaAddress.hashCode());
        String $companyContactNumber = this.getCompanyContactNumber();
        result = result * 59 + ($companyContactNumber == null ? 43 : $companyContactNumber.hashCode());
        String $alternateSmsNumber = this.getAlternateSmsNumber();
        result = result * 59 + ($alternateSmsNumber == null ? 43 : $alternateSmsNumber.hashCode());
        String $altPhoneNumber = this.getAltPhoneNumber();
        result = result * 59 + ($altPhoneNumber == null ? 43 : $altPhoneNumber.hashCode());
        String $addrLine1 = this.getAddrLine1();
        result = result * 59 + ($addrLine1 == null ? 43 : $addrLine1.hashCode());
        String $addrLine2 = this.getAddrLine2();
        result = result * 59 + ($addrLine2 == null ? 43 : $addrLine2.hashCode());
        String $addrLine3 = this.getAddrLine3();
        result = result * 59 + ($addrLine3 == null ? 43 : $addrLine3.hashCode());
        String $addrLine4 = this.getAddrLine4();
        result = result * 59 + ($addrLine4 == null ? 43 : $addrLine4.hashCode());
        String $addrLine5 = this.getAddrLine5();
        result = result * 59 + ($addrLine5 == null ? 43 : $addrLine5.hashCode());
        String $addrLine6 = this.getAddrLine6();
        result = result * 59 + ($addrLine6 == null ? 43 : $addrLine6.hashCode());
        String $addrLine7 = this.getAddrLine7();
        result = result * 59 + ($addrLine7 == null ? 43 : $addrLine7.hashCode());
        String $addrLine8 = this.getAddrLine8();
        result = result * 59 + ($addrLine8 == null ? 43 : $addrLine8.hashCode());
        String $addrLine9 = this.getAddrLine9();
        result = result * 59 + ($addrLine9 == null ? 43 : $addrLine9.hashCode());
        String $addrLine10 = this.getAddrLine10();
        result = result * 59 + ($addrLine10 == null ? 43 : $addrLine10.hashCode());
        String $addrLine11 = this.getAddrLine11();
        result = result * 59 + ($addrLine11 == null ? 43 : $addrLine11.hashCode());
        String $addressId = this.getAddressId();
        result = result * 59 + ($addressId == null ? 43 : $addressId.hashCode());
        return result;
    }

    public String getCity() {
        return this.city;
    }

    public String getCountry() {
        return this.country;
    }

    public String getEmailAddress() {
        return this.emailAddress;
    }

    public String getFaxNumber() {
        return this.faxNumber;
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

    public String getType() {
        return this.type;
    }

    public String getContactType() {
        return this.contactType;
    }

    public String getSmsNumber() {
        return this.smsNumber;
    }

    public String getPermanentAddress() {
        return this.permanentAddress;
    }

    public String getResidentialAddress() {
        return this.residentialAddress;
    }

    public String getSocialMediaAddress() {
        return this.socialMediaAddress;
    }

    public String getCompanyContactNumber() {
        return this.companyContactNumber;
    }

    public String getAlternateSmsNumber() {
        return this.alternateSmsNumber;
    }

    public String getAltPhoneNumber() {
        return this.altPhoneNumber;
    }

    public String getAddrLine1() {
        return this.addrLine1;
    }

    public String getAddrLine2() {
        return this.addrLine2;
    }

    public String getAddrLine3() {
        return this.addrLine3;
    }

    public String getAddrLine4() {
        return this.addrLine4;
    }

    public String getAddrLine5() {
        return this.addrLine5;
    }

    public String getAddrLine6() {
        return this.addrLine6;
    }

    public String getAddrLine7() {
        return this.addrLine7;
    }

    public String getAddrLine8() {
        return this.addrLine8;
    }

    public String getAddrLine9() {
        return this.addrLine9;
    }

    public String getAddrLine10() {
        return this.addrLine10;
    }

    public String getAddrLine11() {
        return this.addrLine11;
    }

    public String getAddressId() {
        return this.addressId;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public void setEmailAddress(String emailAddress) {
        this.emailAddress = emailAddress;
    }

    public void setFaxNumber(String faxNumber) {
        this.faxNumber = faxNumber;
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

    public void setType(String type) {
        this.type = type;
    }

    public void setContactType(String contactType) {
        this.contactType = contactType;
    }

    public void setSmsNumber(String smsNumber) {
        this.smsNumber = smsNumber;
    }

    public void setPermanentAddress(String permanentAddress) {
        this.permanentAddress = permanentAddress;
    }

    public void setResidentialAddress(String residentialAddress) {
        this.residentialAddress = residentialAddress;
    }

    public void setSocialMediaAddress(String socialMediaAddress) {
        this.socialMediaAddress = socialMediaAddress;
    }

    public void setCompanyContactNumber(String companyContactNumber) {
        this.companyContactNumber = companyContactNumber;
    }

    public void setAlternateSmsNumber(String alternateSmsNumber) {
        this.alternateSmsNumber = alternateSmsNumber;
    }

    public void setAltPhoneNumber(String altPhoneNumber) {
        this.altPhoneNumber = altPhoneNumber;
    }

    public void setAddrLine1(String addrLine1) {
        this.addrLine1 = addrLine1;
    }

    public void setAddrLine2(String addrLine2) {
        this.addrLine2 = addrLine2;
    }

    public void setAddrLine3(String addrLine3) {
        this.addrLine3 = addrLine3;
    }

    public void setAddrLine4(String addrLine4) {
        this.addrLine4 = addrLine4;
    }

    public void setAddrLine5(String addrLine5) {
        this.addrLine5 = addrLine5;
    }

    public void setAddrLine6(String addrLine6) {
        this.addrLine6 = addrLine6;
    }

    public void setAddrLine7(String addrLine7) {
        this.addrLine7 = addrLine7;
    }

    public void setAddrLine8(String addrLine8) {
        this.addrLine8 = addrLine8;
    }

    public void setAddrLine9(String addrLine9) {
        this.addrLine9 = addrLine9;
    }

    public void setAddrLine10(String addrLine10) {
        this.addrLine10 = addrLine10;
    }

    public void setAddrLine11(String addrLine11) {
        this.addrLine11 = addrLine11;
    }

    public void setAddressId(String addressId) {
        this.addressId = addressId;
    }
}

