/*
 * Decompiled with CFR 0.152.
 */
package in.co.sixdee.bss.om.model.dto.esb;

import in.co.sixdee.bss.om.model.dto.esb.ServiceCharacteristic;
import java.io.Serializable;
import java.util.List;

public class ESBResponse
implements Serializable {
    private static final long serialVersionUID = 1112429249633342212L;
    private List<ServiceCharacteristic> serviceCharacteristic;
    private ESBResponseHeader responseHeader;

    public List<ServiceCharacteristic> getServiceCharacteristic() {
        return this.serviceCharacteristic;
    }

    public ESBResponseHeader getResponseHeader() {
        return this.responseHeader;
    }

    public void setServiceCharacteristic(List<ServiceCharacteristic> serviceCharacteristic) {
        this.serviceCharacteristic = serviceCharacteristic;
    }

    public void setResponseHeader(ESBResponseHeader responseHeader) {
        this.responseHeader = responseHeader;
    }

    public static class ESBResponseHeader
    implements Serializable {
        private static final long serialVersionUID = -8809863206061218993L;
        private String requestId;
        private String responeId;
        private String responseMessage;
        private String responseStatus;
        private String responseTimestamp;
        private String source;

        public String getRequestId() {
            return this.requestId;
        }

        public String getResponeId() {
            return this.responeId;
        }

        public String getResponseMessage() {
            return this.responseMessage;
        }

        public String getResponseStatus() {
            return this.responseStatus;
        }

        public String getResponseTimestamp() {
            return this.responseTimestamp;
        }

        public String getSource() {
            return this.source;
        }

        public void setRequestId(String requestId) {
            this.requestId = requestId;
        }

        public void setResponeId(String responeId) {
            this.responeId = responeId;
        }

        public void setResponseMessage(String responseMessage) {
            this.responseMessage = responseMessage;
        }

        public void setResponseStatus(String responseStatus) {
            this.responseStatus = responseStatus;
        }

        public void setResponseTimestamp(String responseTimestamp) {
            this.responseTimestamp = responseTimestamp;
        }

        public void setSource(String source) {
            this.source = source;
        }
    }
}

