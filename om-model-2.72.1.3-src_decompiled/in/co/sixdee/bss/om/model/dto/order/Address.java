/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.validation.annotation.Validated
 */
package in.co.sixdee.bss.om.model.dto.order;

import java.io.Serializable;
import org.springframework.validation.annotation.Validated;

@Validated
public class Address
implements Serializable {
    private static final long serialVersionUID = -5307933766487983688L;
    private String subscriberId;
    private String addressType;
    private String addressLineOne;
    private String addressLineTwo;
    private String addressLineThree;
    private String city;
    private String state;
    private String zipcode;
    private String country;
    private String addressId;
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

    public String getSubscriberId() {
        return this.subscriberId;
    }

    public String getAddressType() {
        return this.addressType;
    }

    public String getAddressLineOne() {
        return this.addressLineOne;
    }

    public String getAddressLineTwo() {
        return this.addressLineTwo;
    }

    public String getAddressLineThree() {
        return this.addressLineThree;
    }

    public String getCity() {
        return this.city;
    }

    public String getState() {
        return this.state;
    }

    public String getZipcode() {
        return this.zipcode;
    }

    public String getCountry() {
        return this.country;
    }

    public String getAddressId() {
        return this.addressId;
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

    public void setSubscriberId(String subscriberId) {
        this.subscriberId = subscriberId;
    }

    public void setAddressType(String addressType) {
        this.addressType = addressType;
    }

    public void setAddressLineOne(String addressLineOne) {
        this.addressLineOne = addressLineOne;
    }

    public void setAddressLineTwo(String addressLineTwo) {
        this.addressLineTwo = addressLineTwo;
    }

    public void setAddressLineThree(String addressLineThree) {
        this.addressLineThree = addressLineThree;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setState(String state) {
        this.state = state;
    }

    public void setZipcode(String zipcode) {
        this.zipcode = zipcode;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public void setAddressId(String addressId) {
        this.addressId = addressId;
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

    public String toString() {
        return "Address(subscriberId=" + this.getSubscriberId() + ", addressType=" + this.getAddressType() + ", addressLineOne=" + this.getAddressLineOne() + ", addressLineTwo=" + this.getAddressLineTwo() + ", addressLineThree=" + this.getAddressLineThree() + ", city=" + this.getCity() + ", state=" + this.getState() + ", zipcode=" + this.getZipcode() + ", country=" + this.getCountry() + ", addressId=" + this.getAddressId() + ", addrLine1=" + this.getAddrLine1() + ", addrLine2=" + this.getAddrLine2() + ", addrLine3=" + this.getAddrLine3() + ", addrLine4=" + this.getAddrLine4() + ", addrLine5=" + this.getAddrLine5() + ", addrLine6=" + this.getAddrLine6() + ", addrLine7=" + this.getAddrLine7() + ", addrLine8=" + this.getAddrLine8() + ", addrLine9=" + this.getAddrLine9() + ", addrLine10=" + this.getAddrLine10() + ", addrLine11=" + this.getAddrLine11() + ")";
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Address)) {
            return false;
        }
        Address other = (Address)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$subscriberId = this.getSubscriberId();
        String other$subscriberId = other.getSubscriberId();
        if (this$subscriberId == null ? other$subscriberId != null : !this$subscriberId.equals(other$subscriberId)) {
            return false;
        }
        String this$addressType = this.getAddressType();
        String other$addressType = other.getAddressType();
        if (this$addressType == null ? other$addressType != null : !this$addressType.equals(other$addressType)) {
            return false;
        }
        String this$addressLineOne = this.getAddressLineOne();
        String other$addressLineOne = other.getAddressLineOne();
        if (this$addressLineOne == null ? other$addressLineOne != null : !this$addressLineOne.equals(other$addressLineOne)) {
            return false;
        }
        String this$addressLineTwo = this.getAddressLineTwo();
        String other$addressLineTwo = other.getAddressLineTwo();
        if (this$addressLineTwo == null ? other$addressLineTwo != null : !this$addressLineTwo.equals(other$addressLineTwo)) {
            return false;
        }
        String this$addressLineThree = this.getAddressLineThree();
        String other$addressLineThree = other.getAddressLineThree();
        if (this$addressLineThree == null ? other$addressLineThree != null : !this$addressLineThree.equals(other$addressLineThree)) {
            return false;
        }
        String this$city = this.getCity();
        String other$city = other.getCity();
        if (this$city == null ? other$city != null : !this$city.equals(other$city)) {
            return false;
        }
        String this$state = this.getState();
        String other$state = other.getState();
        if (this$state == null ? other$state != null : !this$state.equals(other$state)) {
            return false;
        }
        String this$zipcode = this.getZipcode();
        String other$zipcode = other.getZipcode();
        if (this$zipcode == null ? other$zipcode != null : !this$zipcode.equals(other$zipcode)) {
            return false;
        }
        String this$country = this.getCountry();
        String other$country = other.getCountry();
        if (this$country == null ? other$country != null : !this$country.equals(other$country)) {
            return false;
        }
        String this$addressId = this.getAddressId();
        String other$addressId = other.getAddressId();
        if (this$addressId == null ? other$addressId != null : !this$addressId.equals(other$addressId)) {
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
        return !(this$addrLine11 == null ? other$addrLine11 != null : !this$addrLine11.equals(other$addrLine11));
    }

    protected boolean canEqual(Object other) {
        return other instanceof Address;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $subscriberId = this.getSubscriberId();
        result = result * 59 + ($subscriberId == null ? 43 : $subscriberId.hashCode());
        String $addressType = this.getAddressType();
        result = result * 59 + ($addressType == null ? 43 : $addressType.hashCode());
        String $addressLineOne = this.getAddressLineOne();
        result = result * 59 + ($addressLineOne == null ? 43 : $addressLineOne.hashCode());
        String $addressLineTwo = this.getAddressLineTwo();
        result = result * 59 + ($addressLineTwo == null ? 43 : $addressLineTwo.hashCode());
        String $addressLineThree = this.getAddressLineThree();
        result = result * 59 + ($addressLineThree == null ? 43 : $addressLineThree.hashCode());
        String $city = this.getCity();
        result = result * 59 + ($city == null ? 43 : $city.hashCode());
        String $state = this.getState();
        result = result * 59 + ($state == null ? 43 : $state.hashCode());
        String $zipcode = this.getZipcode();
        result = result * 59 + ($zipcode == null ? 43 : $zipcode.hashCode());
        String $country = this.getCountry();
        result = result * 59 + ($country == null ? 43 : $country.hashCode());
        String $addressId = this.getAddressId();
        result = result * 59 + ($addressId == null ? 43 : $addressId.hashCode());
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
        return result;
    }
}

