/*
 * Decompiled with CFR 0.152.
 */
package in.co.sixdee.bss.om.model.dto;

import java.io.Serializable;

public class WorkFlowErrorBean
implements Serializable {
    private static final long serialVersionUID = 1L;
    private String code;
    private String message;
    private String system;
    private String field;
    private String request_id;

    public WorkFlowErrorBean(String code, String message, String system) {
        this.message = message;
        this.code = code;
        this.system = system;
    }

    public WorkFlowErrorBean(String code, String message, String system, String field) {
        this.message = message;
        this.code = code;
        this.system = system;
        this.field = field;
    }

    public String getCode() {
        return this.code;
    }

    public String getMessage() {
        return this.message;
    }

    public String getSystem() {
        return this.system;
    }

    public String getField() {
        return this.field;
    }

    public String getRequest_id() {
        return this.request_id;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setSystem(String system) {
        this.system = system;
    }

    public void setField(String field) {
        this.field = field;
    }

    public void setRequest_id(String request_id) {
        this.request_id = request_id;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof WorkFlowErrorBean)) {
            return false;
        }
        WorkFlowErrorBean other = (WorkFlowErrorBean)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$code = this.getCode();
        String other$code = other.getCode();
        if (this$code == null ? other$code != null : !this$code.equals(other$code)) {
            return false;
        }
        String this$message = this.getMessage();
        String other$message = other.getMessage();
        if (this$message == null ? other$message != null : !this$message.equals(other$message)) {
            return false;
        }
        String this$system = this.getSystem();
        String other$system = other.getSystem();
        if (this$system == null ? other$system != null : !this$system.equals(other$system)) {
            return false;
        }
        String this$field = this.getField();
        String other$field = other.getField();
        if (this$field == null ? other$field != null : !this$field.equals(other$field)) {
            return false;
        }
        String this$request_id = this.getRequest_id();
        String other$request_id = other.getRequest_id();
        return !(this$request_id == null ? other$request_id != null : !this$request_id.equals(other$request_id));
    }

    protected boolean canEqual(Object other) {
        return other instanceof WorkFlowErrorBean;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $code = this.getCode();
        result = result * 59 + ($code == null ? 43 : $code.hashCode());
        String $message = this.getMessage();
        result = result * 59 + ($message == null ? 43 : $message.hashCode());
        String $system = this.getSystem();
        result = result * 59 + ($system == null ? 43 : $system.hashCode());
        String $field = this.getField();
        result = result * 59 + ($field == null ? 43 : $field.hashCode());
        String $request_id = this.getRequest_id();
        result = result * 59 + ($request_id == null ? 43 : $request_id.hashCode());
        return result;
    }

    public String toString() {
        return "WorkFlowErrorBean(code=" + this.getCode() + ", message=" + this.getMessage() + ", system=" + this.getSystem() + ", field=" + this.getField() + ", request_id=" + this.getRequest_id() + ")";
    }

    public WorkFlowErrorBean() {
    }
}

