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
import in.co.sixdee.bss.om.model.dto.order.ServiceIds;
import java.util.ArrayList;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;

@Service("fourGBIOrderDecomposition")
public class FourGBIOrderDecomposition extends AbstractDecomposition {
   private static final Logger log = LogManager.getLogger(FourGBIOrderDecomposition.class);

   public FourGBIOrderDecomposition(GetDataFromCache cache, ObjectMapper objectMapper, OrderAttributesProcessor orderAttributesProcessor) {
      super(cache, objectMapper, orderAttributesProcessor);
   }

   @Override
   protected void createSubOrders(OrderEntity orderEntity, OrderFlowContext orderFlowContext, OrderEntitiesHolder orderEntitiesHolder) {
      int i = 0;
      ArrayList<CacheTableDataDTO> stageConfigs = this.cache
         .getCacheDetailsFromDBMapAryList("COM_ORDER_STAGE_CONFIG", orderFlowContext.getOrder().getOrderType());
      String connectionType = this.getConnectionType(orderFlowContext);

      for (ServiceIds service : orderFlowContext.getOrder().getServiceManagement().getServiceIds()) {
         SubOrder subOrder = new SubOrder();
         long subOrderId = SequenceGenerator.getSequencerInstance().nextId();
         orderFlowContext.getAttributes().put("subOrderId", String.valueOf(subOrderId));
         service.setSubOrderId(String.valueOf(subOrderId));
         subOrder.setOrderId(orderEntity.getOrderId());
         subOrder.setId(subOrderId);
         subOrder.setServiceId(orderEntity.getServiceId());
         subOrder.setChargingPattern(Integer.valueOf(connectionType));
         this.setSubOrderStatus(subOrder, orderFlowContext.isEnrichmentError(), orderFlowContext.getEnrichmentFailureReason());
         subOrder.setCreatedBy(orderEntity.getCreatedBy());
         this.createOrderStages(subOrder, orderEntitiesHolder, orderFlowContext, stageConfigs);
         orderEntitiesHolder.getSubOrders().add(subOrder);
         orderFlowContext.getAttributes().put("currentIteration", String.valueOf(i));
         this.orderAttributesProcessor.createOrderAttributes(orderFlowContext, orderEntitiesHolder, "2");
      }

      orderFlowContext.getAttributes().remove("currentIteration");
      orderFlowContext.getAttributes().remove("groupIteration");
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
