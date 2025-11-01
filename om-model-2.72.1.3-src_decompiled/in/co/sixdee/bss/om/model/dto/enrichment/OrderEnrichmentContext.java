/*
 * Decompiled with CFR 0.152.
 */
package in.co.sixdee.bss.om.model.dto.enrichment;

import in.co.sixdee.bss.om.model.dto.enrichment.InvalidPlan;
import in.co.sixdee.bss.om.model.dto.order.Order;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;

public class OrderEnrichmentContext {
    private String requestId;
    private String traceId;
    private String entityId;
    private String channel;
    private String status;
    private String message;
    private String code;
    private Order order;
    private String callerName;
    private boolean isError;
    private boolean isBatchOrder;
    private List<String> enrichmentToRun;
    private LinkedHashMap<String, Object> enrichmentResults;
    private LinkedHashMap<String, String> attributes;
    private List<InvalidPlan> invalidPlans;
    private String enrichmentType;
    private HashMap<String, Object> workflowData;

    public LinkedHashMap<String, Object> getEnrichmentResults() {
        if (this.enrichmentResults == null) {
            this.enrichmentResults = new LinkedHashMap();
        }
        return this.enrichmentResults;
    }

    public HashMap<String, Object> getWorkflowData() {
        if (this.workflowData == null) {
            this.workflowData = new HashMap();
        }
        return this.workflowData;
    }

    public LinkedHashMap<String, String> getAttributes() {
        if (this.attributes == null) {
            this.attributes = new LinkedHashMap();
        }
        return this.attributes;
    }

    public List<InvalidPlan> getInvalidPlans() {
        if (this.invalidPlans == null) {
            this.invalidPlans = new ArrayList<InvalidPlan>();
        }
        return this.invalidPlans;
    }

    public List<String> getEnrichmentToRun() {
        if (this.enrichmentToRun == null) {
            this.enrichmentToRun = new ArrayList<String>();
        }
        return this.enrichmentToRun;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public String getTraceId() {
        return this.traceId;
    }

    public String getEntityId() {
        return this.entityId;
    }

    public String getChannel() {
        return this.channel;
    }

    public String getStatus() {
        return this.status;
    }

    public String getMessage() {
        return this.message;
    }

    public String getCode() {
        return this.code;
    }

    public Order getOrder() {
        return this.order;
    }

    public String getCallerName() {
        return this.callerName;
    }

    public boolean isError() {
        return this.isError;
    }

    public boolean isBatchOrder() {
        return this.isBatchOrder;
    }

    public String getEnrichmentType() {
        return this.enrichmentType;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public void setTraceId(String traceId) {
        this.traceId = traceId;
    }

    public void setEntityId(String entityId) {
        this.entityId = entityId;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public void setCallerName(String callerName) {
        this.callerName = callerName;
    }

    public void setError(boolean isError) {
        this.isError = isError;
    }

    public void setBatchOrder(boolean isBatchOrder) {
        this.isBatchOrder = isBatchOrder;
    }

    public void setEnrichmentToRun(List<String> enrichmentToRun) {
        this.enrichmentToRun = enrichmentToRun;
    }

    public void setEnrichmentResults(LinkedHashMap<String, Object> enrichmentResults) {
        this.enrichmentResults = enrichmentResults;
    }

    public void setAttributes(LinkedHashMap<String, String> attributes) {
        this.attributes = attributes;
    }

    public void setInvalidPlans(List<InvalidPlan> invalidPlans) {
        this.invalidPlans = invalidPlans;
    }

    public void setEnrichmentType(String enrichmentType) {
        this.enrichmentType = enrichmentType;
    }

    public void setWorkflowData(HashMap<String, Object> workflowData) {
        this.workflowData = workflowData;
    }
}

