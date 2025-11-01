/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 *  io.swagger.annotations.ApiModelProperty
 */
package in.co.sixdee.bss.om.model.dto.order;

import in.co.sixdee.bss.om.model.dto.order.Quantity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;

@ApiModel(description="Description of a productTerm linked to this orderItem. This represent a commitment with a duration")
public class Term
implements Serializable {
    private static final long serialVersionUID = -2221923995697958719L;
    @ApiModelProperty(value="Description of the productOrderTerm")
    private String description;
    @ApiModelProperty(value="Name of the productOrderTerm")
    private String name;
    @ApiModelProperty(value="Duration of the productOrderTerm")
    private Quantity duration;

    public String getDescription() {
        return this.description;
    }

    public String getName() {
        return this.name;
    }

    public Quantity getDuration() {
        return this.duration;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDuration(Quantity duration) {
        this.duration = duration;
    }

    public String toString() {
        return "Term(description=" + this.getDescription() + ", name=" + this.getName() + ", duration=" + this.getDuration() + ")";
    }
}

