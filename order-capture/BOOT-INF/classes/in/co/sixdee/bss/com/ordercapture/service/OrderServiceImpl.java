package in.co.sixdee.bss.com.ordercapture.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import in.co.sixdee.bss.com.ordercapture.config.EdrConfig;
import in.co.sixdee.bss.com.ordercapture.config.exception.EnrichmentFailedException;
import in.co.sixdee.bss.com.ordercapture.config.util.SequenceGenerator;
import in.co.sixdee.bss.com.ordercapture.config.util.constants.CacheConstants;
import in.co.sixdee.bss.com.ordercapture.persistence.primary.domain.OrderEntity;
import in.co.sixdee.bss.com.ordercapture.service.decomposition.DecompositionService;
import in.co.sixdee.bss.com.ordercapture.service.pendingordervalidation.GetPendingOrderDetailsService;
import in.co.sixdee.bss.common.cache.CacheTableDataDTO;
import in.co.sixdee.bss.common.cache.GetDataFromCache;
import in.co.sixdee.bss.common.constants.ApiConstants.HttpConstants;
import in.co.sixdee.bss.common.core.CommonException;
import in.co.sixdee.bss.om.model.dto.OrderFlowContext;
import in.co.sixdee.bss.om.model.dto.Response;
import in.co.sixdee.bss.om.model.dto.order.Order;
import in.co.sixdee.bss.om.model.dto.order.OrderItem;
import in.co.sixdee.bss.om.model.dto.order.OrderStateType;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.chrono.ChronoLocalDate;
import java.time.format.DateTimeFormatter;
import org.apache.commons.lang3.BooleanUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.SerializationUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.slf4j.MDC;
import org.springframework.stereotype.Service;

@Service
public class OrderServiceImpl implements OrderService {
   private static final Logger log = LogManager.getLogger(OrderServiceImpl.class);
   protected final OrderEnrichment orderEnrichmentService;
   protected final GetDataFromCache cache;
   protected final EdrConfig edrConfig;
   protected final BatchCallBackService batchService;
   protected final ObjectMapper objectMapper;
   protected final GetPendingOrderDetailsService pendingOrderService;
   protected final DecompositionService decompositionService;
   protected final MasterOrderService masterOrderService;

   @Override
   public Response processOrder(Order order) {
      String orderId = String.valueOf(SequenceGenerator.getSequencerInstance().nextId());
      MDC.put("requestId", orderId);
      order.setOrderId(orderId);
      OrderFlowContext orderFlowContext = this.createOrderFlowContext(order);
      this.deriveVirtualServiceId(orderFlowContext);
      if (this.checkPendingOrderValidationRequired(orderFlowContext)) {
         this.pendingOrderService.execute(orderFlowContext);
      } else {
         log.info("Pending Order validation not enabled for this OrderType");
      }

      this.validateFutureOrder(order);
      this.orderEnrichmentService.enrichOrder(orderFlowContext);
      if (orderFlowContext.isEnrichmentError()) {
         throw new EnrichmentFailedException(orderFlowContext.getErrorCode(), orderFlowContext.getEnrichmentFailureReason());
      } else {
         OrderEntity orderEntity = this.masterOrderService.processRequest(orderFlowContext);
         this.decompositionService.decompose(orderFlowContext, orderEntity);
         this.createEdr(orderFlowContext);
         return this.createResponse(order);
      }
   }

   private void validateFutureOrder(Order order) {
      String errorCode = "";
      String errorDesc = "";
      if (ObjectUtils.isNotEmpty(order.getExecutionMode()) && "future".equalsIgnoreCase(order.getExecutionMode())) {
         if (!StringUtils.isNotEmpty(order.getRequestedStartDate())) {
            errorCode = this.getApplicationConfigValue("ERROR_CODE_FUTURE_DATED_MANDATORY_PARAM_MISSING");
            errorDesc = this.getApplicationConfigValue("ERROR_DESC_FUTURE_DATED_MANDATORY_PARAM_MISSING");
            throw new EnrichmentFailedException(errorCode, errorDesc);
         }

         LocalDate currentDate = LocalDate.parse(MDC.get("timestamp"), DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'"));
         LocalDate requestedStartDate = LocalDate.parse(order.getRequestedStartDate(), DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'"));
         int isSameDay = requestedStartDate.compareTo((ChronoLocalDate)currentDate);
         if (isSameDay <= 0) {
            errorCode = this.getApplicationConfigValue("ERROR_CODE_INVALID_FUTURE_DATE_PARAM");
            errorDesc = this.getApplicationConfigValue("ERROR_DESC_INVALID_FUTURE_DATE_PARAM");
            throw new EnrichmentFailedException(errorCode, errorDesc);
         }
      }
   }

   protected String getApplicationConfigValue(String configName) {
      CacheTableDataDTO appConfig = this.cache.getCacheDetailsFromDBMap("OM_APPLICATION_CONFIG", configName);
      return appConfig != null ? (String)appConfig.getNgTableData().get(CacheConstants.CacheFields.CONFIG_VALUE.name()) : null;
   }

   @Override
   public Response processOrder(OrderFlowContext orderFlowContext) {
      Order order = orderFlowContext.getOrder();

      try {
         log.info("Received message from batch");
         String orderId = String.valueOf(SequenceGenerator.getSequencerInstance().nextId());
         MDC.put("requestId", orderId);
         order.setOrderId(orderId);
         if (!orderFlowContext.isOrderEnriched()) {
            this.orderEnrichmentService.enrichOrder(orderFlowContext);
         }

         if (orderFlowContext.isEnrichmentError()) {
            throw new EnrichmentFailedException(orderFlowContext.getErrorCode(), orderFlowContext.getEnrichmentFailureReason());
         } else {
            OrderEntity orderEntity = this.masterOrderService.processRequest(orderFlowContext);
            this.decompositionService.decompose(orderFlowContext, orderEntity);
            this.createEdr(orderFlowContext);
            return this.createResponse(order);
         }
      } catch (Exception var5) {
         log.error("Exception while processing batch order in processOrder()", var5);
         order.setState(OrderStateType.FAILED);
         this.batchService.sendCallBackRequest(orderFlowContext);
         return null;
      }
   }

   private void createEdr(OrderFlowContext orderFlowContext) {
      try {
         CacheTableDataDTO edrDataConfig = this.cache.getCacheDetailsFromDBMap("EDR_CONFIG", orderFlowContext.getOrder().getOrderType() + "_INITIAL");
         if (edrDataConfig != null && "true".equals(edrDataConfig.getNgTableData().get("EDR_GENERATION_REQD"))) {
            OrderFlowContext edrContext = (OrderFlowContext)SerializationUtils.clone(orderFlowContext);
            edrContext.setEdrType("INITIAL");
            edrContext.getAttributes().put("orderStatus", "Acknowledged");
            this.edrConfig.addToEdrPool(edrContext);
         }
      } catch (Exception var4) {
         log.error("Exception occured in createEdr {}", var4.getMessage());
      }
   }

   private OrderFlowContext createOrderFlowContext(Order order) {
      OrderFlowContext orderFlowContext = new OrderFlowContext();
      orderFlowContext.setTraceId(StringUtils.isNotEmpty(MDC.get("traceId")) ? MDC.get("traceId") : order.getExternalId());
      orderFlowContext.setChannel(MDC.get("channel"));
      orderFlowContext.setUsername(MDC.get("username"));
      orderFlowContext.setUseremail(MDC.get("useremail"));
      orderFlowContext.setOrder(order);
      orderFlowContext.getAttributes().put("salesId", orderFlowContext.getUsername());
      orderFlowContext.getAttributes().put("requestTimeStamp", this.getRequestTimeStamp());
      return orderFlowContext;
   }

   protected String getRequestTimeStamp() {
      LocalDateTime currentDateTime = LocalDateTime.now();
      DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
      return currentDateTime.format(formatter);
   }

   protected Response createResponse(Order order) {
      Response response = new Response();
      response.setOrderId(order.getOrderId());
      response.setRequestId(StringUtils.isNotEmpty(MDC.get("traceId")) ? MDC.get("traceId") : order.getRequestId());
      response.setStatus("Success");
      response.setCode("201");
      response.setMessage("Order created successfully");
      return response;
   }

   private boolean checkPendingOrderValidationRequired(OrderFlowContext orderEnrichmentContext) {
      CacheTableDataDTO orderTypeConfig = this.cache
         .getCacheDetailsFromDBMap(CacheConstants.CacheKeys.COM_ORDER_TYPE_CONFIG.name(), orderEnrichmentContext.getOrder().getOrderType());
      if (orderTypeConfig == null) {
         throw new CommonException(
            HttpConstants.INTERNAL_SERVER_ERROR, "Order definition not found for order type : " + orderEnrichmentContext.getOrder().getOrderType()
         );
      } else {
         String pendingOrderValReqd = (String)orderTypeConfig.getNgTableData().get("PENDING_ORDER_VAL_REQD");
         return BooleanUtils.toBoolean(pendingOrderValReqd);
      }
   }

   public void deriveVirtualServiceId(OrderFlowContext orderFlowContext) {
      String orderType = orderFlowContext.getOrder().getOrderType();
      if ("AddSubscription".equals(orderType) || "CancelSubscription".equals(orderType)) {
         OrderItem orderItem = (OrderItem)orderFlowContext.getOrder().getOrderItem().get(0);
         String subscriptionLevel = orderItem.getSubscriptionLevel();
         if ("account".equals(subscriptionLevel)) {
            String accountId = orderItem.getBillingAccount().getId();
            String virtualServiceId = "AG_" + accountId;
            orderItem.setService(new in.co.sixdee.bss.om.model.dto.order.Service());
            orderItem.getService().setId(virtualServiceId);
         }
      } else if ("ChangeSubscription".equals(orderType)) {
         String subscriptionLevel = orderFlowContext.getOrder().getServiceManagement().getSubscriptionLevel();
         if ("account".equals(subscriptionLevel)) {
            String accountId = orderFlowContext.getOrder().getServiceManagement().getAccountId();
            String virtualServiceId = "AG_" + accountId;
            orderFlowContext.getOrder().getServiceManagement().setServiceId(virtualServiceId);
         }
      }
   }

   public OrderServiceImpl(
      final OrderEnrichment orderEnrichmentService,
      final GetDataFromCache cache,
      final EdrConfig edrConfig,
      final BatchCallBackService batchService,
      final ObjectMapper objectMapper,
      final GetPendingOrderDetailsService pendingOrderService,
      final DecompositionService decompositionService,
      final MasterOrderService masterOrderService
   ) {
      this.orderEnrichmentService = orderEnrichmentService;
      this.cache = cache;
      this.edrConfig = edrConfig;
      this.batchService = batchService;
      this.objectMapper = objectMapper;
      this.pendingOrderService = pendingOrderService;
      this.decompositionService = decompositionService;
      this.masterOrderService = masterOrderService;
   }
}
