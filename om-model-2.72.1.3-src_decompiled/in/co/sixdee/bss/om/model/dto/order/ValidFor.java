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

@ApiModel(description="Customer Profile reference.")
public class ValidFor
implements Serializable {
    private static final long serialVersionUID = 7863348622320586247L;
    @ApiModelProperty(value="")
    private String startDateTime;
    @ApiModelProperty(value="")
    private String endDateTime;
    private String localizedEndDateTime;
    private String localizedStartDateTime;

    public String toString() {
        return "ValidFor(startDateTime=" + this.getStartDateTime() + ", endDateTime=" + this.getEndDateTime() + ", localizedEndDateTime=" + this.getLocalizedEndDateTime() + ", localizedStartDateTime=" + this.getLocalizedStartDateTime() + ")";
    }

    public String getStartDateTime() {
        return this.startDateTime;
    }

    public String getEndDateTime() {
        return this.endDateTime;
    }

    public String getLocalizedEndDateTime() {
        return this.localizedEndDateTime;
    }

    public String getLocalizedStartDateTime() {
        return this.localizedStartDateTime;
    }

    public void setStartDateTime(String startDateTime) {
        this.startDateTime = startDateTime;
    }

    public void setEndDateTime(String endDateTime) {
        this.endDateTime = endDateTime;
    }

    public void setLocalizedEndDateTime(String localizedEndDateTime) {
        this.localizedEndDateTime = localizedEndDateTime;
    }

    public void setLocalizedStartDateTime(String localizedStartDateTime) {
        this.localizedStartDateTime = localizedStartDateTime;
    }
}

