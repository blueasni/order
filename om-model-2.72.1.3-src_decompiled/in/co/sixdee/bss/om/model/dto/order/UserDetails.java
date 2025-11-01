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
public class UserDetails
implements Serializable {
    private static final long serialVersionUID = 1L;
    private String userCity;
    private String userRegion;

    public String getUserCity() {
        return this.userCity;
    }

    public String getUserRegion() {
        return this.userRegion;
    }

    public void setUserCity(String userCity) {
        this.userCity = userCity;
    }

    public void setUserRegion(String userRegion) {
        this.userRegion = userRegion;
    }

    public String toString() {
        return "UserDetails(userCity=" + this.getUserCity() + ", userRegion=" + this.getUserRegion() + ")";
    }
}

