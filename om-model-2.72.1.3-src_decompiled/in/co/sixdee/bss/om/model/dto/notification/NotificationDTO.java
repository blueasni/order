/*
 * Decompiled with CFR 0.152.
 */
package in.co.sixdee.bss.om.model.dto.notification;

import in.co.sixdee.bss.om.model.dto.order.Order;
import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedHashMap;

public class NotificationDTO
implements Serializable,
Cloneable {
    private static final long serialVersionUID = 1L;
    private LinkedHashMap<String, String> attributes;
    private String traceId;
    private String requestId;
    private String channel;
    private String username;
    private String useremail;
    private Order order;
    private String messageTemplate;
    private HashMap<String, Object> workflowData;
    private boolean spocEnabled;
    private LinkedHashMap<String, Object> enrichmentResults;
    private String smsNumber;

    public LinkedHashMap<String, String> getAttributes() {
        return this.attributes;
    }

    public String getTraceId() {
        return this.traceId;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public String getChannel() {
        return this.channel;
    }

    public String getUsername() {
        return this.username;
    }

    public String getUseremail() {
        return this.useremail;
    }

    public Order getOrder() {
        return this.order;
    }

    public String getMessageTemplate() {
        return this.messageTemplate;
    }

    public HashMap<String, Object> getWorkflowData() {
        return this.workflowData;
    }

    public boolean isSpocEnabled() {
        return this.spocEnabled;
    }

    public LinkedHashMap<String, Object> getEnrichmentResults() {
        return this.enrichmentResults;
    }

    public String getSmsNumber() {
        return this.smsNumber;
    }

    public void setAttributes(LinkedHashMap<String, String> attributes) {
        this.attributes = attributes;
    }

    public void setTraceId(String traceId) {
        this.traceId = traceId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setUseremail(String useremail) {
        this.useremail = useremail;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public void setMessageTemplate(String messageTemplate) {
        this.messageTemplate = messageTemplate;
    }

    public void setWorkflowData(HashMap<String, Object> workflowData) {
        this.workflowData = workflowData;
    }

    public void setSpocEnabled(boolean spocEnabled) {
        this.spocEnabled = spocEnabled;
    }

    public void setEnrichmentResults(LinkedHashMap<String, Object> enrichmentResults) {
        this.enrichmentResults = enrichmentResults;
    }

    public void setSmsNumber(String smsNumber) {
        this.smsNumber = smsNumber;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof NotificationDTO)) {
            return false;
        }
        NotificationDTO other = (NotificationDTO)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.isSpocEnabled() != other.isSpocEnabled()) {
            return false;
        }
        LinkedHashMap<String, String> this$attributes = this.getAttributes();
        LinkedHashMap<String, String> other$attributes = other.getAttributes();
        if (this$attributes == null ? other$attributes != null : !((Object)this$attributes).equals(other$attributes)) {
            return false;
        }
        String this$traceId = this.getTraceId();
        String other$traceId = other.getTraceId();
        if (this$traceId == null ? other$traceId != null : !this$traceId.equals(other$traceId)) {
            return false;
        }
        String this$requestId = this.getRequestId();
        String other$requestId = other.getRequestId();
        if (this$requestId == null ? other$requestId != null : !this$requestId.equals(other$requestId)) {
            return false;
        }
        String this$channel = this.getChannel();
        String other$channel = other.getChannel();
        if (this$channel == null ? other$channel != null : !this$channel.equals(other$channel)) {
            return false;
        }
        String this$username = this.getUsername();
        String other$username = other.getUsername();
        if (this$username == null ? other$username != null : !this$username.equals(other$username)) {
            return false;
        }
        String this$useremail = this.getUseremail();
        String other$useremail = other.getUseremail();
        if (this$useremail == null ? other$useremail != null : !this$useremail.equals(other$useremail)) {
            return false;
        }
        Order this$order = this.getOrder();
        Order other$order = other.getOrder();
        if (this$order == null ? other$order != null : !this$order.equals(other$order)) {
            return false;
        }
        String this$messageTemplate = this.getMessageTemplate();
        String other$messageTemplate = other.getMessageTemplate();
        if (this$messageTemplate == null ? other$messageTemplate != null : !this$messageTemplate.equals(other$messageTemplate)) {
            return false;
        }
        HashMap<String, Object> this$workflowData = this.getWorkflowData();
        HashMap<String, Object> other$workflowData = other.getWorkflowData();
        if (this$workflowData == null ? other$workflowData != null : !((Object)this$workflowData).equals(other$workflowData)) {
            return false;
        }
        LinkedHashMap<String, Object> this$enrichmentResults = this.getEnrichmentResults();
        LinkedHashMap<String, Object> other$enrichmentResults = other.getEnrichmentResults();
        if (this$enrichmentResults == null ? other$enrichmentResults != null : !((Object)this$enrichmentResults).equals(other$enrichmentResults)) {
            return false;
        }
        String this$smsNumber = this.getSmsNumber();
        String other$smsNumber = other.getSmsNumber();
        return !(this$smsNumber == null ? other$smsNumber != null : !this$smsNumber.equals(other$smsNumber));
    }

    protected boolean canEqual(Object other) {
        return other instanceof NotificationDTO;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        result = result * 59 + (this.isSpocEnabled() ? 79 : 97);
        LinkedHashMap<String, String> $attributes = this.getAttributes();
        result = result * 59 + ($attributes == null ? 43 : ((Object)$attributes).hashCode());
        String $traceId = this.getTraceId();
        result = result * 59 + ($traceId == null ? 43 : $traceId.hashCode());
        String $requestId = this.getRequestId();
        result = result * 59 + ($requestId == null ? 43 : $requestId.hashCode());
        String $channel = this.getChannel();
        result = result * 59 + ($channel == null ? 43 : $channel.hashCode());
        String $username = this.getUsername();
        result = result * 59 + ($username == null ? 43 : $username.hashCode());
        String $useremail = this.getUseremail();
        result = result * 59 + ($useremail == null ? 43 : $useremail.hashCode());
        Order $order = this.getOrder();
        result = result * 59 + ($order == null ? 43 : $order.hashCode());
        String $messageTemplate = this.getMessageTemplate();
        result = result * 59 + ($messageTemplate == null ? 43 : $messageTemplate.hashCode());
        HashMap<String, Object> $workflowData = this.getWorkflowData();
        result = result * 59 + ($workflowData == null ? 43 : ((Object)$workflowData).hashCode());
        LinkedHashMap<String, Object> $enrichmentResults = this.getEnrichmentResults();
        result = result * 59 + ($enrichmentResults == null ? 43 : ((Object)$enrichmentResults).hashCode());
        String $smsNumber = this.getSmsNumber();
        result = result * 59 + ($smsNumber == null ? 43 : $smsNumber.hashCode());
        return result;
    }

    public String toString() {
        return "NotificationDTO(attributes=" + this.getAttributes() + ", traceId=" + this.getTraceId() + ", requestId=" + this.getRequestId() + ", channel=" + this.getChannel() + ", username=" + this.getUsername() + ", useremail=" + this.getUseremail() + ", order=" + this.getOrder() + ", messageTemplate=" + this.getMessageTemplate() + ", workflowData=" + this.getWorkflowData() + ", spocEnabled=" + this.isSpocEnabled() + ", enrichmentResults=" + this.getEnrichmentResults() + ", smsNumber=" + this.getSmsNumber() + ")";
    }

    public static class NotificationToken
    implements Serializable,
    Cloneable {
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
            if (!(o instanceof NotificationToken)) {
                return false;
            }
            NotificationToken other = (NotificationToken)o;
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
            return other instanceof NotificationToken;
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
            return "NotificationDTO.NotificationToken(id=" + this.getId() + ", value=" + this.getValue() + ")";
        }
    }
}

