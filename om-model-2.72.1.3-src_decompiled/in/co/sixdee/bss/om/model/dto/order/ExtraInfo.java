/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 */
package in.co.sixdee.bss.om.model.dto.order;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import java.util.List;

public class ExtraInfo
implements Serializable {
    private static final long serialVersionUID = 1L;
    private List<Data> data;

    public String toString() {
        return "ExtraInfo(data=" + this.getData() + ")";
    }

    public List<Data> getData() {
        return this.data;
    }

    public void setData(List<Data> data) {
        this.data = data;
    }

    public static class Data
    implements Serializable {
        private static final long serialVersionUID = 1L;
        @JsonProperty(value="MSISDN")
        private String msisdn;
        private String serviceName;
        private String creditLimit;
        private String oldCreditLimit;
        private String deposit;
        private String iccId;

        public String toString() {
            return "ExtraInfo.Data(msisdn=" + this.getMsisdn() + ", serviceName=" + this.getServiceName() + ", creditLimit=" + this.getCreditLimit() + ", oldCreditLimit=" + this.getOldCreditLimit() + ", deposit=" + this.getDeposit() + ", iccId=" + this.getIccId() + ")";
        }

        public String getMsisdn() {
            return this.msisdn;
        }

        public String getServiceName() {
            return this.serviceName;
        }

        public String getCreditLimit() {
            return this.creditLimit;
        }

        public String getOldCreditLimit() {
            return this.oldCreditLimit;
        }

        public String getDeposit() {
            return this.deposit;
        }

        public String getIccId() {
            return this.iccId;
        }

        @JsonProperty(value="MSISDN")
        public void setMsisdn(String msisdn) {
            this.msisdn = msisdn;
        }

        public void setServiceName(String serviceName) {
            this.serviceName = serviceName;
        }

        public void setCreditLimit(String creditLimit) {
            this.creditLimit = creditLimit;
        }

        public void setOldCreditLimit(String oldCreditLimit) {
            this.oldCreditLimit = oldCreditLimit;
        }

        public void setDeposit(String deposit) {
            this.deposit = deposit;
        }

        public void setIccId(String iccId) {
            this.iccId = iccId;
        }
    }
}

