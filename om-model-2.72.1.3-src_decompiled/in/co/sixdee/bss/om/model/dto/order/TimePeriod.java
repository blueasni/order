/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  io.swagger.annotations.ApiModel
 *  io.swagger.annotations.ApiModelProperty
 *  javax.validation.Valid
 */
package in.co.sixdee.bss.om.model.dto.order;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;
import java.time.OffsetDateTime;
import java.util.Objects;
import javax.validation.Valid;

@ApiModel(description="A period of time, either as a deadline (endDateTime only) a startDateTime only, or both")
public class TimePeriod
implements Serializable {
    private static final long serialVersionUID = 4224074805770492599L;
    @JsonProperty(value="endDateTime")
    private OffsetDateTime endDateTime = null;
    @JsonProperty(value="startDateTime")
    private OffsetDateTime startDateTime = null;

    public TimePeriod endDateTime(OffsetDateTime endDateTime) {
        this.endDateTime = endDateTime;
        return this;
    }

    @ApiModelProperty(value="End of the time period, using IETC-RFC-3339 format")
    @Valid
    public OffsetDateTime getEndDateTime() {
        return this.endDateTime;
    }

    public void setEndDateTime(OffsetDateTime endDateTime) {
        this.endDateTime = endDateTime;
    }

    public TimePeriod startDateTime(OffsetDateTime startDateTime) {
        this.startDateTime = startDateTime;
        return this;
    }

    @ApiModelProperty(value="Start of the time period, using IETC-RFC-3339 format. If you define a start, you must also define an end")
    @Valid
    public OffsetDateTime getStartDateTime() {
        return this.startDateTime;
    }

    public void setStartDateTime(OffsetDateTime startDateTime) {
        this.startDateTime = startDateTime;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        TimePeriod timePeriod = (TimePeriod)o;
        return Objects.equals(this.endDateTime, timePeriod.endDateTime) && Objects.equals(this.startDateTime, timePeriod.startDateTime);
    }

    public int hashCode() {
        return Objects.hash(this.endDateTime, this.startDateTime);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class TimePeriod {\n");
        sb.append("    endDateTime: ").append(this.toIndentedString(this.endDateTime)).append("\n");
        sb.append("    startDateTime: ").append(this.toIndentedString(this.startDateTime)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    private String toIndentedString(Object o) {
        if (o == null) {
            return "null";
        }
        return o.toString().replace("\n", "\n    ");
    }
}

