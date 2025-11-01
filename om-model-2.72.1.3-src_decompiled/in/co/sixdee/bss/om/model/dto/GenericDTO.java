/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.springframework.context.annotation.Scope
 *  org.springframework.stereotype.Component
 */
package in.co.sixdee.bss.om.model.dto;

import in.co.sixdee.bss.om.model.dto.OrderDTO;
import in.co.sixdee.bss.om.model.dto.SubOrderDTO;
import in.co.sixdee.bss.om.model.dto.SubOrderStageDTO;
import in.co.sixdee.bss.om.model.dto.WorkItemAuditDTO;
import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import lombok.Generated;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope(value="prototype")
@Generated
public class GenericDTO
implements Serializable {
    private static final long serialVersionUID = 1L;
    private String traceId;
    private String transactionId;
    private String schemaKey;
    private int transactionStatus;
    private String status;
    private boolean isException;
    private boolean isFlowContinue;
    private String errorMessage;
    private String errorCode;
    private String errorSystem;
    private long starttime;
    private LinkedHashMap<String, Object> attributes;
    private LinkedHashMap<String, String> strAttributes = null;
    private HashMap<String, HashMap<String, String>> lineItemAttributes;
    private HashMap<String, Object> workflowData;
    private OrderDTO customerOrder;
    private List<SubOrderDTO> orderLineItems;
    private List<SubOrderStageDTO> orderTasks;
    private List<WorkItemAuditDTO> workItemAudits;
    private Object workflowRequest;

    public GenericDTO() {
        this.init();
    }

    private void init() {
        this.attributes = new LinkedHashMap();
        this.strAttributes = new LinkedHashMap();
    }

    public void clearErrorInfo() {
        this.status = "0";
        this.errorCode = null;
        this.errorMessage = null;
        this.transactionStatus = 0;
    }

    public String getTraceId() {
        return this.traceId;
    }

    public String getTransactionId() {
        return this.transactionId;
    }

    public String getSchemaKey() {
        return this.schemaKey;
    }

    public int getTransactionStatus() {
        return this.transactionStatus;
    }

    public String getStatus() {
        return this.status;
    }

    public boolean isException() {
        return this.isException;
    }

    public boolean isFlowContinue() {
        return this.isFlowContinue;
    }

    public String getErrorMessage() {
        return this.errorMessage;
    }

    public String getErrorCode() {
        return this.errorCode;
    }

    public String getErrorSystem() {
        return this.errorSystem;
    }

    public long getStarttime() {
        return this.starttime;
    }

    public LinkedHashMap<String, Object> getAttributes() {
        return this.attributes;
    }

    public LinkedHashMap<String, String> getStrAttributes() {
        return this.strAttributes;
    }

    public HashMap<String, HashMap<String, String>> getLineItemAttributes() {
        return this.lineItemAttributes;
    }

    public HashMap<String, Object> getWorkflowData() {
        return this.workflowData;
    }

    public OrderDTO getCustomerOrder() {
        return this.customerOrder;
    }

    public List<SubOrderDTO> getOrderLineItems() {
        return this.orderLineItems;
    }

    public List<SubOrderStageDTO> getOrderTasks() {
        return this.orderTasks;
    }

    public List<WorkItemAuditDTO> getWorkItemAudits() {
        return this.workItemAudits;
    }

    public Object getWorkflowRequest() {
        return this.workflowRequest;
    }

    public void setTraceId(String traceId) {
        this.traceId = traceId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public void setSchemaKey(String schemaKey) {
        this.schemaKey = schemaKey;
    }

    public void setTransactionStatus(int transactionStatus) {
        this.transactionStatus = transactionStatus;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setException(boolean isException) {
        this.isException = isException;
    }

    public void setFlowContinue(boolean isFlowContinue) {
        this.isFlowContinue = isFlowContinue;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public void setErrorCode(String errorCode) {
        this.errorCode = errorCode;
    }

    public void setErrorSystem(String errorSystem) {
        this.errorSystem = errorSystem;
    }

    public void setStarttime(long starttime) {
        this.starttime = starttime;
    }

    public void setAttributes(LinkedHashMap<String, Object> attributes) {
        this.attributes = attributes;
    }

    public void setStrAttributes(LinkedHashMap<String, String> strAttributes) {
        this.strAttributes = strAttributes;
    }

    public void setLineItemAttributes(HashMap<String, HashMap<String, String>> lineItemAttributes) {
        this.lineItemAttributes = lineItemAttributes;
    }

    public void setWorkflowData(HashMap<String, Object> workflowData) {
        this.workflowData = workflowData;
    }

    public void setCustomerOrder(OrderDTO customerOrder) {
        this.customerOrder = customerOrder;
    }

    public void setOrderLineItems(List<SubOrderDTO> orderLineItems) {
        this.orderLineItems = orderLineItems;
    }

    public void setOrderTasks(List<SubOrderStageDTO> orderTasks) {
        this.orderTasks = orderTasks;
    }

    public void setWorkItemAudits(List<WorkItemAuditDTO> workItemAudits) {
        this.workItemAudits = workItemAudits;
    }

    public void setWorkflowRequest(Object workflowRequest) {
        this.workflowRequest = workflowRequest;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof GenericDTO)) {
            return false;
        }
        GenericDTO other = (GenericDTO)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getTransactionStatus() != other.getTransactionStatus()) {
            return false;
        }
        if (this.isException() != other.isException()) {
            return false;
        }
        if (this.isFlowContinue() != other.isFlowContinue()) {
            return false;
        }
        if (this.getStarttime() != other.getStarttime()) {
            return false;
        }
        String this$traceId = this.getTraceId();
        String other$traceId = other.getTraceId();
        if (this$traceId == null ? other$traceId != null : !this$traceId.equals(other$traceId)) {
            return false;
        }
        String this$transactionId = this.getTransactionId();
        String other$transactionId = other.getTransactionId();
        if (this$transactionId == null ? other$transactionId != null : !this$transactionId.equals(other$transactionId)) {
            return false;
        }
        String this$schemaKey = this.getSchemaKey();
        String other$schemaKey = other.getSchemaKey();
        if (this$schemaKey == null ? other$schemaKey != null : !this$schemaKey.equals(other$schemaKey)) {
            return false;
        }
        String this$status = this.getStatus();
        String other$status = other.getStatus();
        if (this$status == null ? other$status != null : !this$status.equals(other$status)) {
            return false;
        }
        String this$errorMessage = this.getErrorMessage();
        String other$errorMessage = other.getErrorMessage();
        if (this$errorMessage == null ? other$errorMessage != null : !this$errorMessage.equals(other$errorMessage)) {
            return false;
        }
        String this$errorCode = this.getErrorCode();
        String other$errorCode = other.getErrorCode();
        if (this$errorCode == null ? other$errorCode != null : !this$errorCode.equals(other$errorCode)) {
            return false;
        }
        String this$errorSystem = this.getErrorSystem();
        String other$errorSystem = other.getErrorSystem();
        if (this$errorSystem == null ? other$errorSystem != null : !this$errorSystem.equals(other$errorSystem)) {
            return false;
        }
        LinkedHashMap<String, Object> this$attributes = this.getAttributes();
        LinkedHashMap<String, Object> other$attributes = other.getAttributes();
        if (this$attributes == null ? other$attributes != null : !((Object)this$attributes).equals(other$attributes)) {
            return false;
        }
        LinkedHashMap<String, String> this$strAttributes = this.getStrAttributes();
        LinkedHashMap<String, String> other$strAttributes = other.getStrAttributes();
        if (this$strAttributes == null ? other$strAttributes != null : !((Object)this$strAttributes).equals(other$strAttributes)) {
            return false;
        }
        HashMap<String, HashMap<String, String>> this$lineItemAttributes = this.getLineItemAttributes();
        HashMap<String, HashMap<String, String>> other$lineItemAttributes = other.getLineItemAttributes();
        if (this$lineItemAttributes == null ? other$lineItemAttributes != null : !((Object)this$lineItemAttributes).equals(other$lineItemAttributes)) {
            return false;
        }
        HashMap<String, Object> this$workflowData = this.getWorkflowData();
        HashMap<String, Object> other$workflowData = other.getWorkflowData();
        if (this$workflowData == null ? other$workflowData != null : !((Object)this$workflowData).equals(other$workflowData)) {
            return false;
        }
        OrderDTO this$customerOrder = this.getCustomerOrder();
        OrderDTO other$customerOrder = other.getCustomerOrder();
        if (this$customerOrder == null ? other$customerOrder != null : !((Object)this$customerOrder).equals(other$customerOrder)) {
            return false;
        }
        List<SubOrderDTO> this$orderLineItems = this.getOrderLineItems();
        List<SubOrderDTO> other$orderLineItems = other.getOrderLineItems();
        if (this$orderLineItems == null ? other$orderLineItems != null : !((Object)this$orderLineItems).equals(other$orderLineItems)) {
            return false;
        }
        List<SubOrderStageDTO> this$orderTasks = this.getOrderTasks();
        List<SubOrderStageDTO> other$orderTasks = other.getOrderTasks();
        if (this$orderTasks == null ? other$orderTasks != null : !((Object)this$orderTasks).equals(other$orderTasks)) {
            return false;
        }
        List<WorkItemAuditDTO> this$workItemAudits = this.getWorkItemAudits();
        List<WorkItemAuditDTO> other$workItemAudits = other.getWorkItemAudits();
        if (this$workItemAudits == null ? other$workItemAudits != null : !((Object)this$workItemAudits).equals(other$workItemAudits)) {
            return false;
        }
        Object this$workflowRequest = this.getWorkflowRequest();
        Object other$workflowRequest = other.getWorkflowRequest();
        return !(this$workflowRequest == null ? other$workflowRequest != null : !this$workflowRequest.equals(other$workflowRequest));
    }

    protected boolean canEqual(Object other) {
        return other instanceof GenericDTO;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getTransactionStatus();
        result = result * 59 + (this.isException() ? 79 : 97);
        result = result * 59 + (this.isFlowContinue() ? 79 : 97);
        long $starttime = this.getStarttime();
        result = result * 59 + (int)($starttime >>> 32 ^ $starttime);
        String $traceId = this.getTraceId();
        result = result * 59 + ($traceId == null ? 43 : $traceId.hashCode());
        String $transactionId = this.getTransactionId();
        result = result * 59 + ($transactionId == null ? 43 : $transactionId.hashCode());
        String $schemaKey = this.getSchemaKey();
        result = result * 59 + ($schemaKey == null ? 43 : $schemaKey.hashCode());
        String $status = this.getStatus();
        result = result * 59 + ($status == null ? 43 : $status.hashCode());
        String $errorMessage = this.getErrorMessage();
        result = result * 59 + ($errorMessage == null ? 43 : $errorMessage.hashCode());
        String $errorCode = this.getErrorCode();
        result = result * 59 + ($errorCode == null ? 43 : $errorCode.hashCode());
        String $errorSystem = this.getErrorSystem();
        result = result * 59 + ($errorSystem == null ? 43 : $errorSystem.hashCode());
        LinkedHashMap<String, Object> $attributes = this.getAttributes();
        result = result * 59 + ($attributes == null ? 43 : ((Object)$attributes).hashCode());
        LinkedHashMap<String, String> $strAttributes = this.getStrAttributes();
        result = result * 59 + ($strAttributes == null ? 43 : ((Object)$strAttributes).hashCode());
        HashMap<String, HashMap<String, String>> $lineItemAttributes = this.getLineItemAttributes();
        result = result * 59 + ($lineItemAttributes == null ? 43 : ((Object)$lineItemAttributes).hashCode());
        HashMap<String, Object> $workflowData = this.getWorkflowData();
        result = result * 59 + ($workflowData == null ? 43 : ((Object)$workflowData).hashCode());
        OrderDTO $customerOrder = this.getCustomerOrder();
        result = result * 59 + ($customerOrder == null ? 43 : ((Object)$customerOrder).hashCode());
        List<SubOrderDTO> $orderLineItems = this.getOrderLineItems();
        result = result * 59 + ($orderLineItems == null ? 43 : ((Object)$orderLineItems).hashCode());
        List<SubOrderStageDTO> $orderTasks = this.getOrderTasks();
        result = result * 59 + ($orderTasks == null ? 43 : ((Object)$orderTasks).hashCode());
        List<WorkItemAuditDTO> $workItemAudits = this.getWorkItemAudits();
        result = result * 59 + ($workItemAudits == null ? 43 : ((Object)$workItemAudits).hashCode());
        Object $workflowRequest = this.getWorkflowRequest();
        result = result * 59 + ($workflowRequest == null ? 43 : $workflowRequest.hashCode());
        return result;
    }

    public String toString() {
        return "GenericDTO(traceId=" + this.getTraceId() + ", transactionId=" + this.getTransactionId() + ", schemaKey=" + this.getSchemaKey() + ", transactionStatus=" + this.getTransactionStatus() + ", status=" + this.getStatus() + ", isException=" + this.isException() + ", isFlowContinue=" + this.isFlowContinue() + ", errorMessage=" + this.getErrorMessage() + ", errorCode=" + this.getErrorCode() + ", errorSystem=" + this.getErrorSystem() + ", starttime=" + this.getStarttime() + ", attributes=" + this.getAttributes() + ", strAttributes=" + this.getStrAttributes() + ", lineItemAttributes=" + this.getLineItemAttributes() + ", workflowData=" + this.getWorkflowData() + ", customerOrder=" + this.getCustomerOrder() + ", orderLineItems=" + this.getOrderLineItems() + ", orderTasks=" + this.getOrderTasks() + ", workItemAudits=" + this.getWorkItemAudits() + ", workflowRequest=" + this.getWorkflowRequest() + ")";
    }
}

