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

@ApiModel(description="Attachment details")
public class Attachment
implements Serializable {
    private static final long serialVersionUID = 819804763466457052L;
    @ApiModelProperty(value="")
    private String content;
    @ApiModelProperty(value="")
    private String description;
    @ApiModelProperty(value="")
    private String id;
    @ApiModelProperty(value="")
    private String mimeType;
    @ApiModelProperty(value="")
    private String name;
    @ApiModelProperty(value="")
    private String url;
    @ApiModelProperty(value="")
    private String kycReferenceId;
    @ApiModelProperty(value="")
    private String createUser;
    @ApiModelProperty(value="")
    private String href;
    @ApiModelProperty(value="")
    private String modifiedDate;
    @ApiModelProperty(value="")
    private String modifiedUser;
    @ApiModelProperty(value="")
    private String type;

    public String toString() {
        return "Attachment(content=" + this.getContent() + ", description=" + this.getDescription() + ", id=" + this.getId() + ", mimeType=" + this.getMimeType() + ", name=" + this.getName() + ", url=" + this.getUrl() + ", kycReferenceId=" + this.getKycReferenceId() + ", createUser=" + this.getCreateUser() + ", href=" + this.getHref() + ", modifiedDate=" + this.getModifiedDate() + ", modifiedUser=" + this.getModifiedUser() + ", type=" + this.getType() + ")";
    }

    public String getContent() {
        return this.content;
    }

    public String getDescription() {
        return this.description;
    }

    public String getId() {
        return this.id;
    }

    public String getMimeType() {
        return this.mimeType;
    }

    public String getName() {
        return this.name;
    }

    public String getUrl() {
        return this.url;
    }

    public String getKycReferenceId() {
        return this.kycReferenceId;
    }

    public String getCreateUser() {
        return this.createUser;
    }

    public String getHref() {
        return this.href;
    }

    public String getModifiedDate() {
        return this.modifiedDate;
    }

    public String getModifiedUser() {
        return this.modifiedUser;
    }

    public String getType() {
        return this.type;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setMimeType(String mimeType) {
        this.mimeType = mimeType;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public void setKycReferenceId(String kycReferenceId) {
        this.kycReferenceId = kycReferenceId;
    }

    public void setCreateUser(String createUser) {
        this.createUser = createUser;
    }

    public void setHref(String href) {
        this.href = href;
    }

    public void setModifiedDate(String modifiedDate) {
        this.modifiedDate = modifiedDate;
    }

    public void setModifiedUser(String modifiedUser) {
        this.modifiedUser = modifiedUser;
    }

    public void setType(String type) {
        this.type = type;
    }
}

