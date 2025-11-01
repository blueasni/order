/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 *  io.swagger.annotations.ApiModelProperty
 */
package in.co.sixdee.bss.om.model.dto.order;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;

@ApiModel(description="authentication")
public class Authentication
implements Serializable {
    private static final long serialVersionUID = -8109507268529481649L;
    @ApiModelProperty(value="")
    private String authType;
    @ApiModelProperty(value="")
    private String authId;

    public String toString() {
        return "Authentication(authType=" + this.getAuthType() + ", authId=" + this.getAuthId() + ")";
    }

    public String getAuthType() {
        return this.authType;
    }

    public String getAuthId() {
        return this.authId;
    }

    public void setAuthType(String authType) {
        this.authType = authType;
    }

    public void setAuthId(String authId) {
        this.authId = authId;
    }
}

