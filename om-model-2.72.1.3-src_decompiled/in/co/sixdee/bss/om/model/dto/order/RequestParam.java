/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 */
package in.co.sixdee.bss.om.model.dto.order;

import in.co.sixdee.bss.om.model.dto.order.Dataset;
import io.swagger.annotations.ApiModel;
import java.io.Serializable;
import java.util.List;

@ApiModel
public class RequestParam
implements Serializable {
    private static final long serialVersionUID = -364578302256477536L;
    private List<Dataset> data;

    public List<Dataset> getData() {
        return this.data;
    }

    public void setData(List<Dataset> data) {
        this.data = data;
    }

    public String toString() {
        return "RequestParam(data=" + this.getData() + ")";
    }
}

