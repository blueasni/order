/*
 * Decompiled with CFR 0.152.
 */
package in.co.sixdee.bss.om.model.dto;

import in.co.sixdee.bss.om.model.dto.WorkItemAuditDTO;
import in.co.sixdee.bss.om.model.dto.order.Cart;
import in.co.sixdee.bss.om.model.dto.order.Order;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;

public class OrderFlowContext
implements Serializable {
    private static final long serialVersionUID = 8156692427412710255L;
    private String traceId;
    private String channel;
    private String username;
    private String useremail;
    private String entityId;
    private String orderId;
    private Order order;
    private String featureId;
    private HashMap<String, Object> workflowData;
    private HashMap<String, Object> objectAttributes;
    private LinkedHashMap<String, String> attributes;
    private ErrorDetail errorDetail;
    private boolean error;
    private List<WorkItemAuditDTO> workItemAudits;
    private HashMap<String, List<HashMap<String, String>>> subOrderAttributes;
    private String edrType;
    private String requestId;
    private Cart newBasePlanCart;
    private Cart newAddonCart;
    private Cart oldCart;
    private String response;
    private LinkedHashMap<String, Object> enrichmentResults;
    private boolean enrichmentError;
    private String enrichmentFailureReason;
    private String errorCode;
    private boolean orderEnriched;
    private String batchId;
    private String batchRowSeqId;
    private String enrichmentType;
    private long timeTakenForThirdParty;
    private long timeTakenForServiceTask;
    private String retryRequestId;
    private String esbRequestId;
    private boolean permanentFailed;

    public LinkedHashMap<String, String> getAttributes() {
        if (this.attributes == null) {
            this.attributes = new LinkedHashMap();
        }
        return this.attributes;
    }

    public ErrorDetail getErrorDetail() {
        if (this.errorDetail == null) {
            this.errorDetail = new ErrorDetail();
        }
        return this.errorDetail;
    }

    public void clearError() {
        this.error = false;
        this.errorDetail = null;
    }

    public List<WorkItemAuditDTO> getWorkItemAudits() {
        if (this.workItemAudits == null) {
            this.workItemAudits = new ArrayList<WorkItemAuditDTO>();
        }
        return this.workItemAudits;
    }

    public HashMap<String, List<HashMap<String, String>>> getSubOrderAttributes() {
        if (this.subOrderAttributes == null) {
            this.subOrderAttributes = new HashMap();
        }
        return this.subOrderAttributes;
    }

    public HashMap<String, Object> getObjectAttributes() {
        if (this.objectAttributes == null) {
            this.objectAttributes = new HashMap();
        }
        return this.objectAttributes;
    }

    public String toString() {
        return "OrderFlowContext(traceId=" + this.getTraceId() + ", channel=" + this.getChannel() + ", username=" + this.getUsername() + ", useremail=" + this.getUseremail() + ", entityId=" + this.getEntityId() + ", orderId=" + this.getOrderId() + ", order=" + this.getOrder() + ", featureId=" + this.getFeatureId() + ", workflowData=" + this.getWorkflowData() + ", objectAttributes=" + this.getObjectAttributes() + ", attributes=" + this.getAttributes() + ", errorDetail=" + this.getErrorDetail() + ", error=" + this.isError() + ", workItemAudits=" + this.getWorkItemAudits() + ", subOrderAttributes=" + this.getSubOrderAttributes() + ", edrType=" + this.getEdrType() + ", requestId=" + this.getRequestId() + ", newBasePlanCart=" + this.getNewBasePlanCart() + ", newAddonCart=" + this.getNewAddonCart() + ", oldCart=" + this.getOldCart() + ", response=" + this.getResponse() + ", enrichmentResults=" + this.getEnrichmentResults() + ", enrichmentError=" + this.isEnrichmentError() + ", enrichmentFailureReason=" + this.getEnrichmentFailureReason() + ", errorCode=" + this.getErrorCode() + ", orderEnriched=" + this.isOrderEnriched() + ", batchId=" + this.getBatchId() + ", batchRowSeqId=" + this.getBatchRowSeqId() + ", enrichmentType=" + this.getEnrichmentType() + ", timeTakenForThirdParty=" + this.getTimeTakenForThirdParty() + ", timeTakenForServiceTask=" + this.getTimeTakenForServiceTask() + ", retryRequestId=" + this.getRetryRequestId() + ", esbRequestId=" + this.getEsbRequestId() + ", permanentFailed=" + this.isPermanentFailed() + ")";
    }

    public String getTraceId() {
        return this.traceId;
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

    public String getEntityId() {
        return this.entityId;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public Order getOrder() {
        return this.order;
    }

    public String getFeatureId() {
        return this.featureId;
    }

    public HashMap<String, Object> getWorkflowData() {
        return this.workflowData;
    }

    public boolean isError() {
        return this.error;
    }

    public String getEdrType() {
        return this.edrType;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public Cart getNewBasePlanCart() {
        return this.newBasePlanCart;
    }

    public Cart getNewAddonCart() {
        return this.newAddonCart;
    }

    public Cart getOldCart() {
        return this.oldCart;
    }

    public String getResponse() {
        return this.response;
    }

    public LinkedHashMap<String, Object> getEnrichmentResults() {
        return this.enrichmentResults;
    }

    public boolean isEnrichmentError() {
        return this.enrichmentError;
    }

    public String getEnrichmentFailureReason() {
        return this.enrichmentFailureReason;
    }

    public String getErrorCode() {
        return this.errorCode;
    }

    public boolean isOrderEnriched() {
        return this.orderEnriched;
    }

    public String getBatchId() {
        return this.batchId;
    }

    public String getBatchRowSeqId() {
        return this.batchRowSeqId;
    }

    public String getEnrichmentType() {
        return this.enrichmentType;
    }

    public long getTimeTakenForThirdParty() {
        return this.timeTakenForThirdParty;
    }

    public long getTimeTakenForServiceTask() {
        return this.timeTakenForServiceTask;
    }

    public String getRetryRequestId() {
        return this.retryRequestId;
    }

    public String getEsbRequestId() {
        return this.esbRequestId;
    }

    public boolean isPermanentFailed() {
        return this.permanentFailed;
    }

    public void setTraceId(String traceId) {
        this.traceId = traceId;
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

    public void setEntityId(String entityId) {
        this.entityId = entityId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public void setFeatureId(String featureId) {
        this.featureId = featureId;
    }

    public void setWorkflowData(HashMap<String, Object> workflowData) {
        this.workflowData = workflowData;
    }

    public void setObjectAttributes(HashMap<String, Object> objectAttributes) {
        this.objectAttributes = objectAttributes;
    }

    public void setAttributes(LinkedHashMap<String, String> attributes) {
        this.attributes = attributes;
    }

    public void setErrorDetail(ErrorDetail errorDetail) {
        this.errorDetail = errorDetail;
    }

    public void setError(boolean error) {
        this.error = error;
    }

    public void setWorkItemAudits(List<WorkItemAuditDTO> workItemAudits) {
        this.workItemAudits = workItemAudits;
    }

    public void setSubOrderAttributes(HashMap<String, List<HashMap<String, String>>> subOrderAttributes) {
        this.subOrderAttributes = subOrderAttributes;
    }

    public void setEdrType(String edrType) {
        this.edrType = edrType;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public void setNewBasePlanCart(Cart newBasePlanCart) {
        this.newBasePlanCart = newBasePlanCart;
    }

    public void setNewAddonCart(Cart newAddonCart) {
        this.newAddonCart = newAddonCart;
    }

    public void setOldCart(Cart oldCart) {
        this.oldCart = oldCart;
    }

    public void setResponse(String response) {
        this.response = response;
    }

    public void setEnrichmentResults(LinkedHashMap<String, Object> enrichmentResults) {
        this.enrichmentResults = enrichmentResults;
    }

    public void setEnrichmentError(boolean enrichmentError) {
        this.enrichmentError = enrichmentError;
    }

    public void setEnrichmentFailureReason(String enrichmentFailureReason) {
        this.enrichmentFailureReason = enrichmentFailureReason;
    }

    public void setErrorCode(String errorCode) {
        this.errorCode = errorCode;
    }

    public void setOrderEnriched(boolean orderEnriched) {
        this.orderEnriched = orderEnriched;
    }

    public void setBatchId(String batchId) {
        this.batchId = batchId;
    }

    public void setBatchRowSeqId(String batchRowSeqId) {
        this.batchRowSeqId = batchRowSeqId;
    }

    public void setEnrichmentType(String enrichmentType) {
        this.enrichmentType = enrichmentType;
    }

    public void setTimeTakenForThirdParty(long timeTakenForThirdParty) {
        this.timeTakenForThirdParty = timeTakenForThirdParty;
    }

    public void setTimeTakenForServiceTask(long timeTakenForServiceTask) {
        this.timeTakenForServiceTask = timeTakenForServiceTask;
    }

    public void setRetryRequestId(String retryRequestId) {
        this.retryRequestId = retryRequestId;
    }

    public void setEsbRequestId(String esbRequestId) {
        this.esbRequestId = esbRequestId;
    }

    public void setPermanentFailed(boolean permanentFailed) {
        this.permanentFailed = permanentFailed;
    }

    public static class ErrorDetail
    implements Serializable {
        private static final long serialVersionUID = 2788861149311104861L;
        private String code;
        private String message;
        private String system;

        public ErrorDetail() {
        }

        public ErrorDetail(String code, String message, String system) {
            this.code = code;
            this.message = message;
            this.system = system;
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

        public void setCode(String code) {
            this.code = code;
        }

        public void setMessage(String message) {
            this.message = message;
        }

        public void setSystem(String system) {
            this.system = system;
        }

        public String toString() {
            return "OrderFlowContext.ErrorDetail(code=" + this.getCode() + ", message=" + this.getMessage() + ", system=" + this.getSystem() + ")";
        }
    }
}

