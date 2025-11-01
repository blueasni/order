package in.co.sixdee.bss.com.ordercapture.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import in.co.sixdee.bss.com.ordercapture.config.exception.CommonException;
import in.co.sixdee.bss.com.ordercapture.config.exception.EnrichmentFailedException;
import in.co.sixdee.bss.com.ordercapture.config.util.constants.CacheConstants;
import in.co.sixdee.bss.common.cache.CacheTableDataDTO;
import in.co.sixdee.bss.common.cache.GetDataFromCache;
import in.co.sixdee.bss.common.connector.RestConnector;
import in.co.sixdee.bss.common.constants.ApiConstants.HttpConstants;
import in.co.sixdee.bss.common.dto.CallThirdPartyDTO;
import in.co.sixdee.bss.common.dto.CallThirdPartyDTO.TransportMethod;
import in.co.sixdee.bss.common.vaidation.RequestValidationException;
import in.co.sixdee.bss.om.model.dto.OrderFlowContext;
import in.co.sixdee.bss.om.model.dto.enrichment.OrderEnrichmentContext;
import in.co.sixdee.bss.om.model.dto.order.OrderItem;
import in.co.sixdee.bss.om.model.dto.order.ServiceGroups;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.Objects;
import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang3.BooleanUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.math.NumberUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;

@Service
public class OrderEnrichment {
   private static final Logger log = LogManager.getLogger(OrderEnrichment.class);
   protected final GetDataFromCache cache;
   protected final ObjectMapper objectMapper;
   protected final RestConnector restConnector;

   public void enrichOrder(OrderFlowContext orderFlowContext) {
      this.findEnrichmentType(orderFlowContext);
      this.checkFnfOrderEnrichmentReqd(orderFlowContext);
      if (!this.checkOrderEnrichmentRequired(orderFlowContext.getEnrichmentType())) {
         log.info("Enrichment not required or configured for the order type " + orderFlowContext.getOrder().getOrderType());
      } else {
         OrderEnrichmentContext enrichmentContext = new OrderEnrichmentContext();
         enrichmentContext.setTraceId(orderFlowContext.getTraceId());
         enrichmentContext.setChannel(orderFlowContext.getChannel());
         enrichmentContext.setOrder(orderFlowContext.getOrder());
         enrichmentContext.setEnrichmentType(orderFlowContext.getEnrichmentType());
         if (orderFlowContext.getOrder().getOrderType().equals("TransferOfServiceBulk")) {
            enrichmentContext.getAttributes()
               .put(
                  "tosServiceId",
                  ((in.co.sixdee.bss.om.model.dto.order.Service)((ServiceGroups)orderFlowContext.getOrder().getServiceManagement().getServiceGroups().get(0))
                        .getServices()
                        .get(0))
                     .getServiceId()
               );
         }

         String callerName = "order-capture";
         enrichmentContext.setCallerName(callerName);
         OrderEnrichmentContext enrichedData = null;

         try {
            enrichedData = (OrderEnrichmentContext)this.objectMapper.readValue(this.invokeEnrichmentService(enrichmentContext), OrderEnrichmentContext.class);
            this.enrichOrderFlowContext(orderFlowContext, enrichedData);
            orderFlowContext.setOrderEnriched(true);
         } catch (EnrichmentFailedException var6) {
            log.error("exception occurred :: {}", var6.getMessage());
            orderFlowContext.setEnrichmentError(true);
            orderFlowContext.setEnrichmentFailureReason(var6.getMessage());
            orderFlowContext.setErrorCode(var6.getCode());
         } catch (Exception var7) {
            log.error("exception occurred :: {}", var7.getMessage(), var7);
            orderFlowContext.setEnrichmentError(true);
            orderFlowContext.setEnrichmentFailureReason(var7.getMessage());
         }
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

   private void checkFnfOrderEnrichmentReqd(OrderFlowContext orderFlowContext) {
      if (StringUtils.isNotEmpty(orderFlowContext.getOrder().getOrderType())
         && StringUtils.equalsAnyIgnoreCase(orderFlowContext.getOrder().getOrderType(), new CharSequence[]{"CreateFnf", "AddFnfMember"})) {
         String groupInitiatorMsisdn = orderFlowContext.getOrder().getGroupManagement().getGroupInitiatorMsisdn();
         if (ObjectUtils.isNotEmpty(orderFlowContext.getOrder().getGroupManagement().getMembers())) {
            String memberServiceId = orderFlowContext.getOrder()
               .getGroupManagement()
               .getMembers()
               .stream()
               .filter(member -> member.getServiceId().equalsIgnoreCase(groupInitiatorMsisdn))
               .map(member -> member.getServiceId())
               .findAny()
               .orElse(null);
            if (memberServiceId != null) {
               throw new RequestValidationException(
                  "Operation is not allowed. groupInitiatorMsisdn : " + groupInitiatorMsisdn + " & member serviceId : " + memberServiceId + " are same"
               );
            }
         }
      }
   }

   private void findEnrichmentType(OrderFlowContext orderFlowContext) {
      String var2 = orderFlowContext.getOrder().getOrderType();
      switch (var2) {
         case "CreateDocument":
         case "UpdateDocument":
         case "DeleteDocument":
            if (ObjectUtils.isNotEmpty(orderFlowContext.getOrder().getDocumentDetails())) {
               String var6 = orderFlowContext.getOrder().getDocumentDetails().getSubscriberLevel();
               switch (var6) {
                  case "0":
                     orderFlowContext.setEnrichmentType(orderFlowContext.getOrder().getOrderType() + "Profile");
                     break;
                  case "1":
                     orderFlowContext.setEnrichmentType(orderFlowContext.getOrder().getOrderType() + "Account");
                     break;
                  default:
                     orderFlowContext.setEnrichmentType(orderFlowContext.getOrder().getOrderType() + "Service");
               }
            }
            break;
         case "ConnectionMigration":
            if (ObjectUtils.isNotEmpty(orderFlowContext.getOrder())
               && ObjectUtils.isNotEmpty(orderFlowContext.getOrder().getProfile())
               && ObjectUtils.isNotEmpty(orderFlowContext.getOrder().getProfile().getAccount())
               && ObjectUtils.isNotEmpty(orderFlowContext.getOrder().getProfile().getAccount().getAccountId())) {
               orderFlowContext.setEnrichmentType(orderFlowContext.getOrder().getOrderType() + "ExistingAccount");
            } else {
               orderFlowContext.setEnrichmentType(orderFlowContext.getOrder().getOrderType());
            }
            break;
         case "TransferOfService":
            if (ObjectUtils.isNotEmpty(orderFlowContext.getOrder())
               && ObjectUtils.isNotEmpty(orderFlowContext.getOrder().getServiceManagement())
               && ObjectUtils.isNotEmpty(orderFlowContext.getOrder().getServiceManagement().getDestinationProfileId())
               && ObjectUtils.isNotEmpty(orderFlowContext.getOrder().getServiceManagement().getDestinationAccountId())) {
               orderFlowContext.setEnrichmentType(orderFlowContext.getOrder().getOrderType() + "ExistingProfileAccount");
            } else if (ObjectUtils.isNotEmpty(orderFlowContext.getOrder())
               && ObjectUtils.isNotEmpty(orderFlowContext.getOrder().getServiceManagement())
               && ObjectUtils.isNotEmpty(orderFlowContext.getOrder().getServiceManagement().getDestinationProfileId())) {
               orderFlowContext.setEnrichmentType(orderFlowContext.getOrder().getOrderType() + "ExistingProfile");
            } else if (ObjectUtils.isNotEmpty(orderFlowContext.getOrder())
               && ObjectUtils.isNotEmpty(orderFlowContext.getOrder().getServiceManagement())
               && ObjectUtils.isNotEmpty(orderFlowContext.getOrder().getServiceManagement().getDestinationAccountId())) {
               orderFlowContext.setEnrichmentType(orderFlowContext.getOrder().getOrderType() + "ExistingAccount");
            } else {
               orderFlowContext.setEnrichmentType(orderFlowContext.getOrder().getOrderType());
            }
            break;
         case "UpdateStarterPackKYC":
            if (ObjectUtils.isNotEmpty(orderFlowContext.getOrder())
               && ObjectUtils.isNotEmpty(orderFlowContext.getOrder().getCustomerInfo())
               && ObjectUtils.isNotEmpty(orderFlowContext.getOrder().getCustomerInfo().getProfileId())) {
               orderFlowContext.setEnrichmentType(orderFlowContext.getOrder().getOrderType() + "ExistingProfile");
            } else {
               orderFlowContext.setEnrichmentType(orderFlowContext.getOrder().getOrderType());
            }
            break;
         case "CreditRefund":
            if (ObjectUtils.isNotEmpty(orderFlowContext.getOrder())
               && ObjectUtils.isNotEmpty(orderFlowContext.getOrder().getCreditRefund())
               && ObjectUtils.isNotEmpty(orderFlowContext.getOrder().getCreditRefund().getRefundType())
               && orderFlowContext.getOrder().getCreditRefund().getRefundType().equalsIgnoreCase("2")) {
               orderFlowContext.setEnrichmentType(orderFlowContext.getOrder().getOrderType() + "Airtime");
            } else {
               orderFlowContext.setEnrichmentType(orderFlowContext.getOrder().getOrderType());
            }
            break;
         case "AttachContact":
         case "DetachContact":
            if (StringUtils.isNotEmpty(orderFlowContext.getOrder().getContact().getAccountId())) {
               orderFlowContext.setEnrichmentType(orderFlowContext.getOrder().getOrderType() + "ExistingAccount");
            } else {
               orderFlowContext.setEnrichmentType(orderFlowContext.getOrder().getOrderType());
            }
            break;
         case "Onboarding":
         case "AddService":
         case "AddServiceToNewAccount":
            String networkServiceId = this.getApplicationConfigValue("FWA_LTE");
            in.co.sixdee.bss.om.model.dto.order.Service service = orderFlowContext.getOrder()
               .getProfile()
               .getAccount()
               .getServiceGroups()
               .stream()
               .flatMap(sg -> sg.getServices().stream().filter(serv -> networkServiceId.equalsIgnoreCase(serv.getNetworkServiceId())))
               .findFirst()
               .orElse(null);
            if (ObjectUtils.isNotEmpty(service)) {
               orderFlowContext.setEnrichmentType(orderFlowContext.getOrder().getOrderType() + "_FWA_LTE");
            } else {
               orderFlowContext.setEnrichmentType(orderFlowContext.getOrder().getOrderType());
            }
            break;
         default:
            orderFlowContext.setEnrichmentType(orderFlowContext.getOrder().getOrderType());
      }
   }

   protected String getApplicationConfigValue(String configName) {
      CacheTableDataDTO appConfig = this.cache.getCacheDetailsFromDBMap(CacheConstants.CacheKeys.OM_APPLICATION_CONFIG.name(), configName);
      if (appConfig == null) {
         throw new CommonException(HttpConstants.INTERNAL_SERVER_ERROR, configName + " configuration is not found ");
      } else {
         return (String)appConfig.getNgTableData().get("CONFIG_VALUE");
      }
   }

   private boolean checkOrderEnrichmentRequired(String orderType) {
      CacheTableDataDTO enrichmentConfig = this.cache.getCacheDetailsFromDBMap("COM_ORDER_ENRICHMENT_CONFIG", orderType);
      return enrichmentConfig == null ? false : BooleanUtils.toBoolean((String)enrichmentConfig.getNgTableData().get("ENRICHMENT_REQD"));
   }

   protected void enrichOrderFlowContext(OrderFlowContext orderFlowContext, OrderEnrichmentContext enrichedData) {
      if (enrichedData != null) {
         if (enrichedData.getAttributes() != null) {
            orderFlowContext.getAttributes().putAll(enrichedData.getAttributes());
         }

         orderFlowContext.setOrder(enrichedData.getOrder());
         orderFlowContext.setEnrichmentError(enrichedData.isError());
         orderFlowContext.setEnrichmentResults(enrichedData.getEnrichmentResults());
         if (MapUtils.isNotEmpty(enrichedData.getWorkflowData())) {
            orderFlowContext.setWorkflowData(enrichedData.getWorkflowData());
         }

         if (enrichedData.isError()) {
            orderFlowContext.setEnrichmentFailureReason(enrichedData.getMessage());
            orderFlowContext.setErrorCode(enrichedData.getCode());
         }
      } else {
         orderFlowContext.setEnrichmentError(true);
      }
   }

   public String invokeEnrichmentService(OrderEnrichmentContext enrichmentContext) throws JsonProcessingException, URISyntaxException {
      HashMap<String, String> enrichmentUrlDetails = this.getEnrichmentServiceUrlDetails();
      CallThirdPartyDTO callThirdPartyDTO = this.restConnector.service(this.setupCallThirdPartyDto(enrichmentUrlDetails, enrichmentContext));
      if (callThirdPartyDTO.isError()) {
         throw new EnrichmentFailedException(
            callThirdPartyDTO.getResponseCode(),
            "Failed to enrich the order. error while invoking the enrichment service. " + callThirdPartyDTO.getResponseMessage()
         );
      } else {
         return callThirdPartyDTO.getResponse();
      }
   }

   public CallThirdPartyDTO setupCallThirdPartyDto(HashMap<String, String> enrichmentUrlDetails, OrderEnrichmentContext enrichmentContext) throws JsonProcessingException, URISyntaxException {
      CallThirdPartyDTO callThirdPartyDTO = new CallThirdPartyDTO();
      HashMap<String, String> headers = new HashMap<>();
      headers.put("Content-Type", "application/json");
      headers.put("channel", "com-order-capture");
      headers.put("X-Trace-Id", enrichmentContext.getTraceId());
      headers.put("request-id", enrichmentContext.getOrder().getOrderId());
      headers.put("username", "admin");
      callThirdPartyDTO.setHeaderMap(headers);
      callThirdPartyDTO.setRespPayloadValidationRqd(BooleanUtils.toBoolean(enrichmentUrlDetails.get("PAYLOAD_VALIDATION")));
      callThirdPartyDTO.setThirdPartyId(enrichmentUrlDetails.get("THIRD_PARTY_ID"));
      callThirdPartyDTO.setUri(new URI(enrichmentUrlDetails.get("URL")));
      callThirdPartyDTO.setRequest(this.objectMapper.writeValueAsString(enrichmentContext));
      callThirdPartyDTO.setReadTimeout(NumberUtils.toInt(enrichmentUrlDetails.get("READ_TIMEOUT"), 3000));
      callThirdPartyDTO.setConnTimeout(NumberUtils.toInt(enrichmentUrlDetails.get("CONNECTION_TIMEOUT"), 3000));
      callThirdPartyDTO.setTransportMethod(TransportMethod.valueOf(enrichmentUrlDetails.get("TRANSPORT_METHOD")));
      return callThirdPartyDTO;
   }

   public HashMap<String, String> getEnrichmentServiceUrlDetails() {
      CacheTableDataDTO thirdPartyUrlConfig = this.cache.getCacheDetailsFromDBMap("COM_THIRD_PARTY_URL_CONFIG", "order-enrichment");
      if (Objects.isNull(thirdPartyUrlConfig)) {
         throw new CommonException("COM_THIRD_PARTY_URL_CONFIG is not configured properly");
      } else {
         return thirdPartyUrlConfig.getNgTableData();
      }
   }

   public OrderEnrichment(final GetDataFromCache cache, final ObjectMapper objectMapper, final RestConnector restConnector) {
      this.cache = cache;
      this.objectMapper = objectMapper;
      this.restConnector = restConnector;
   }
}
