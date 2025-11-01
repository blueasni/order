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

@ApiModel(description="Language ability details reference.")
public class LanguageAbility
implements Serializable {
    private static final long serialVersionUID = 3346684714351845560L;
    @ApiModelProperty(value="")
    private String languageCode;
    @ApiModelProperty(value="")
    private String languageName;

    public String toString() {
        return "LanguageAbility(languageCode=" + this.getLanguageCode() + ", languageName=" + this.getLanguageName() + ")";
    }

    public String getLanguageCode() {
        return this.languageCode;
    }

    public String getLanguageName() {
        return this.languageName;
    }

    public void setLanguageCode(String languageCode) {
        this.languageCode = languageCode;
    }

    public void setLanguageName(String languageName) {
        this.languageName = languageName;
    }
}

