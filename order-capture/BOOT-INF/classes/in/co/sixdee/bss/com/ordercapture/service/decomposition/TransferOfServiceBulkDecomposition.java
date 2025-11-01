package in.co.sixdee.bss.com.ordercapture.service.decomposition;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import in.co.sixdee.bss.com.ordercapture.config.util.SequenceGenerator;
import in.co.sixdee.bss.com.ordercapture.model.OrderEntitiesHolder;
import in.co.sixdee.bss.com.ordercapture.persistence.primary.domain.OrderEntity;
import in.co.sixdee.bss.com.ordercapture.persistence.primary.domain.SubOrder;
import in.co.sixdee.bss.common.cache.CacheTableDataDTO;
import in.co.sixdee.bss.common.cache.GetDataFromCache;
import in.co.sixdee.bss.om.model.dto.OrderFlowContext;
import in.co.sixdee.bss.om.model.dto.order.Deposit;
import in.co.sixdee.bss.om.model.dto.order.ServiceGroups;
import in.co.sixdee.bss.om.model.dto.order.Subscription;
import java.util.ArrayList;
import java.util.HashSet;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.slf4j.MDC;
import org.springframework.stereotype.Service;

@Service
public class TransferOfServiceBulkDecomposition extends AbstractDecomposition {
   private static final Logger log = LogManager.getLogger(TransferOfServiceBulkDecomposition.class);

   public TransferOfServiceBulkDecomposition(GetDataFromCache cache, ObjectMapper objectMapper, OrderAttributesProcessor orderAttributesProcessor) {
      super(cache, objectMapper, orderAttributesProcessor);
   }

   @Override
   protected void createSubOrders(OrderEntity orderEntity, OrderFlowContext orderFlowContext, OrderEntitiesHolder orderEntitiesHolder) {
      int i = 0;
      ArrayList<CacheTableDataDTO> stageConfigs = this.cache
         .getCacheDetailsFromDBMapAryList("COM_ORDER_STAGE_CONFIG", orderFlowContext.getOrder().getOrderType());
      String connectionType = this.getConnectionType(orderFlowContext);

      for (ServiceGroups group : orderFlowContext.getOrder().getServiceManagement().getServiceGroups()) {
         group.setId(i + "");
         orderFlowContext.getAttributes().put("groupIteration", String.valueOf(i));
         int j = 0;

         for (in.co.sixdee.bss.om.model.dto.order.Service service : group.getServices()) {
            SubOrder subOrder = new SubOrder();
            long subOrderId = SequenceGenerator.getSequencerInstance().nextId();
            orderFlowContext.getAttributes().put("subOrderId", String.valueOf(subOrderId));
            service.setGroupId(i + "");
            service.setSubOrderId(String.valueOf(subOrderId));
            subOrder.setOrderId(orderEntity.getOrderId());
            subOrder.setId(subOrderId);
            subOrder.setServiceId(service.getServiceId());
            this.setSubOrderStatus(subOrder, orderFlowContext.isEnrichmentError(), orderFlowContext.getEnrichmentFailureReason());
            subOrder.setCreatedBy(orderEntity.getCreatedBy());
            this.createOrderStages(subOrder, orderEntitiesHolder, orderFlowContext, stageConfigs);
            orderEntitiesHolder.getSubOrders().add(subOrder);
            this.setServiceDepositAmtAndCreditLimit(service, orderFlowContext);
            String subscription = this.setGroupSubscriptionsForEachService(group, service, orderFlowContext);
            orderFlowContext.getAttributes().put("requestTimeStamp", MDC.get("timestamp"));
            orderFlowContext.getAttributes().put("currentIteration", String.valueOf(j));
            this.orderAttributesProcessor.createOnboardingOrderAttributes(orderFlowContext, orderEntitiesHolder, "2", subscription);
            j++;
         }

         i++;
      }

      orderFlowContext.getAttributes().remove("currentIteration");
      orderFlowContext.getAttributes().remove("groupIteration");
   }

   private String setGroupSubscriptionsForEachService(
      ServiceGroups group, in.co.sixdee.bss.om.model.dto.order.Service service, OrderFlowContext orderFlowContext
   ) {
      HashSet<Subscription> subscriptions = new HashSet<>();
      String subscription = "";
      if (ObjectUtils.isNotEmpty(group.getSubscriptions())) {
         subscriptions.addAll(group.getSubscriptions());
         if (ObjectUtils.isNotEmpty(service.getSubscriptions())) {
            subscriptions.addAll(service.getSubscriptions());
         }
      } else if (ObjectUtils.isNotEmpty(service.getSubscriptions())) {
         subscriptions.addAll(service.getSubscriptions());
      }

      if (!subscriptions.isEmpty()) {
         try {
            subscription = this.objectMapper.writeValueAsString(subscriptions);
         } catch (Exception var7) {
            log.error("Exception occurred while serializing subscriptions", var7);
         }
      }

      return subscription;
   }

   private void setServiceDepositAmtAndCreditLimit(in.co.sixdee.bss.om.model.dto.order.Service service, OrderFlowContext orderFlowContext) {
      if (ObjectUtils.isNotEmpty(service.getDeposit())
         && ObjectUtils.isNotEmpty(service.getDeposit().get(0))
         && ObjectUtils.isNotEmpty(((Deposit)service.getDeposit().get(0)).getDepositAmount())) {
         orderFlowContext.getAttributes().put("serviceDepositAmt", ((Deposit)service.getDeposit().get(0)).getDepositAmount());
      }

      if (ObjectUtils.isNotEmpty(service.getCreditLimit())) {
         orderFlowContext.getAttributes().put("serviceCreditLimit", service.getCreditLimit());
      }
   }

   private String getConnectionType(OrderFlowContext orderFlowContext) {
      String connectionType = null;

      try {
         if (ObjectUtils.isNotEmpty(orderFlowContext.getEnrichmentResults())
            && ObjectUtils.isNotEmpty(orderFlowContext.getEnrichmentResults().get("serviceInfo"))) {
            JsonNode serviceInfo = this.objectMapper.readTree(this.objectMapper.writeValueAsString(orderFlowContext.getEnrichmentResults().get("serviceInfo")));
            if (serviceInfo.has("chargingPattern")) {
               connectionType = serviceInfo.get("chargingPattern").textValue();
            }
         }
      } catch (Exception var4) {
         log.error("Exception occurred in while updating ConnectionType", var4);
      }

      return connectionType;
   }
}
