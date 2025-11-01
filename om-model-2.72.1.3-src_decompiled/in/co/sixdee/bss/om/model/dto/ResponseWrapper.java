/*
 * Decompiled with CFR 0.152.
 */
package in.co.sixdee.bss.om.model.dto;

import java.io.Serializable;
import java.util.List;

public class ResponseWrapper
implements Serializable {
    private static final long serialVersionUID = 1L;
    private String message;
    private String request_id;
    private WorkFlowDataSet dataset = null;

    public String getMessage() {
        return this.message;
    }

    public String getRequest_id() {
        return this.request_id;
    }

    public WorkFlowDataSet getDataset() {
        return this.dataset;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setRequest_id(String request_id) {
        this.request_id = request_id;
    }

    public void setDataset(WorkFlowDataSet dataset) {
        this.dataset = dataset;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ResponseWrapper)) {
            return false;
        }
        ResponseWrapper other = (ResponseWrapper)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$message = this.getMessage();
        String other$message = other.getMessage();
        if (this$message == null ? other$message != null : !this$message.equals(other$message)) {
            return false;
        }
        String this$request_id = this.getRequest_id();
        String other$request_id = other.getRequest_id();
        if (this$request_id == null ? other$request_id != null : !this$request_id.equals(other$request_id)) {
            return false;
        }
        WorkFlowDataSet this$dataset = this.getDataset();
        WorkFlowDataSet other$dataset = other.getDataset();
        return !(this$dataset == null ? other$dataset != null : !((Object)this$dataset).equals(other$dataset));
    }

    protected boolean canEqual(Object other) {
        return other instanceof ResponseWrapper;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $message = this.getMessage();
        result = result * 59 + ($message == null ? 43 : $message.hashCode());
        String $request_id = this.getRequest_id();
        result = result * 59 + ($request_id == null ? 43 : $request_id.hashCode());
        WorkFlowDataSet $dataset = this.getDataset();
        result = result * 59 + ($dataset == null ? 43 : ((Object)$dataset).hashCode());
        return result;
    }

    public String toString() {
        return "ResponseWrapper(message=" + this.getMessage() + ", request_id=" + this.getRequest_id() + ", dataset=" + this.getDataset() + ")";
    }

    public static class WorkFlowDataSet
    implements Serializable {
        private static final long serialVersionUID = 1L;
        private List<Param> params;

        public List<Param> getParams() {
            return this.params;
        }

        public void setParams(List<Param> params) {
            this.params = params;
        }

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof WorkFlowDataSet)) {
                return false;
            }
            WorkFlowDataSet other = (WorkFlowDataSet)o;
            if (!other.canEqual(this)) {
                return false;
            }
            List<Param> this$params = this.getParams();
            List<Param> other$params = other.getParams();
            return !(this$params == null ? other$params != null : !((Object)this$params).equals(other$params));
        }

        protected boolean canEqual(Object other) {
            return other instanceof WorkFlowDataSet;
        }

        public int hashCode() {
            int PRIME = 59;
            int result = 1;
            List<Param> $params = this.getParams();
            result = result * 59 + ($params == null ? 43 : ((Object)$params).hashCode());
            return result;
        }

        public String toString() {
            return "ResponseWrapper.WorkFlowDataSet(params=" + this.getParams() + ")";
        }
    }

    public static class Param
    implements Serializable {
        private static final long serialVersionUID = 1L;
        private String id;
        private String value;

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

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof Param)) {
                return false;
            }
            Param other = (Param)o;
            if (!other.canEqual(this)) {
                return false;
            }
            String this$id = this.getId();
            String other$id = other.getId();
            if (this$id == null ? other$id != null : !this$id.equals(other$id)) {
                return false;
            }
            String this$value = this.getValue();
            String other$value = other.getValue();
            return !(this$value == null ? other$value != null : !this$value.equals(other$value));
        }

        protected boolean canEqual(Object other) {
            return other instanceof Param;
        }

        public int hashCode() {
            int PRIME = 59;
            int result = 1;
            String $id = this.getId();
            result = result * 59 + ($id == null ? 43 : $id.hashCode());
            String $value = this.getValue();
            result = result * 59 + ($value == null ? 43 : $value.hashCode());
            return result;
        }

        public String toString() {
            return "ResponseWrapper.Param(id=" + this.getId() + ", value=" + this.getValue() + ")";
        }
    }
}

