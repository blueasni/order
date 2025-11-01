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
import in.co.sixdee.bss.om.model.dto.order.Attachment;
import in.co.sixdee.bss.om.model.dto.order.FileDetails;
import in.co.sixdee.bss.om.model.dto.order.ValidFor;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;
import java.util.List;

@ApiModel(description="individual identification details")
public class IndividualIdentification
implements Serializable {
    private static final long serialVersionUID = 1L;
    @ApiModelProperty(value="")
    private String id;
    @ApiModelProperty(value="")
    private String identificationId;
    @ApiModelProperty(value="")
    private String identificationType;
    @ApiModelProperty(value="")
    private String issuingAuthority;
    @ApiModelProperty(value="")
    private String issuingDate;
    @ApiModelProperty(value="")
    private String modifyUser;
    @ApiModelProperty(value="")
    private String modifyDate;
    @JsonProperty(value="eKYCReferenceId")
    private String eKYCReferenceId;
    @ApiModelProperty(value="")
    private List<Attachment> attachment;
    @ApiModelProperty(value="")
    private ValidFor validFor;
    @ApiModelProperty(value="")
    private String identificationNumber;
    @ApiModelProperty(value="")
    private String idIssueDate;
    @ApiModelProperty(value="")
    private String idExpiryDate;
    @ApiModelProperty(value="")
    private String subscriberId;
    @ApiModelProperty(value="")
    private String subscriberLevel;
    @ApiModelProperty(value="")
    private String issuerId;
    private List<FileDetails> documentDetails;
    private String isExpired;
    @ApiModelProperty(value="")
    private String localizedExpiryDate;
    @ApiModelProperty(value="")
    private String localizedIssueDate;

    public String toString() {
        return "IndividualIdentification(id=" + this.getId() + ", identificationId=" + this.getIdentificationId() + ", identificationType=" + this.getIdentificationType() + ", issuingAuthority=" + this.getIssuingAuthority() + ", issuingDate=" + this.getIssuingDate() + ", modifyUser=" + this.getModifyUser() + ", modifyDate=" + this.getModifyDate() + ", eKYCReferenceId=" + this.getEKYCReferenceId() + ", attachment=" + this.getAttachment() + ", validFor=" + this.getValidFor() + ", identificationNumber=" + this.getIdentificationNumber() + ", idIssueDate=" + this.getIdIssueDate() + ", idExpiryDate=" + this.getIdExpiryDate() + ", subscriberId=" + this.getSubscriberId() + ", subscriberLevel=" + this.getSubscriberLevel() + ", issuerId=" + this.getIssuerId() + ", documentDetails=" + this.getDocumentDetails() + ", isExpired=" + this.getIsExpired() + ", localizedExpiryDate=" + this.getLocalizedExpiryDate() + ", localizedIssueDate=" + this.getLocalizedIssueDate() + ")";
    }

    public String getId() {
        return this.id;
    }

    public String getIdentificationId() {
        return this.identificationId;
    }

    public String getIdentificationType() {
        return this.identificationType;
    }

    public String getIssuingAuthority() {
        return this.issuingAuthority;
    }

    public String getIssuingDate() {
        return this.issuingDate;
    }

    public String getModifyUser() {
        return this.modifyUser;
    }

    public String getModifyDate() {
        return this.modifyDate;
    }

    public String getEKYCReferenceId() {
        return this.eKYCReferenceId;
    }

    public List<Attachment> getAttachment() {
        return this.attachment;
    }

    public ValidFor getValidFor() {
        return this.validFor;
    }

    public String getIdentificationNumber() {
        return this.identificationNumber;
    }

    public String getIdIssueDate() {
        return this.idIssueDate;
    }

    public String getIdExpiryDate() {
        return this.idExpiryDate;
    }

    public String getSubscriberId() {
        return this.subscriberId;
    }

    public String getSubscriberLevel() {
        return this.subscriberLevel;
    }

    public String getIssuerId() {
        return this.issuerId;
    }

    public List<FileDetails> getDocumentDetails() {
        return this.documentDetails;
    }

    public String getIsExpired() {
        return this.isExpired;
    }

    public String getLocalizedExpiryDate() {
        return this.localizedExpiryDate;
    }

    public String getLocalizedIssueDate() {
        return this.localizedIssueDate;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setIdentificationId(String identificationId) {
        this.identificationId = identificationId;
    }

    public void setIdentificationType(String identificationType) {
        this.identificationType = identificationType;
    }

    public void setIssuingAuthority(String issuingAuthority) {
        this.issuingAuthority = issuingAuthority;
    }

    public void setIssuingDate(String issuingDate) {
        this.issuingDate = issuingDate;
    }

    public void setModifyUser(String modifyUser) {
        this.modifyUser = modifyUser;
    }

    public void setModifyDate(String modifyDate) {
        this.modifyDate = modifyDate;
    }

    @JsonProperty(value="eKYCReferenceId")
    public void setEKYCReferenceId(String eKYCReferenceId) {
        this.eKYCReferenceId = eKYCReferenceId;
    }

    public void setAttachment(List<Attachment> attachment) {
        this.attachment = attachment;
    }

    public void setValidFor(ValidFor validFor) {
        this.validFor = validFor;
    }

    public void setIdentificationNumber(String identificationNumber) {
        this.identificationNumber = identificationNumber;
    }

    public void setIdIssueDate(String idIssueDate) {
        this.idIssueDate = idIssueDate;
    }

    public void setIdExpiryDate(String idExpiryDate) {
        this.idExpiryDate = idExpiryDate;
    }

    public void setSubscriberId(String subscriberId) {
        this.subscriberId = subscriberId;
    }

    public void setSubscriberLevel(String subscriberLevel) {
        this.subscriberLevel = subscriberLevel;
    }

    public void setIssuerId(String issuerId) {
        this.issuerId = issuerId;
    }

    public void setDocumentDetails(List<FileDetails> documentDetails) {
        this.documentDetails = documentDetails;
    }

    public void setIsExpired(String isExpired) {
        this.isExpired = isExpired;
    }

    public void setLocalizedExpiryDate(String localizedExpiryDate) {
        this.localizedExpiryDate = localizedExpiryDate;
    }

    public void setLocalizedIssueDate(String localizedIssueDate) {
        this.localizedIssueDate = localizedIssueDate;
    }
}

