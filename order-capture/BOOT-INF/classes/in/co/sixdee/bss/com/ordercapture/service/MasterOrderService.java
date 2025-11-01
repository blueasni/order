package in.co.sixdee.bss.com.ordercapture.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import in.co.sixdee.bss.com.ordercapture.config.ApplicationProperties;
import in.co.sixdee.bss.com.ordercapture.config.exception.CommonException;
import in.co.sixdee.bss.com.ordercapture.config.util.SequenceGenerator;
import in.co.sixdee.bss.com.ordercapture.persistence.primary.domain.OrderEntity;
import in.co.sixdee.bss.com.ordercapture.persistence.primary.repository.NativeOrderRepository;
import in.co.sixdee.bss.com.ordercapture.persistence.primary.repository.OrderRepository;
import in.co.sixdee.bss.common.cache.CacheTableDataDTO;
import in.co.sixdee.bss.common.cache.GetDataFromCache;
import in.co.sixdee.bss.common.constants.ApiConstants.HttpConstants;
import in.co.sixdee.bss.om.model.dto.OrderFlowContext;
import in.co.sixdee.bss.om.model.dto.enrichment.ServiceInfo;
import in.co.sixdee.bss.om.model.dto.order.Address;
import in.co.sixdee.bss.om.model.dto.order.Characteristic;
import in.co.sixdee.bss.om.model.dto.order.Order;
import in.co.sixdee.bss.om.model.dto.order.OrderItem;
import in.co.sixdee.bss.om.model.dto.order.OrderStateType;
import in.co.sixdee.bss.om.model.dto.order.ProductOrderItemStateType;
import in.co.sixdee.bss.om.model.dto.order.RelatedParty;
import in.co.sixdee.bss.om.model.dto.order.Service;
import in.co.sixdee.bss.om.model.dto.order.ServiceGroups;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.slf4j.MDC;
import org.springframework.transaction.annotation.Transactional;

@org.springframework.stereotype.Service
public class MasterOrderService {
   private static final Logger log = LogManager.getLogger(MasterOrderService.class);
   protected final GetDataFromCache cache;
   protected final ObjectMapper objectMapper;
   protected final OrderRepository orderRepository;
   protected final NativeOrderRepository nativeOrderRepository;
   protected final ApplicationProperties applicationProperties;

   public OrderEntity processRequest(OrderFlowContext orderFlowContext) {
      String orderType = orderFlowContext.getOrder().getOrderType();
      CacheTableDataDTO orderConfigurations = this.cache.getCacheDetailsFromDBMap("COM_ORDER_TYPE_CONFIG", orderType);
      if (orderConfigurations == null) {
         throw new CommonException(HttpConstants.INTERNAL_SERVER_ERROR, "Unable to find definition for the order type: " + orderType);
      } else {
         ArrayList<CacheTableDataDTO> orderStageConfigs = this.cache.getCacheDetailsFromDBMapAryList("COM_ORDER_STAGE_CONFIG", orderType);
         if (ObjectUtils.isEmpty(orderStageConfigs)) {
            throw new CommonException(HttpConstants.INTERNAL_SERVER_ERROR, "Unable to find the stage definitions for the order type: " + orderType);
         } else {
            orderFlowContext.getAttributes().put("orderId", String.valueOf(orderFlowContext.getOrder().getOrderId()));
            orderFlowContext.getAttributes().put("orderDate", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            orderFlowContext.getAttributes().put("orderCreatedOn", LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));
            OrderEntity orderEntity = this.createOrderEntity(orderFlowContext, orderConfigurations, Long.parseLong(orderFlowContext.getOrder().getOrderId()));
            if (StringUtils.isNotEmpty(orderEntity.getTestIdentifier())) {
               orderFlowContext.getAttributes().put("testIdentifier", orderEntity.getTestIdentifier());
            }

            this.saveOrder(orderEntity);
            if (orderFlowContext.getOrder().getOrderType().equalsIgnoreCase("TransferOfService")) {
               this.createChangePlanOrderForTOS(orderFlowContext);
            }

            return orderEntity;
         }
      }
   }

   @Transactional
   protected void saveOrder(OrderEntity orderEntity) {
      Instant start = Instant.now();
      if (this.applicationProperties.isNativeQueryInsertion()) {
         this.nativeOrderRepository.save(orderEntity);
         log.info("Time taken for populating order master using native query={} ms", Duration.between(start, Instant.now()).toMillis());
      } else {
         this.orderRepository.save(orderEntity);
         log.info("Time taken for populating order master using jpa={} ms", Duration.between(start, Instant.now()).toMillis());
      }
   }

   protected OrderEntity createOrderEntity(OrderFlowContext orderFlowContext, CacheTableDataDTO orderConfigurations, Long orderId) {
      OrderEntity orderEntity = new OrderEntity();
      Order order = orderFlowContext.getOrder();
      orderEntity.setOrderId(orderId);
      order.setOrderId(String.valueOf(orderId));
      order.setState(OrderStateType.ACKNOWLEDGED);
      orderEntity.setDescription(
         order.getDescription() != null ? order.getDescription() : (String)orderConfigurations.getNgTableData().get("ORDER_DESCRIPTION")
      );
      orderEntity.setExternalId(this.getExternalId(orderFlowContext));
      orderEntity.setOrderDate(new Date());
      if (order.getRequestedCompletionDate() != null) {
         orderEntity.setRequestedCompletionDate(Date.from(Instant.parse(order.getRequestedCompletionDate())));
      }

      this.findOrderStatus(orderFlowContext.isEnrichmentError(), orderFlowContext.getEnrichmentFailureReason(), orderEntity);
      orderEntity.setType(order.getOrderType());
      orderEntity.setCreatedBy(this.getCreatedBy(order.getRelatedParty(), orderFlowContext.getUsername()));
      if (order.getProfile() != null) {
         if (StringUtils.isNotEmpty(order.getProfile().getGivenName()) && StringUtils.isNotEmpty(order.getProfile().getFamilyName())) {
            orderEntity.setCustomerName(order.getProfile().getGivenName().concat(" " + order.getProfile().getFamilyName()));
         } else if (ObjectUtils.isNotEmpty(order.getProfile().getPartyCharacteristic())) {
            Characteristic characteristic = order.getProfile()
               .getPartyCharacteristic()
               .stream()
               .filter(party -> StringUtils.isNotEmpty(party.getName()) && StringUtils.equalsAnyIgnoreCase(party.getName(), new CharSequence[]{"companyName"}))
               .findAny()
               .orElse(null);
            if (characteristic != null) {
               orderEntity.setCustomerName(characteristic.getValue());
            }
         }

         if (ObjectUtils.isNotEmpty(order.getProfile().getPartyCharacteristic())) {
            Characteristic profileTypeChar = order.getProfile()
               .getPartyCharacteristic()
               .stream()
               .filter(party -> StringUtils.isNotEmpty(party.getName()) && StringUtils.equalsIgnoreCase(party.getName(), "profileType"))
               .findAny()
               .orElse(null);
            if (profileTypeChar != null) {
               orderEntity.setCategory(profileTypeChar.getValue());
            }
         }

         if (ObjectUtils.isNotEmpty(order.getProfile().getPartyCharacteristic())) {
            Characteristic profileTypeChar = order.getProfile()
               .getPartyCharacteristic()
               .stream()
               .filter(party -> StringUtils.isNotEmpty(party.getName()) && StringUtils.equalsIgnoreCase(party.getName(), "testIdentifier"))
               .findAny()
               .orElse(null);
            if (profileTypeChar != null) {
               orderEntity.setTestIdentifier(profileTypeChar.getValue());
            }
         }
      }

      if (StringUtils.equalsAnyIgnoreCase(order.getOrderType(), new CharSequence[]{"UpdateStarterPackKYC"})
         && order.getCustomerInfo() != null
         && ObjectUtils.isNotEmpty(order.getCustomerInfo().getPartyCharacteristic())) {
         Characteristic profileTypeChar = order.getCustomerInfo()
            .getPartyCharacteristic()
            .stream()
            .filter(party -> StringUtils.isNotEmpty(party.getName()) && StringUtils.equalsIgnoreCase(party.getName(), "testIdentifier"))
            .findAny()
            .orElse(null);
         if (profileTypeChar != null) {
            orderEntity.setTestIdentifier(profileTypeChar.getValue());
         }
      }

      orderEntity.setChannel(orderFlowContext.getChannel());
      orderEntity.setBatchId(orderFlowContext.getBatchId() != null ? Long.parseLong(orderFlowContext.getBatchId()) : null);
      if (StringUtils.equalsAnyIgnoreCase(order.getOrderType(), new CharSequence[]{"Onboarding", "AddService", "AddServiceToNewAccount"})) {
         List<ServiceGroups> serviceGroups = order.getProfile().getAccount().getServiceGroups();
         List<Service> services = ((ServiceGroups)order.getProfile().getAccount().getServiceGroups().get(0)).getServices();
         if (serviceGroups.size() == 1 && services.size() == 1) {
            orderEntity.setServiceId(services.get(0).getServiceId());
         }

         orderEntity.setNetworkType(services.get(0).getNetworkServiceId());
         orderEntity.setChargingPattern(services.get(0).getChargingPattern());
         if (ObjectUtils.isNotEmpty(order.getProfile())
            && ObjectUtils.isNotEmpty(order.getProfile().getAccount())
            && ObjectUtils.isNotEmpty(order.getProfile().getAccount().getApnName())) {
            orderFlowContext.getAttributes().put("apnName", order.getProfile().getAccount().getApnName());
         }
      } else if ("StarterPackProvisioning".equals(order.getOrderType())) {
         orderEntity.setServiceId(order.getStarterPack().getServiceId());
         this.setStarterPackCustomerIds(orderEntity);
      } else if (StringUtils.equalsAnyIgnoreCase(order.getOrderType(), new CharSequence[]{"AttachContact", "DetachContact"})
         && StringUtils.isNotEmpty(order.getContact().getAccountId())) {
         order.getContact().setProfileId(null);
      } else if (StringUtils.equalsAnyIgnoreCase(order.getOrderType(), new CharSequence[]{"ChangeSim"}) && ObjectUtils.isNotEmpty(order.getPayment())) {
         String orderCharges = order.getPayment().getOrderCharges();
         if (StringUtils.isNotEmpty(orderCharges)) {
            orderEntity.setOrderCharges(orderCharges);
         }
      } else if (StringUtils.equalsAnyIgnoreCase(order.getOrderType(), new CharSequence[]{"CL-Payment-Approval", "CM-Payment-Approval"})) {
         if (StringUtils.isNotEmpty(order.getProfile().getAccountId())) {
            orderEntity.setBillingAccountId(order.getProfile().getAccountId());
         }

         if (StringUtils.isNotEmpty(order.getProfile().getProfileId())) {
            orderEntity.setCustomerId(order.getProfile().getProfileId());
         }

         if (StringUtils.isNotEmpty(order.getProfile().getName())) {
            orderEntity.setCustomerName(order.getProfile().getName());
         }
      }

      if (ObjectUtils.isNotEmpty(order.getPayment()) && StringUtils.isNotEmpty(order.getPayment().getPaymentChannel())) {
         orderEntity.setPaymentChannel(order.getPayment().getPaymentChannel());
      }

      if (StringUtils.isNotEmpty(order.getSaFormId())) {
         orderEntity.setSaFormId(order.getSaFormId());
      }

      this.setOrderAttributesFromEnrichmentData(orderFlowContext, orderEntity);
      this.setAttributesFromRequest(orderFlowContext, orderEntity);
      if (StringUtils.equalsAnyIgnoreCase(order.getOrderType(), new CharSequence[]{"ManagePrimaryNumberNotifications"})) {
         orderEntity.setServiceId(order.getServiceManagement().getPrimaryNumber());
      }

      return orderEntity;
   }

   protected void createChangePlanOrderForTOS(OrderFlowContext orderFlowContext) {
      if (ObjectUtils.isNotEmpty(orderFlowContext.getOrder().getServiceManagement())
         && ObjectUtils.isNotEmpty(orderFlowContext.getOrder().getServiceManagement().getSubscriptions())) {
         CacheTableDataDTO orderConfigurations = this.cache.getCacheDetailsFromDBMap("COM_ORDER_TYPE_CONFIG", "ChangeSubscription");
         if (orderConfigurations == null) {
            throw new CommonException(HttpConstants.INTERNAL_SERVER_ERROR, "Unable to find definition for the order type: ChangeSubscription");
         }

         long orderId = SequenceGenerator.getSequencerInstance().nextId();
         OrderEntity orderEntity = new OrderEntity();
         Order order = orderFlowContext.getOrder();
         orderEntity.setOrderId(orderId);
         order.setState(OrderStateType.ACKNOWLEDGED);
         orderEntity.setDescription("Change Subscription Order");
         orderEntity.setExternalId(this.getExternalId(orderFlowContext));
         orderEntity.setOrderDate(new Date());
         if (order.getRequestedCompletionDate() != null) {
            orderEntity.setRequestedCompletionDate(Date.from(Instant.parse(order.getRequestedCompletionDate())));
         }

         this.findOrderStatus(orderFlowContext.isEnrichmentError(), orderFlowContext.getEnrichmentFailureReason(), orderEntity);
         orderEntity.setType("ChangeSubscription");
         orderEntity.setCreatedBy(this.getCreatedBy(order.getRelatedParty(), orderFlowContext.getUsername()));
         if (order.getProfile() != null) {
            if (StringUtils.isNotEmpty(order.getProfile().getGivenName()) && StringUtils.isNotEmpty(order.getProfile().getFamilyName())) {
               orderEntity.setCustomerName(order.getProfile().getGivenName().concat(" " + order.getProfile().getFamilyName()));
            } else if (ObjectUtils.isNotEmpty(order.getProfile().getPartyCharacteristic())) {
               Characteristic characteristic = order.getProfile()
                  .getPartyCharacteristic()
                  .stream()
                  .filter(
                     party -> StringUtils.isNotEmpty(party.getName()) && StringUtils.equalsAnyIgnoreCase(party.getName(), new CharSequence[]{"companyName"})
                  )
                  .findAny()
                  .orElse(null);
               if (characteristic != null) {
                  orderEntity.setCustomerName(characteristic.getValue());
               }
            }
         }

         orderEntity.setChannel(orderFlowContext.getChannel());
         orderEntity.setBatchId(orderFlowContext.getBatchId() != null ? Long.parseLong(orderFlowContext.getBatchId()) : null);
         orderEntity.setParentOrderId(Long.valueOf(order.getOrderId()));
         orderFlowContext.getAttributes().put("changePlanOrderId", String.valueOf(orderId));
         this.setOrderAttributesFromEnrichmentData(orderFlowContext, orderEntity);
         this.setAttributesFromRequest(orderFlowContext, orderEntity);
         this.saveOrder(orderEntity);
         orderEntity.setOrderId(Long.valueOf(order.getOrderId()));
      }
   }

   private void setStarterPackCustomerIds(OrderEntity orderEntity) {
      CacheTableDataDTO profileIdConfig = this.cache.getCacheDetailsFromDBMap("OM_APPLICATION_CONFIG", "StarterPackProfileId");
      CacheTableDataDTO accountIdConfig = this.cache.getCacheDetailsFromDBMap("OM_APPLICATION_CONFIG", "StarterPackAccountId");
      if (profileIdConfig != null) {
         orderEntity.setCustomerId((String)profileIdConfig.getNgTableData().get("CONFIG_VALUE"));
      }

      if (accountIdConfig != null) {
         orderEntity.setBillingAccountId((String)accountIdConfig.getNgTableData().get("CONFIG_VALUE"));
      }
   }

   protected void findOrderStatus(boolean isEnrichmentError, String enrichmentError, OrderEntity orderEntity) {
      if (isEnrichmentError) {
         orderEntity.setState(ProductOrderItemStateType.REJECTED.name());
         orderEntity.setStateReason(enrichmentError != null ? enrichmentError : "Failed to enrich the order");
      } else {
         orderEntity.setState(ProductOrderItemStateType.ACKNOWLEDGED.name());
      }
   }

   protected String getExternalId(OrderFlowContext orderFlowContext) {
      String externalId = MDC.get("traceId");
      if (orderFlowContext.getOrder().getExternalId() != null) {
         externalId = orderFlowContext.getOrder().getExternalId();
      } else if (orderFlowContext.getTraceId() != null) {
         externalId = orderFlowContext.getTraceId();
      }

      return externalId;
   }

   protected String getCreatedBy(List<RelatedParty> relatedParties, String ofcUserName) {
      String createdBy = "Admin";
      if (StringUtils.isNotEmpty(MDC.get("username"))) {
         createdBy = MDC.get("username");
      } else if (relatedParties != null) {
         RelatedParty seller = relatedParties.stream().filter(relatedParty -> "Seller".equalsIgnoreCase(relatedParty.getRole())).findFirst().orElse(null);
         if (seller != null) {
            createdBy = seller.getName();
         }
      } else if (ofcUserName != null) {
         createdBy = ofcUserName;
      }

      return createdBy;
   }

   protected void setOrderAttributesFromEnrichmentData(OrderFlowContext orderFlowContext, OrderEntity orderEntity) {
      if (orderFlowContext.getEnrichmentResults() != null) {
         LinkedHashMap<String, Object> enrichmentResults = orderFlowContext.getEnrichmentResults();
         if (enrichmentResults.containsKey("serviceInfo")) {
            LinkedHashMap serviceInfo = (LinkedHashMap)this.objectMapper.convertValue(enrichmentResults.get("serviceInfo"), LinkedHashMap.class);
            if (StringUtils.isEmpty(orderEntity.getServiceId()) && ObjectUtils.isNotEmpty(serviceInfo.get("serviceId"))) {
               orderEntity.setServiceId(serviceInfo.get("serviceId").toString());
            }

            if (StringUtils.equalsAnyIgnoreCase(orderFlowContext.getOrder().getOrderType(), new CharSequence[]{"TechnologyChange", "PlanUpgradeDowngrade"})) {
               long serviceCount = orderFlowContext.getOrder()
                  .getServiceManagement()
                  .getServiceGroups()
                  .stream()
                  .flatMap(group -> group.getServices().stream())
                  .count();
               if (serviceCount > 1L) {
                  orderEntity.setServiceId(null);
               }
            }

            if (StringUtils.isEmpty(orderEntity.getBillingAccountId()) && ObjectUtils.isNotEmpty(serviceInfo.get("accountId"))) {
               orderEntity.setBillingAccountId(serviceInfo.get("accountId").toString());
            }

            if (StringUtils.isEmpty(orderEntity.getCustomerId()) && ObjectUtils.isNotEmpty(serviceInfo.get("profileId"))) {
               orderEntity.setCustomerId(serviceInfo.get("profileId").toString());
            }

            if (StringUtils.isEmpty(orderEntity.getChargingPattern()) && ObjectUtils.isNotEmpty(serviceInfo.get("chargingPattern"))) {
               orderEntity.setChargingPattern(serviceInfo.get("chargingPattern").toString());
            }

            if (StringUtils.isEmpty(orderEntity.getNetworkType()) && ObjectUtils.isNotEmpty(serviceInfo.get("networkServiceId"))) {
               orderEntity.setNetworkType(serviceInfo.get("networkServiceId").toString());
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

            if (ObjectUtils.isNotEmpty(profileInfo.get("profileType"))) {
               orderEntity.setCategory(profileInfo.get("profileType").toString());
            }

            if (StringUtils.isEmpty(orderEntity.getTestIdentifier()) && ObjectUtils.isNotEmpty(profileInfo.get("testIdentifier"))) {
               orderEntity.setTestIdentifier(profileInfo.get("testIdentifier").toString());
            }
         }
      }
   }

   protected void setAttributesFromRequest(OrderFlowContext orderFlowContext, OrderEntity orderEntity) {
      Order order = orderFlowContext.getOrder();
      if (StringUtils.equalsAnyIgnoreCase(order.getOrderType(), new CharSequence[]{"ConnectionMigration"})) {
         orderEntity.setChargingPattern(orderFlowContext.getOrder().getServiceManagement().getDestinationConnectionType());
         if (order.getProfile() != null) {
            if (StringUtils.isNotEmpty(order.getProfile().getProfileId())) {
               orderEntity.setCustomerId(order.getProfile().getProfileId());
            }

            if (order.getProfile().getAccount() != null && StringUtils.isNotEmpty(order.getProfile().getAccount().getAccountId())) {
               orderEntity.setBillingAccountId(order.getProfile().getAccount().getAccountId());
            }
         }
      } else if (order.getContact() != null && StringUtils.isNotEmpty(order.getContact().getProfileId())) {
         orderEntity.setCustomerId(order.getContact().getProfileId());
         if (StringUtils.isNotEmpty(order.getContact().getAccountId())) {
            orderEntity.setBillingAccountId(order.getContact().getAccountId());
         }
      } else if (order.getProfileManagement() != null && StringUtils.isNotEmpty(order.getProfileManagement().getProfileId())) {
         orderEntity.setCustomerId(order.getProfileManagement().getProfileId());
      } else if (order.getPaymentPreference() != null && StringUtils.isNotEmpty(order.getPaymentPreference().getSubscriberLevel())) {
         if ("0".equals(order.getPaymentPreference().getSubscriberLevel())) {
            orderEntity.setCustomerId(order.getPaymentPreference().getSubscriberId());
         } else {
            orderEntity.setBillingAccountId(order.getPaymentPreference().getSubscriberId());
         }
      } else if (order.getIdentification() != null && StringUtils.isNotEmpty(order.getIdentification().getSubscriberLevel())) {
         if ("0".equals(order.getIdentification().getSubscriberLevel())) {
            orderEntity.setCustomerId(order.getIdentification().getSubscriberId());
         } else {
            orderEntity.setBillingAccountId(order.getIdentification().getSubscriberId());
         }
      } else if (order.getAccountManagement() != null && StringUtils.isNotEmpty(order.getAccountManagement().getAccountId())) {
         orderEntity.setBillingAccountId(order.getAccountManagement().getAccountId());
      } else if (ObjectUtils.isNotEmpty(order.getCustomerInfo())) {
         if (ObjectUtils.isNotEmpty(order.getCustomerInfo().getServiceId())) {
            orderEntity.setServiceId(order.getCustomerInfo().getServiceId());
         }

         if (ObjectUtils.isNotEmpty(order.getCustomerInfo().getGivenName())) {
            orderEntity.setCustomerName(order.getCustomerInfo().getGivenName());
         }
      } else if (order.getServiceManagement() != null) {
         if (StringUtils.isNotEmpty(order.getServiceManagement().getServiceId())) {
            orderEntity.setServiceId(order.getServiceManagement().getServiceId());
         }

         if (StringUtils.isNotEmpty(order.getServiceManagement().getDestinationAccountId())) {
            orderEntity.setBillingAccountId(order.getServiceManagement().getDestinationAccountId());
         }

         if (StringUtils.isNotEmpty(order.getServiceManagement().getDestinationProfileId())) {
            orderEntity.setCustomerId(order.getServiceManagement().getDestinationProfileId());
         }
      } else if (order.getVoucher() != null && StringUtils.isNotEmpty(order.getVoucher().getServiceId())) {
         orderEntity.setServiceId(order.getVoucher().getServiceId());
      } else if (order.getDocumentDetails() != null && StringUtils.isNotEmpty(order.getDocumentDetails().getSubscriberLevel())) {
         if ("0".equals(order.getDocumentDetails().getSubscriberLevel())) {
            orderEntity.setCustomerId(order.getDocumentDetails().getSubscriberId());
         } else if ("1".equals(order.getDocumentDetails().getSubscriberLevel())) {
            orderEntity.setBillingAccountId(order.getDocumentDetails().getSubscriberId());
         } else {
            orderEntity.setServiceId(order.getDocumentDetails().getSubscriberId());
         }
      } else if (order.getOrderItem() != null && !StringUtils.equalsAnyIgnoreCase("MpesaBundlePurchase", new CharSequence[]{order.getOrderType()})) {
         orderEntity.setServiceId(
            order.getOrderItem()
               .stream()
               .filter(item -> ObjectUtils.isNotEmpty(item) && ObjectUtils.isNotEmpty(item.getService()) && StringUtils.isNotEmpty(item.getService().getId()))
               .map(orderItem -> orderItem.getService().getId())
               .findAny()
               .get()
         );
      } else if (order.getOrderItem() != null && StringUtils.equalsAnyIgnoreCase("MpesaBundlePurchase", new CharSequence[]{order.getOrderType()})) {
         Characteristic itemCharacteristic = ((OrderItem)order.getOrderItem().get(0))
            .getItemCharacteristic()
            .stream()
            .filter(ic -> "beneficiary".equalsIgnoreCase(ic.getName()) && ic.getValue() != null)
            .findFirst()
            .orElse(null);
         orderEntity.setServiceId(itemCharacteristic.getValue());
      } else if (order.getProfile() != null) {
         if (StringUtils.isNotEmpty(order.getProfile().getProfileId())) {
            orderEntity.setCustomerId(order.getProfile().getProfileId());
         }

         if (order.getProfile().getAccount() != null
            && StringUtils.isNotEmpty(order.getProfile().getAccount().getAccountId())
            && StringUtils.isEmpty(orderEntity.getBillingAccountId())) {
            orderEntity.setBillingAccountId(order.getProfile().getAccount().getAccountId());
         }
      } else if (ObjectUtils.isNotEmpty(order.getAddress())) {
         if ("UpdateServiceAddress".equalsIgnoreCase(order.getOrderType())) {
            orderEntity.setServiceId(order.getAddress().stream().<String>map(Address::getSubscriberId).findAny().get());
         }

         if ("UpdateAccountAddress".equalsIgnoreCase(order.getOrderType())) {
            orderEntity.setBillingAccountId(order.getAddress().stream().<String>map(Address::getSubscriberId).findAny().get());
         }

         if ("UpdateProfileAddress".equalsIgnoreCase(order.getOrderType())) {
            orderEntity.setCustomerId(order.getAddress().stream().<String>map(Address::getSubscriberId).findAny().get());
         }
      }

      if (StringUtils.equalsAnyIgnoreCase("TerminateService", new CharSequence[]{orderFlowContext.getOrder().getOrderType()})) {
         String networkType = null;
         if (orderFlowContext.getEnrichmentResults() != null) {
            LinkedHashMap<String, Object> enrichmentResults = orderFlowContext.getEnrichmentResults();
            if (enrichmentResults.containsKey("serviceInfo")) {
               ServiceInfo serviceInfo = (ServiceInfo)this.objectMapper
                  .convertValue(orderFlowContext.getEnrichmentResults().get("serviceInfo"), ServiceInfo.class);
               if (ObjectUtils.isNotEmpty(serviceInfo.getNetworkServiceId())) {
                  networkType = serviceInfo.getNetworkServiceId();
                  if (StringUtils.equalsAnyIgnoreCase("1", new CharSequence[]{networkType})) {
                     orderEntity.setChargingPattern("2");
                  }
               }
            }
         }
      } else if (StringUtils.equalsAnyIgnoreCase("MoveToFWA", new CharSequence[]{orderFlowContext.getOrder().getOrderType()})) {
         orderEntity.setNetworkType("2");
      }
   }

   public MasterOrderService(
      final GetDataFromCache cache,
      final ObjectMapper objectMapper,
      final OrderRepository orderRepository,
      final NativeOrderRepository nativeOrderRepository,
      final ApplicationProperties applicationProperties
   ) {
      this.cache = cache;
      this.objectMapper = objectMapper;
      this.orderRepository = orderRepository;
      this.nativeOrderRepository = nativeOrderRepository;
      this.applicationProperties = applicationProperties;
   }
}
