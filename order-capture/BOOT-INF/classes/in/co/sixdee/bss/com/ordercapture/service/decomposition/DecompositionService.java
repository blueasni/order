package in.co.sixdee.bss.com.ordercapture.service.decomposition;

import com.fasterxml.jackson.databind.ObjectMapper;
import in.co.sixdee.bss.com.ordercapture.config.ApplicationProperties;
import in.co.sixdee.bss.com.ordercapture.config.exception.CommonException;
import in.co.sixdee.bss.com.ordercapture.config.messaging.MessageSender;
import in.co.sixdee.bss.com.ordercapture.config.util.constants.CacheConstants;
import in.co.sixdee.bss.com.ordercapture.model.OrderEntitiesHolder;
import in.co.sixdee.bss.com.ordercapture.persistence.primary.domain.OrderEntity;
import in.co.sixdee.bss.com.ordercapture.persistence.primary.repository.BatchCommonOrderRepository;
import in.co.sixdee.bss.com.ordercapture.persistence.primary.repository.NativeOrderAttributeRepository;
import in.co.sixdee.bss.com.ordercapture.persistence.primary.repository.NativePendingOrderAttributeRepository;
import in.co.sixdee.bss.com.ordercapture.persistence.primary.repository.NativeStageRepository;
import in.co.sixdee.bss.com.ordercapture.persistence.primary.repository.NativeSubOrderRepository;
import in.co.sixdee.bss.com.ordercapture.persistence.primary.repository.OrderAttributeRepository;
import in.co.sixdee.bss.com.ordercapture.persistence.primary.repository.OrderStageRepository;
import in.co.sixdee.bss.com.ordercapture.persistence.primary.repository.PendingOrderAttributeRepository;
import in.co.sixdee.bss.com.ordercapture.persistence.primary.repository.SubOrderRepository;
import in.co.sixdee.bss.common.cache.CacheTableDataDTO;
import in.co.sixdee.bss.common.cache.GetDataFromCache;
import in.co.sixdee.bss.common.constants.ApiConstants.HttpConstants;
import in.co.sixdee.bss.om.model.dto.OrderFlowContext;
import java.time.Duration;
import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Optional;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.SerializationUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DecompositionService {
   private static final Logger log = LogManager.getLogger(DecompositionService.class);
   protected final DecompositionFactory decompositionFactory;
   protected final GetDataFromCache cache;
   private final SubOrderRepository subOrderRepository;
   private final OrderStageRepository orderStageRepository;
   private final OrderAttributeRepository orderAttributeRepository;
   private final PendingOrderAttributeRepository pendingOrderAttributeRepository;
   private final NativePendingOrderAttributeRepository nativePendingOrderAttributeRepository;
   protected final NativeStageRepository nativeStageRepository;
   protected final NativeSubOrderRepository nativeSubOrderRepository;
   protected final NativeOrderAttributeRepository nativeOrderAttributeRepository;
   protected final ApplicationProperties applicationProperties;
   protected final MessageSender messageSender;
   protected final ObjectMapper objectMapper;
   protected final BatchCommonOrderRepository batchCommonOrderRepository;

   @Async("decompositionThreadPoolTaskExecutor")
   public void decompose(OrderFlowContext orderFlowContext, OrderEntity orderEntity) {
      OrderDecomposition decompositionService = this.decompositionFactory
         .getDecompositionService(this.getDecompositionServiceName(orderFlowContext, orderFlowContext.getOrder().getOrderType()));
      if (decompositionService == null) {
         throw new CommonException(
            HttpConstants.INTERNAL_SERVER_ERROR, "Decomposition service not found for the the order type : " + orderFlowContext.getOrder().getOrderType()
         );
      } else {
         OrderEntitiesHolder orderEntities = decompositionService.decompose(orderFlowContext, orderEntity);
         if (this.applicationProperties.isNativeQueryInsertion()) {
            this.saveOrderNatively(orderEntities);
         } else {
            this.saveOrderEntities(orderEntities);
         }

         this.updateOrderIDforBatchCommonOrder(orderFlowContext, orderEntity.getOrderId());
         this.setDOBToAttributes(orderFlowContext);
         this.publishOrder(orderFlowContext);
      }
   }

   protected void setDOBToAttributes(OrderFlowContext orderFlowContext) {
      String dob = "";
      if (orderFlowContext.getOrder().getOrderType().equalsIgnoreCase("Onboarding")) {
         if (StringUtils.isNotEmpty(orderFlowContext.getOrder().getProfile().getLocalizedBirthDate())) {
            dob = orderFlowContext.getOrder().getProfile().getLocalizedBirthDate();
         } else if (StringUtils.isNotEmpty(orderFlowContext.getOrder().getProfile().getBirthDate())) {
            dob = orderFlowContext.getOrder().getProfile().getBirthDate();
         }
      } else {
         dob = this.fetchDOBFromOrder(orderFlowContext);
      }

      orderFlowContext.getAttributes().put("DOB", dob);
   }

   protected String fetchDOBFromOrder(OrderFlowContext orderFlowContext) {
      String dob = "";
      if (orderFlowContext.getOrder().getOrderType().equalsIgnoreCase("UpdateStarterPackKYC")) {
         if (StringUtils.isNotEmpty(orderFlowContext.getOrder().getCustomerInfo().getLocalizedBirthDate())) {
            dob = orderFlowContext.getOrder().getCustomerInfo().getLocalizedBirthDate();
         } else if (StringUtils.isNotEmpty(orderFlowContext.getOrder().getCustomerInfo().getBirthDate())) {
            dob = orderFlowContext.getOrder().getCustomerInfo().getBirthDate();
         } else {
            dob = this.fetchDOBFromEnrichment(orderFlowContext);
         }
      } else {
         dob = this.fetchDOBFromEnrichment(orderFlowContext);
      }

      return dob;
   }

   protected String fetchDOBFromEnrichment(OrderFlowContext orderFlowContext) {
      String dob = "";
      if (ObjectUtils.isNotEmpty(orderFlowContext.getEnrichmentResults()) && orderFlowContext.getEnrichmentResults().containsKey("profileInfo")) {
         LinkedHashMap profileInfo = (LinkedHashMap)this.objectMapper
            .convertValue(orderFlowContext.getEnrichmentResults().get("profileInfo"), LinkedHashMap.class);
         if (ObjectUtils.isNotEmpty(profileInfo.get("localizedBirthDate"))) {
            dob = profileInfo.get("localizedBirthDate").toString();
         } else if (ObjectUtils.isNotEmpty(profileInfo.get("birthDate"))) {
            dob = profileInfo.get("birthDate").toString();
         }
      }

      return dob;
   }

   protected void publishOrder(OrderFlowContext orderFlowContext) {
      Instant start = Instant.now();
      String routingKey = "default";
      String orderType = orderFlowContext.getOrder().getOrderType();
      if (StringUtils.isNotEmpty(orderFlowContext.getBatchId())) {
         orderType = orderType + "_BATCH";
      }

      CacheTableDataDTO routingKeyConfig = this.cache.getCacheDetailsFromDBMap(CacheConstants.CacheKeys.COM_ORDER_PRIORITY_CONFIG.name(), orderType);
      if (routingKeyConfig != null) {
         routingKey = (String)routingKeyConfig.getNgTableData().get(CacheConstants.CacheFields.ROUTING_KEY.name());
         if (StringUtils.isEmpty(routingKey)) {
            routingKey = "default";
         }
      }

      this.messageSender
         .sendOrderCreatedMessage((OrderFlowContext)SerializationUtils.clone(orderFlowContext), routingKey, orderFlowContext.getOrder().getOrderId());
      log.info("Time taken for sending to rabbit {} ms", Duration.between(start, Instant.now()).toMillis());
   }

   protected String getDecompositionServiceName(OrderFlowContext orderFlowContext, String orderType) {
      CacheTableDataDTO orderConfigurations = this.cache.getCacheDetailsFromDBMap("COM_ORDER_TYPE_CONFIG", orderFlowContext.getOrder().getOrderType());
      if (orderConfigurations == null) {
         throw new CommonException(
            HttpConstants.INTERNAL_SERVER_ERROR, "Order definition not found for order type : " + orderFlowContext.getOrder().getOrderType()
         );
      } else {
         return (String)orderConfigurations.getNgTableData().get("DECOMPOSITION_SERVICE");
      }
   }

   @Transactional
   protected void saveOrderEntities(OrderEntitiesHolder orderEntitiesHolder) {
      Instant start = Instant.now();
      if (orderEntitiesHolder != null) {
         this.subOrderRepository.saveAll(orderEntitiesHolder.getSubOrders());
         this.orderStageRepository.saveAll(orderEntitiesHolder.getOrderStages());
         Optional.ofNullable(orderEntitiesHolder.getOrderAttribute()).ifPresent(this.orderAttributeRepository::saveAll);
         Optional.ofNullable(orderEntitiesHolder.getPendingOrderAttributes()).ifPresent(this.pendingOrderAttributeRepository::saveAll);
         log.info("Time taken for db operations using jpa={} ms", Duration.between(start, Instant.now()).toMillis());
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRES_NEW
   )
   protected void saveOrderNatively(OrderEntitiesHolder orderEntitiesHolder) {
      Instant start = Instant.now();
      if (orderEntitiesHolder != null) {
         if (orderEntitiesHolder.getSubOrders().stream().anyMatch(subOrder -> ObjectUtils.isNotEmpty(subOrder.getChargingPattern()))) {
            this.nativeSubOrderRepository.saveAllSubOrder(orderEntitiesHolder.getSubOrders());
         } else {
            this.nativeSubOrderRepository.saveAll(orderEntitiesHolder.getSubOrders());
         }

         this.nativeStageRepository.saveAll(orderEntitiesHolder.getOrderStages());
         Optional.ofNullable(orderEntitiesHolder.getOrderAttribute()).ifPresent(this.nativeOrderAttributeRepository::saveAll);
         Optional.ofNullable(orderEntitiesHolder.getPendingOrderAttributes()).ifPresent(this.nativePendingOrderAttributeRepository::saveAll);
         log.info("Time taken for db operations using native query={} ms", Duration.between(start, Instant.now()).toMillis());
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRES_NEW
   )
   private void updateOrderIDforBatchCommonOrder(OrderFlowContext orderFlowContext, Long orderId) {
      if (StringUtils.isNotEmpty(orderFlowContext.getBatchId())
         && StringUtils.equalsAnyIgnoreCase(
            orderFlowContext.getOrder().getOrderType(),
            new CharSequence[]{
               "CM-Payment-Approval", "CL-Payment-Approval", "TOS-Payment-Approval", "LMSAccountUpdate-Batch-Document", "LoyaltyEnrollment-Attachments"
            }
         )) {
         this.batchCommonOrderRepository.updateOrderIDforBatchCommonOrder(Long.valueOf(orderFlowContext.getBatchId()), orderId);
      }
   }

   public DecompositionService(
      final DecompositionFactory decompositionFactory,
      final GetDataFromCache cache,
      final SubOrderRepository subOrderRepository,
      final OrderStageRepository orderStageRepository,
      final OrderAttributeRepository orderAttributeRepository,
      final PendingOrderAttributeRepository pendingOrderAttributeRepository,
      final NativePendingOrderAttributeRepository nativePendingOrderAttributeRepository,
      final NativeStageRepository nativeStageRepository,
      final NativeSubOrderRepository nativeSubOrderRepository,
      final NativeOrderAttributeRepository nativeOrderAttributeRepository,
      final ApplicationProperties applicationProperties,
      final MessageSender messageSender,
      final ObjectMapper objectMapper,
      final BatchCommonOrderRepository batchCommonOrderRepository
   ) {
      this.decompositionFactory = decompositionFactory;
      this.cache = cache;
      this.subOrderRepository = subOrderRepository;
      this.orderStageRepository = orderStageRepository;
      this.orderAttributeRepository = orderAttributeRepository;
      this.pendingOrderAttributeRepository = pendingOrderAttributeRepository;
      this.nativePendingOrderAttributeRepository = nativePendingOrderAttributeRepository;
      this.nativeStageRepository = nativeStageRepository;
      this.nativeSubOrderRepository = nativeSubOrderRepository;
      this.nativeOrderAttributeRepository = nativeOrderAttributeRepository;
      this.applicationProperties = applicationProperties;
      this.messageSender = messageSender;
      this.objectMapper = objectMapper;
      this.batchCommonOrderRepository = batchCommonOrderRepository;
   }
}
