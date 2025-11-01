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

@ApiModel(description="File Details")
public class FileDetails
implements Serializable {
    private static final long serialVersionUID = 7985694031294183319L;
    @ApiModelProperty(value="")
    private String documentPath;
    @ApiModelProperty(value="")
    private String documentDescription;
    @ApiModelProperty(value="")
    private String documentName;
    @ApiModelProperty(value="")
    private String kycReferenceId;
    @ApiModelProperty(value="")
    private String documentType;
    @ApiModelProperty(value="")
    private String ftpId;
    @ApiModelProperty(value="")
    private String subscriberId;
    @ApiModelProperty(value="")
    private String subscriberLevel;
    @ApiModelProperty(value="")
    private String modifiedUser;
    @ApiModelProperty(value="")
    private String isIdDocument;
    @ApiModelProperty(value="")
    private String documentId;
    @ApiModelProperty(value="")
    private String identificationId;
    @ApiModelProperty(value="")
    private String identificationType;
    @ApiModelProperty(value="")
    private String identificationNumber;

    public String toString() {
        return "FileDetails(documentPath=" + this.getDocumentPath() + ", documentDescription=" + this.getDocumentDescription() + ", documentName=" + this.getDocumentName() + ", kycReferenceId=" + this.getKycReferenceId() + ", documentType=" + this.getDocumentType() + ", ftpId=" + this.getFtpId() + ", subscriberId=" + this.getSubscriberId() + ", subscriberLevel=" + this.getSubscriberLevel() + ", modifiedUser=" + this.getModifiedUser() + ", isIdDocument=" + this.getIsIdDocument() + ", documentId=" + this.getDocumentId() + ", identificationId=" + this.getIdentificationId() + ", identificationType=" + this.getIdentificationType() + ", identificationNumber=" + this.getIdentificationNumber() + ")";
    }

    public String getDocumentPath() {
        return this.documentPath;
    }

    public String getDocumentDescription() {
        return this.documentDescription;
    }

    public String getDocumentName() {
        return this.documentName;
    }

    public String getKycReferenceId() {
        return this.kycReferenceId;
    }

    public String getDocumentType() {
        return this.documentType;
    }

    public String getFtpId() {
        return this.ftpId;
    }

    public String getSubscriberId() {
        return this.subscriberId;
    }

    public String getSubscriberLevel() {
        return this.subscriberLevel;
    }

    public String getModifiedUser() {
        return this.modifiedUser;
    }

    public String getIsIdDocument() {
        return this.isIdDocument;
    }

    public String getDocumentId() {
        return this.documentId;
    }

    public String getIdentificationId() {
        return this.identificationId;
    }

    public String getIdentificationType() {
        return this.identificationType;
    }

    public String getIdentificationNumber() {
        return this.identificationNumber;
    }

    public void setDocumentPath(String documentPath) {
        this.documentPath = documentPath;
    }

    public void setDocumentDescription(String documentDescription) {
        this.documentDescription = documentDescription;
    }

    public void setDocumentName(String documentName) {
        this.documentName = documentName;
    }

    public void setKycReferenceId(String kycReferenceId) {
        this.kycReferenceId = kycReferenceId;
    }

    public void setDocumentType(String documentType) {
        this.documentType = documentType;
    }

    public void setFtpId(String ftpId) {
        this.ftpId = ftpId;
    }

    public void setSubscriberId(String subscriberId) {
        this.subscriberId = subscriberId;
    }

    public void setSubscriberLevel(String subscriberLevel) {
        this.subscriberLevel = subscriberLevel;
    }

    public void setModifiedUser(String modifiedUser) {
        this.modifiedUser = modifiedUser;
    }

    public void setIsIdDocument(String isIdDocument) {
        this.isIdDocument = isIdDocument;
    }

    public void setDocumentId(String documentId) {
        this.documentId = documentId;
    }

    public void setIdentificationId(String identificationId) {
        this.identificationId = identificationId;
    }

    public void setIdentificationType(String identificationType) {
        this.identificationType = identificationType;
    }

    public void setIdentificationNumber(String identificationNumber) {
        this.identificationNumber = identificationNumber;
    }
}

