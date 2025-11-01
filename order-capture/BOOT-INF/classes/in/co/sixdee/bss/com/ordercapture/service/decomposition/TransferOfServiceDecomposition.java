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
import in.co.sixdee.bss.om.model.dto.order.Cart;
import java.util.ArrayList;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

@Service("transferOfServiceDecomposition")
@Scope("prototype")
public class TransferOfServiceDecomposition extends AbstractDecomposition {
   private static final Logger log = LogManager.getLogger(TransferOfServiceDecomposition.class);

   public TransferOfServiceDecomposition(GetDataFromCache cache, ObjectMapper objectMapper, OrderAttributesProcessor orderAttributesProcessor) {
      super(cache, objectMapper, orderAttributesProcessor);
   }

   @Override
   public OrderEntitiesHolder decompose(OrderFlowContext orderFlowContext, OrderEntity orderEntity) {
      OrderEntitiesHolder orderEntitiesHolder = super.decompose(orderFlowContext, orderEntity);
      this.createChangePlanOrder(orderFlowContext, orderEntity, orderEntitiesHolder);
      return orderEntitiesHolder;
   }

   @Override
   protected void createSubOrders(OrderEntity orderEntity, OrderFlowContext orderFlowContext, OrderEntitiesHolder orderEntitiesHolder) {
      ArrayList<CacheTableDataDTO> stageConfigs = this.cache
         .getCacheDetailsFromDBMapAryList("COM_ORDER_STAGE_CONFIG", orderFlowContext.getOrder().getOrderType());
      SubOrder subOrder = new SubOrder();
      subOrder.setOrderId(orderEntity.getOrderId());
      long subOrderId = SequenceGenerator.getSequencerInstance().nextId();
      subOrder.setId(subOrderId);
      orderFlowContext.getAttributes().put("subOrderId", String.valueOf(subOrderId));
      this.setSubOrderStatus(subOrder, orderFlowContext.isEnrichmentError(), orderFlowContext.getEnrichmentFailureReason());
      subOrder.setServiceId(orderEntity.getServiceId());
      subOrder.setCreatedBy(orderEntity.getCreatedBy());
      this.setConnectionType(orderFlowContext, subOrder);
      this.createOrderStages(subOrder, orderEntitiesHolder, orderFlowContext, stageConfigs);
      orderEntitiesHolder.getSubOrders().add(subOrder);
      this.orderAttributesProcessor.createOrderAttributes(orderFlowContext, orderEntitiesHolder, "2");
   }

   protected void createChangePlanOrder(OrderFlowContext orderFlowContext, OrderEntity orderEntity, OrderEntitiesHolder orderEntitiesHolder) {
      if (ObjectUtils.isNotEmpty(orderFlowContext.getOrder().getServiceManagement().getSubscriptions())) {
         ArrayList<CacheTableDataDTO> stageConfigs = this.cache.getCacheDetailsFromDBMapAryList("COM_ORDER_STAGE_CONFIG", "ChangeSubscription");
         String changePlanOrderId = (String)orderFlowContext.getAttributes().get("changePlanOrderId");
         SubOrder subOrder = new SubOrder();
         subOrder.setOrderId(Long.valueOf(changePlanOrderId));
         long subOrderId = SequenceGenerator.getSequencerInstance().nextId();
         subOrder.setId(subOrderId);
         orderFlowContext.getAttributes().put("changePlanSubOrderId", String.valueOf(subOrderId));
         this.setSubOrderStatus(subOrder, orderFlowContext.isEnrichmentError(), orderFlowContext.getEnrichmentFailureReason());
         subOrder.setServiceId(orderEntity.getServiceId());
         subOrder.setCreatedBy(orderEntity.getCreatedBy());
         this.setConnectionType(orderFlowContext, subOrder);
         this.createOrderStages(subOrder, orderEntitiesHolder, orderFlowContext, stageConfigs);
         orderEntitiesHolder.getSubOrders().add(subOrder);
         Cart newCart = new Cart();
         newCart.setSubscriptions(orderFlowContext.getOrder().getServiceManagement().getSubscriptions());
         orderFlowContext.getOrder().getServiceManagement().setNewCart(newCart);
         this.orderAttributesProcessor
            .createTOSChangePlanOrderAttributes(orderFlowContext, orderEntitiesHolder, "2", "ChangeSubscription", changePlanOrderId, String.valueOf(subOrderId));
         orderFlowContext.getOrder().getServiceManagement().setNewCart(null);
      }
   }

   private void setConnectionType(OrderFlowContext orderFlowContext, SubOrder subOrder) {
      try {
         if (ObjectUtils.isNotEmpty(orderFlowContext.getEnrichmentResults())
            && ObjectUtils.isNotEmpty(orderFlowContext.getEnrichmentResults().get("serviceInfo"))) {
            JsonNode serviceInfo = this.objectMapper.readTree(this.objectMapper.writeValueAsString(orderFlowContext.getEnrichmentResults().get("serviceInfo")));
            if (serviceInfo.has("chargingPattern")) {
               subOrder.setChargingPattern(Integer.valueOf(serviceInfo.get("chargingPattern").textValue()));
            }
         }
      } catch (Exception var4) {
         log.error("Exception occurred in while updating ConnectionType", var4);
      }
   }
}
