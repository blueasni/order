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
import in.co.sixdee.bss.om.model.dto.enrichment.ServiceInfo;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;

@Service("genericDecomposition")
public class GenericDecomposition extends AbstractDecomposition {
   private static final Logger log = LogManager.getLogger(GenericDecomposition.class);

   public GenericDecomposition(GetDataFromCache cache, ObjectMapper objectMapper, OrderAttributesProcessor orderAttributesProcessor) {
      super(cache, objectMapper, orderAttributesProcessor);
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
      this.setConnectionType(orderFlowContext, subOrder);
      this.setSubOrderStatus(subOrder, orderFlowContext.isEnrichmentError(), orderFlowContext.getEnrichmentFailureReason());
      subOrder.setServiceId(orderEntity.getServiceId());
      subOrder.setCreatedBy(orderEntity.getCreatedBy());
      this.createOrderStages(subOrder, orderEntitiesHolder, orderFlowContext, stageConfigs);
      orderEntitiesHolder.getSubOrders().add(subOrder);
      this.orderAttributesProcessor.createOrderAttributes(orderFlowContext, orderEntitiesHolder, "2");
   }

   private void setConnectionType(OrderFlowContext orderFlowContext, SubOrder subOrder) {
      try {
         if (StringUtils.equalsAnyIgnoreCase("ConnectionMigration", new CharSequence[]{orderFlowContext.getOrder().getOrderType()})) {
            if (ObjectUtils.isNotEmpty(orderFlowContext.getOrder().getServiceManagement())
               && ObjectUtils.isNotEmpty(orderFlowContext.getOrder().getServiceManagement().getDestinationConnectionType())) {
               subOrder.setChargingPattern(Integer.valueOf(orderFlowContext.getOrder().getServiceManagement().getDestinationConnectionType()));
            }
         } else if (StringUtils.equalsAnyIgnoreCase("TerminateService", new CharSequence[]{orderFlowContext.getOrder().getOrderType()})) {
            String networkType = null;
            if (orderFlowContext.getEnrichmentResults() != null) {
               LinkedHashMap<String, Object> enrichmentResults = orderFlowContext.getEnrichmentResults();
               if (enrichmentResults.containsKey("serviceInfo")) {
                  ServiceInfo serviceInfo = (ServiceInfo)this.objectMapper
                     .convertValue(orderFlowContext.getEnrichmentResults().get("serviceInfo"), ServiceInfo.class);
                  if (ObjectUtils.isNotEmpty(serviceInfo.getNetworkServiceId())) {
                     networkType = serviceInfo.getNetworkServiceId();
                     if (StringUtils.equalsAnyIgnoreCase("1", new CharSequence[]{networkType})) {
                        subOrder.setChargingPattern(2);
                     }
                  }
               }
            }
         } else if (ObjectUtils.isNotEmpty(orderFlowContext.getEnrichmentResults())
            && ObjectUtils.isNotEmpty(orderFlowContext.getEnrichmentResults().get("serviceInfo"))) {
            JsonNode serviceInfo = this.objectMapper.readTree(this.objectMapper.writeValueAsString(orderFlowContext.getEnrichmentResults().get("serviceInfo")));
            if (serviceInfo.has("chargingPattern")) {
               subOrder.setChargingPattern(Integer.valueOf(serviceInfo.get("chargingPattern").textValue()));
            }
         }
      } catch (Exception var6) {
         log.error("Exception occurred in while updating ConnectionType", var6);
      }
   }
}
