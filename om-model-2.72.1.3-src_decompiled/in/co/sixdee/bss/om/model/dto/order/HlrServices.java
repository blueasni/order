/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 */
package in.co.sixdee.bss.om.model.dto.order;

import io.swagger.annotations.ApiModel;
import java.io.Serializable;

@ApiModel
public class HlrServices
implements Serializable {
    private static final long serialVersionUID = 1L;
    private String name;
    private String status;
    private String b_msisdn;

    public String getName() {
        return this.name;
    }

    public String getStatus() {
        return this.status;
    }

    public String getB_msisdn() {
        return this.b_msisdn;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setB_msisdn(String b_msisdn) {
        this.b_msisdn = b_msisdn;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof HlrServices)) {
            return false;
        }
        HlrServices other = (HlrServices)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$name = this.getName();
        String other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) {
            return false;
        }
        String this$status = this.getStatus();
        String other$status = other.getStatus();
        if (this$status == null ? other$status != null : !this$status.equals(other$status)) {
            return false;
        }
        String this$b_msisdn = this.getB_msisdn();
        String other$b_msisdn = other.getB_msisdn();
        return !(this$b_msisdn == null ? other$b_msisdn != null : !this$b_msisdn.equals(other$b_msisdn));
    }

    protected boolean canEqual(Object other) {
        return other instanceof HlrServices;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        String $status = this.getStatus();
        result = result * 59 + ($status == null ? 43 : $status.hashCode());
        String $b_msisdn = this.getB_msisdn();
        result = result * 59 + ($b_msisdn == null ? 43 : $b_msisdn.hashCode());
        return result;
    }

    public String toString() {
        return "HlrServices(name=" + this.getName() + ", status=" + this.getStatus() + ", b_msisdn=" + this.getB_msisdn() + ")";
    }
}

