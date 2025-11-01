package in.co.sixdee.bss.com.ordercapture.service.decomposition;

import com.fasterxml.jackson.databind.ObjectMapper;
import in.co.sixdee.bss.com.ordercapture.config.util.SequenceGenerator;
import in.co.sixdee.bss.com.ordercapture.model.OrderEntitiesHolder;
import in.co.sixdee.bss.com.ordercapture.persistence.primary.domain.OrderEntity;
import in.co.sixdee.bss.com.ordercapture.persistence.primary.domain.SubOrder;
import in.co.sixdee.bss.common.cache.CacheTableDataDTO;
import in.co.sixdee.bss.common.cache.GetDataFromCache;
import in.co.sixdee.bss.om.model.dto.OrderFlowContext;
import in.co.sixdee.bss.om.model.dto.order.ServiceGroups;
import in.co.sixdee.bss.om.model.dto.order.Subscription;
import java.util.ArrayList;
import java.util.HashSet;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;

@Service("onboardingOrderDecomposition")
public class OnboardingOrderDecomposition extends AbstractDecomposition {
   private static final Logger log = LogManager.getLogger(OnboardingOrderDecomposition.class);

   public OnboardingOrderDecomposition(GetDataFromCache cache, ObjectMapper objectMapper, OrderAttributesProcessor orderAttributesProcessor) {
      super(cache, objectMapper, orderAttributesProcessor);
   }

   @Override
   protected void createSubOrders(OrderEntity orderEntity, OrderFlowContext orderFlowContext, OrderEntitiesHolder orderEntitiesHolder) {
      int i = 0;
      ArrayList<CacheTableDataDTO> stageConfigs = this.cache
         .getCacheDetailsFromDBMapAryList("COM_ORDER_STAGE_CONFIG", orderFlowContext.getOrder().getOrderType());

      for (ServiceGroups group : orderFlowContext.getOrder().getProfile().getAccount().getServiceGroups()) {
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
            subOrder.setChargingPattern(Integer.valueOf(service.getChargingPattern()));
            this.setSubOrderStatus(subOrder, orderFlowContext.isEnrichmentError(), orderFlowContext.getEnrichmentFailureReason());
            subOrder.setCreatedBy(orderEntity.getCreatedBy());
            this.createOrderStages(subOrder, orderEntitiesHolder, orderFlowContext, stageConfigs);
            orderEntitiesHolder.getSubOrders().add(subOrder);
            String subscription = this.setGroupSubscriptionsForEachService(group, service, orderFlowContext);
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
      } else {
         subscriptions.addAll(service.getSubscriptions());
      }

      if (!subscriptions.isEmpty()) {
         orderFlowContext.getAttributes().put("bandwidth", this.extractCharacterValue(subscriptions, "bandwidth"));
         orderFlowContext.getAttributes().put("bandWidthName", this.extractCharacterValue(subscriptions, "bandWidthName"));

         try {
            subscription = this.objectMapper.writeValueAsString(subscriptions);
         } catch (Exception var7) {
            log.error("Exception occurred while serializing subscriptions", var7);
         }
      }

      return subscription;
   }

   private String extractCharacterValue(HashSet<Subscription> subscriptions, String name) {
      return subscriptions.stream()
         .filter(sub -> ObjectUtils.isNotEmpty(sub.getCharacteristics()))
         .flatMap(
            sub -> sub.getCharacteristics()
                  .stream()
                  .filter(
                     character -> ObjectUtils.isNotEmpty(character.getName())
                           && ObjectUtils.isNotEmpty(character.getValue())
                           && character.getName().equalsIgnoreCase(name)
                  )
                  .map(character -> character.getValue())
         )
         .findAny()
         .orElse(null);
   }
}
