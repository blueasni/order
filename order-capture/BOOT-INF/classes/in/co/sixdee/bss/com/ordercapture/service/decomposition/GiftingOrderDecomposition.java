package in.co.sixdee.bss.com.ordercapture.service.decomposition;

import com.fasterxml.jackson.databind.ObjectMapper;
import in.co.sixdee.bss.com.ordercapture.config.util.SequenceGenerator;
import in.co.sixdee.bss.com.ordercapture.model.OrderEntitiesHolder;
import in.co.sixdee.bss.com.ordercapture.persistence.primary.domain.OrderEntity;
import in.co.sixdee.bss.com.ordercapture.persistence.primary.domain.SubOrder;
import in.co.sixdee.bss.common.cache.CacheTableDataDTO;
import in.co.sixdee.bss.common.cache.GetDataFromCache;
import in.co.sixdee.bss.om.model.dto.OrderFlowContext;
import in.co.sixdee.bss.om.model.dto.order.OrderItem;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Set;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;

@Service("giftingOrderDecomposition")
public class GiftingOrderDecomposition extends AbstractDecomposition {
   private static final Logger log = LogManager.getLogger(GiftingOrderDecomposition.class);

   public GiftingOrderDecomposition(GetDataFromCache cache, ObjectMapper objectMapper, OrderAttributesProcessor orderAttributesProcessor) {
      super(cache, objectMapper, orderAttributesProcessor);
   }

   @Override
   protected void createSubOrders(OrderEntity orderEntity, OrderFlowContext orderFlowContext, OrderEntitiesHolder orderEntitiesHolder) {
      int i = 0;
      Set<String> beneficiary = null;
      ArrayList<CacheTableDataDTO> stageConfigs = this.cache
         .getCacheDetailsFromDBMapAryList("COM_ORDER_STAGE_CONFIG", orderFlowContext.getOrder().getOrderType());
      orderFlowContext.getAttributes().put("groupIteration", String.valueOf(i));

      for (OrderItem orderItem : orderFlowContext.getOrder().getOrderItem()) {
         SubOrder subOrder = new SubOrder();
         long subOrderId = SequenceGenerator.getSequencerInstance().nextId();
         orderFlowContext.getAttributes().put("subOrderId", String.valueOf(subOrderId));
         orderItem.setSubOrderId(String.valueOf(subOrderId));
         subOrder.setOrderId(orderEntity.getOrderId());
         subOrder.setId(subOrderId);
         subOrder.setServiceId(orderItem.getService().getId());
         subOrder.setChargingPattern(Integer.valueOf(this.setchargingPatternFromEnrichmentResults(orderFlowContext)));
         this.setSubOrderStatus(subOrder, orderFlowContext.isEnrichmentError(), orderFlowContext.getEnrichmentFailureReason());
         subOrder.setCreatedBy(orderEntity.getCreatedBy());
         this.createOrderStages(subOrder, orderEntitiesHolder, orderFlowContext, stageConfigs);
         orderEntitiesHolder.getSubOrders().add(subOrder);
         orderFlowContext.getAttributes().put("currentIteration", String.valueOf(i));
         this.orderAttributesProcessor.createGiftingOrderAttributes(orderFlowContext, orderEntitiesHolder, "2", orderItem);
      }

      orderFlowContext.getAttributes().remove("currentIteration");
      orderFlowContext.getAttributes().remove("groupIteration");
   }

   private String setchargingPatternFromEnrichmentResults(OrderFlowContext orderFlowContext) {
      String chargingPattern = "";
      if (orderFlowContext.getEnrichmentResults() != null) {
         LinkedHashMap<String, Object> enrichmentResults = orderFlowContext.getEnrichmentResults();
         if (enrichmentResults.containsKey("serviceInfo")) {
            LinkedHashMap serviceInfo = (LinkedHashMap)this.objectMapper.convertValue(enrichmentResults.get("serviceInfo"), LinkedHashMap.class);
            if (ObjectUtils.isNotEmpty(serviceInfo.get("chargingPattern"))) {
               chargingPattern = serviceInfo.get("chargingPattern").toString();
            }
         }
      }

      return chargingPattern;
   }
}
