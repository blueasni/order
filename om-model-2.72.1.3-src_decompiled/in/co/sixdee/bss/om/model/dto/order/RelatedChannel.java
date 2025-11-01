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

@ApiModel(description="Related channel to another entity. May be online web, mobile app, social ,etc.")
public class RelatedChannel
implements Serializable {
    private static final long serialVersionUID = -2705193565669766202L;
    @ApiModelProperty(required=true, value="Unique identifier of a related entity.")
    private String id;
    @ApiModelProperty(value="Reference of the related entity.")
    private String href;
    @ApiModelProperty(value="Name of the channel.")
    private String name;
    @ApiModelProperty(value="Role playing by the channel.")
    private String role;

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

    public String toString() {
        return "RelatedChannel(id=" + this.getId() + ", href=" + this.getHref() + ", name=" + this.getName() + ", role=" + this.getRole() + ")";
    }
}

