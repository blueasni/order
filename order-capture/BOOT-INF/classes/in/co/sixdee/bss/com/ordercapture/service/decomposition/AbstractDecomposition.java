package in.co.sixdee.bss.com.ordercapture.service.decomposition;

import com.fasterxml.jackson.databind.ObjectMapper;
import in.co.sixdee.bss.com.ordercapture.config.util.SequenceGenerator;
import in.co.sixdee.bss.com.ordercapture.model.OrderEntitiesHolder;
import in.co.sixdee.bss.com.ordercapture.persistence.primary.domain.OrderEntity;
import in.co.sixdee.bss.com.ordercapture.persistence.primary.domain.OrderPayloadDetails;
import in.co.sixdee.bss.com.ordercapture.persistence.primary.domain.OrderStage;
import in.co.sixdee.bss.com.ordercapture.persistence.primary.domain.SubOrder;
import in.co.sixdee.bss.common.cache.CacheTableDataDTO;
import in.co.sixdee.bss.common.cache.GetDataFromCache;
import in.co.sixdee.bss.om.model.dto.OrderFlowContext;
import in.co.sixdee.bss.om.model.dto.order.OrderItem;
import in.co.sixdee.bss.om.model.dto.order.ProductOrderItemStateType;
import in.co.sixdee.bss.om.model.dto.order.RelatedParty;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import org.apache.commons.lang3.BooleanUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.MDC;

public abstract class AbstractDecomposition implements OrderDecomposition {
   protected final GetDataFromCache cache;
   protected final ObjectMapper objectMapper;
   protected final OrderAttributesProcessor orderAttributesProcessor;

   @Override
   public OrderEntitiesHolder decompose(OrderFlowContext orderFlowContext, OrderEntity orderEntity) {
      OrderEntitiesHolder orderEntitiesHolder = new OrderEntitiesHolder();
      this.orderAttributesProcessor.createOrderAttributes(orderFlowContext, orderEntitiesHolder, "1");
      this.createSubOrders(orderEntity, orderFlowContext, orderEntitiesHolder);
      return orderEntitiesHolder;
   }

   protected String getCreatedBy(List<RelatedParty> relatedParties) {
      String createdBy = "Admin";
      if (StringUtils.isNotEmpty(MDC.get("username"))) {
         createdBy = MDC.get("username");
      } else if (relatedParties != null) {
         RelatedParty seller = relatedParties.stream().filter(relatedParty -> "Seller".equalsIgnoreCase(relatedParty.getRole())).findFirst().orElse(null);
         if (seller != null) {
            createdBy = seller.getName();
         }
      }

      return createdBy;
   }

   protected void createSubOrders(OrderEntity orderEntity, OrderFlowContext orderFlowContext, OrderEntitiesHolder orderEntitiesHolder) {
      ArrayList<CacheTableDataDTO> stageConfigs = this.cache
         .getCacheDetailsFromDBMapAryList("COM_ORDER_STAGE_CONFIG", orderFlowContext.getOrder().getOrderType());
      List<OrderItem> orderItems = orderFlowContext.getOrder().getOrderItem();
      int i = 0;

      for (OrderItem orderItem : orderItems) {
         SubOrder subOrder = new SubOrder();
         long subOrderId = SequenceGenerator.getSequencerInstance().nextId();
         orderFlowContext.getAttributes().put("subOrderId", String.valueOf(subOrderId));
         subOrder.setOrderId(Long.parseLong(orderFlowContext.getOrder().getOrderId()));
         subOrder.setId(subOrderId);
         orderFlowContext.getAttributes().put("subOrderId", String.valueOf(subOrderId));
         subOrder.setState(ProductOrderItemStateType.ACKNOWLEDGED.name());
         subOrder.setCreatedBy(orderEntity.getCreatedBy());
         this.createOrderStages(subOrder, orderEntitiesHolder, orderFlowContext, stageConfigs);
         orderEntitiesHolder.getSubOrders().add(subOrder);
         orderFlowContext.getAttributes().put("currentIteration", String.valueOf(i));
         this.orderAttributesProcessor.createOrderAttributes(orderFlowContext, orderEntitiesHolder, "2");
         i++;
      }
   }

   protected void createOrderStages(
      SubOrder subOrder, OrderEntitiesHolder orderEntitiesHolder, OrderFlowContext orderFlowContext, List<CacheTableDataDTO> stageConfigs
   ) {
      if (stageConfigs != null) {
         for (CacheTableDataDTO stageConfig : stageConfigs) {
            if (!BooleanUtils.toBoolean((String)stageConfig.getNgTableData().get("IS_DYNAMIC"))) {
               if ("ORDER_VALIDATION".equalsIgnoreCase((String)stageConfig.getNgTableData().get("STAGE_ID")) && orderFlowContext.isOrderEnriched()) {
                  OrderStage enrichmentStage = this.createEnrichmentStage(
                     subOrder, stageConfig, orderFlowContext.isEnrichmentError(), orderFlowContext.getEnrichmentFailureReason()
                  );
                  enrichmentStage.setCreatedBy(subOrder.getCreatedBy());
                  orderEntitiesHolder.getOrderStages().add(enrichmentStage);
               } else {
                  OrderStage stage = this.createStageInfo(subOrder, stageConfig);
                  orderEntitiesHolder.getOrderStages().add(stage);
               }
            }
         }
      }
   }

   private OrderStage createStageInfo(SubOrder subOrder, CacheTableDataDTO stageConfig) {
      OrderStage stage = new OrderStage();
      stage.setId(in.co.sixdee.bss.common.util.SequenceGenerator.getSequencerInstance().nextId());
      stage.setSubOrderId(subOrder.getId());
      stage.setOrderId(subOrder.getOrderId());
      stage.setSystem((String)stageConfig.getNgTableData().get("THIRD_PARTY_SYSTEM"));
      stage.setExecutionOrder(Integer.valueOf((String)stageConfig.getNgTableData().get("EXECUTION_ORDER")));
      stage.setState(StringUtils.trim((String)stageConfig.getNgTableData().get("DEFAULT_STATUS")));
      stage.setDescription(StringUtils.trim((String)stageConfig.getNgTableData().get("STAGE_DESCRIPTION")));
      stage.setStageCode(StringUtils.trim((String)stageConfig.getNgTableData().get("STAGE_ID")));
      stage.setName(StringUtils.trim((String)stageConfig.getNgTableData().get("STAGE_NAME")));
      stage.setCreatedBy(subOrder.getCreatedBy());
      return stage;
   }

   protected OrderStage createEnrichmentStage(SubOrder subOrder, CacheTableDataDTO stageConfig, boolean isEnrichmentFailed, String enrichmentError) {
      OrderStage stage = new OrderStage();
      stage.setId(in.co.sixdee.bss.common.util.SequenceGenerator.getSequencerInstance().nextId());
      stage.setSubOrderId(subOrder.getId());
      stage.setOrderId(subOrder.getOrderId());
      stage.setSystem((String)stageConfig.getNgTableData().get("THIRD_PARTY_SYSTEM"));
      stage.setExecutionOrder(Integer.valueOf((String)stageConfig.getNgTableData().get("EXECUTION_ORDER")));
      if (isEnrichmentFailed) {
         stage.setState("Failed");
         stage.setStateReason(enrichmentError);
      } else {
         stage.setState("Completed");
         stage.setCompletionDate(new Date());
      }

      stage.setDescription(StringUtils.trim((String)stageConfig.getNgTableData().get("STAGE_DESCRIPTION")));
      stage.setName(StringUtils.trim((String)stageConfig.getNgTableData().get("STAGE_NAME")));
      stage.setStageCode(StringUtils.trim((String)stageConfig.getNgTableData().get("STAGE_ID")));
      return stage;
   }

   protected void createOrderPayloadDetails(OrderEntity orderEntity, OrderFlowContext orderFlowContext, OrderEntitiesHolder orderEntitiesHolder) {
      OrderPayloadDetails orderPayloadDetails = new OrderPayloadDetails();
      orderPayloadDetails.setId(in.co.sixdee.bss.common.util.SequenceGenerator.getSequencerInstance().nextId());
      orderPayloadDetails.setCorrelationId(Long.parseLong(orderFlowContext.getOrder().getOrderId()));
      orderPayloadDetails.setPayload((String)orderFlowContext.getAttributes().get("workflowRequest"));
      orderPayloadDetails.setCreatedBy(orderEntity.getCreatedBy());
      orderEntitiesHolder.getOrderPayloadDetails().add(orderPayloadDetails);
   }

   protected void setOrderStatus(OrderEntity orderEntity, OrderFlowContext orderFlowContext) {
      if (orderFlowContext.isEnrichmentError()) {
         orderEntity.setState(ProductOrderItemStateType.REJECTED.name());
         orderEntity.setStateReason(
            orderFlowContext.getEnrichmentFailureReason() != null ? orderFlowContext.getEnrichmentFailureReason() : "Failed to enrich the order"
         );
      } else {
         orderEntity.setState(ProductOrderItemStateType.ACKNOWLEDGED.name());
      }
   }

   protected void setSubOrderStatus(SubOrder subOrder, boolean isEnrichmentError, String failureReason) {
      if (isEnrichmentError) {
         subOrder.setState(ProductOrderItemStateType.REJECTED.name());
         subOrder.setStateReason(failureReason != null ? failureReason : "Failed to enrich the order");
      } else {
         subOrder.setState(ProductOrderItemStateType.ACKNOWLEDGED.name());
      }
   }

   protected void setOrderAttributesFromEnrichmentData(OrderEntity orderEntity, OrderFlowContext orderFlowContext) {
      if (orderFlowContext.getEnrichmentResults() != null) {
         LinkedHashMap<String, Object> enrichmentResults = orderFlowContext.getEnrichmentResults();
         if (enrichmentResults.containsKey("serviceInfo")) {
            LinkedHashMap serviceInfo = (LinkedHashMap)this.objectMapper.convertValue(enrichmentResults.get("serviceInfo"), LinkedHashMap.class);
            if (StringUtils.isEmpty(orderEntity.getServiceId()) && ObjectUtils.isNotEmpty(serviceInfo.get("serviceId"))) {
               orderEntity.setServiceId(serviceInfo.get("serviceId").toString());
            }

            if (StringUtils.isEmpty(orderEntity.getBillingAccountId()) && ObjectUtils.isNotEmpty(serviceInfo.get("accountId"))) {
               orderEntity.setBillingAccountId(serviceInfo.get("accountId").toString());
            }

            if (StringUtils.isEmpty(orderEntity.getCustomerId()) && ObjectUtils.isNotEmpty(serviceInfo.get("profileId"))) {
               orderEntity.setCustomerId(serviceInfo.get("profileId").toString());
            }
         }

         if (enrichmentResults.containsKey("accountInfo")) {
            LinkedHashMap accountInfo = (LinkedHashMap)this.objectMapper.convertValue(enrichmentResults.get("accountInfo"), LinkedHashMap.class);
            if (StringUtils.isEmpty(orderEntity.getBillingAccountId()) && ObjectUtils.isNotEmpty(accountInfo.get("accountId"))) {
               orderEntity.setBillingAccountId(accountInfo.get("accountId").toString());
            }
         }

         if (enrichmentResults.containsKey("profileInfo")) {
            LinkedHashMap profileInfo = (LinkedHashMap)this.objectMapper.convertValue(enrichmentResults.get("profileInfo"), LinkedHashMap.class);
            if (StringUtils.isEmpty(orderEntity.getCustomerId()) && ObjectUtils.isNotEmpty(profileInfo.get("profileId"))) {
               orderEntity.setCustomerId(profileInfo.get("profileId").toString());
            }

            if (StringUtils.isEmpty(orderEntity.getCustomerName()) && ObjectUtils.isNotEmpty(profileInfo.get("customerName"))) {
               orderEntity.setCustomerName(profileInfo.get("customerName").toString());
            } else if (StringUtils.isEmpty(orderEntity.getCustomerName()) && ObjectUtils.isNotEmpty(profileInfo.get("firstName"))) {
               orderEntity.setCustomerName(
                  profileInfo.get("firstName").toString()
                     + (ObjectUtils.isNotEmpty(profileInfo.get("lastName")) ? " " + profileInfo.get("lastName").toString() : "")
               );
            }
         }
      }
   }

   public AbstractDecomposition(final GetDataFromCache cache, final ObjectMapper objectMapper, final OrderAttributesProcessor orderAttributesProcessor) {
      this.cache = cache;
      this.objectMapper = objectMapper;
      this.orderAttributesProcessor = orderAttributesProcessor;
   }
}
