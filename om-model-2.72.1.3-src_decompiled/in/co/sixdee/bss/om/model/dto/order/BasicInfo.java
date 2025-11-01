/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 */
package in.co.sixdee.bss.om.model.dto.order;

import io.swagger.annotations.ApiModel;
import java.io.Serializable;

@ApiModel(description="Basic Info")
public class BasicInfo
implements Serializable {
    private static final long serialVersionUID = -724683954866364546L;
    private String id;
    private String value;

    public String toString() {
        return "BasicInfo(id=" + this.getId() + ", value=" + this.getValue() + ")";
    }

    public String getId() {
        return this.id;
    }

    public String getValue() {
        return this.value;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setValue(String value) {
        this.value = value;
    }
}

