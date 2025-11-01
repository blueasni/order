package in.co.sixdee.bss.com.ordercapture.service.decomposition;

import com.bazaarvoice.jolt.JsonUtils;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.jayway.jsonpath.DocumentContext;
import com.jayway.jsonpath.JsonPath;
import com.jayway.jsonpath.Predicate;
import in.co.sixdee.bss.com.ordercapture.config.exception.CommonException;
import in.co.sixdee.bss.com.ordercapture.config.util.constants.CacheConstants;
import in.co.sixdee.bss.com.ordercapture.model.OrderEntitiesHolder;
import in.co.sixdee.bss.com.ordercapture.persistence.primary.domain.OrderAttribute;
import in.co.sixdee.bss.common.cache.CacheTableDataDTO;
import in.co.sixdee.bss.common.cache.GetDataFromCache;
import in.co.sixdee.bss.common.util.CommonUtils;
import in.co.sixdee.bss.common.util.SequenceGenerator;
import in.co.sixdee.bss.om.model.dto.AdditionalChargesDTO;
import in.co.sixdee.bss.om.model.dto.OrderFlowContext;
import in.co.sixdee.bss.om.model.dto.order.Charge;
import in.co.sixdee.bss.om.model.dto.order.Order;
import in.co.sixdee.bss.om.model.dto.order.OrderItem;
import in.co.sixdee.bss.om.model.dto.order.OrderPayment;
import in.co.sixdee.bss.om.model.dto.order.OrderPrice;
import in.co.sixdee.bss.om.model.dto.order.ProductOfferingPriceRef;
import in.co.sixdee.bss.om.model.dto.order.ServiceGroups;
import in.co.sixdee.bss.om.model.dto.order.Subscription;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import net.minidev.json.JSONObject;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;

@Service
public class OrderAttributesProcessor {
   private static final Logger log = LogManager.getLogger(OrderAttributesProcessor.class);
   protected final ObjectMapper objectMapper;
   protected final GetDataFromCache cache;

   protected void createTOSChangePlanOrderAttributes(
      OrderFlowContext orderFlowContext, OrderEntitiesHolder orderEntitiesHolder, String level, String orderType, String orderId, String subOrderId
   ) {
      ArrayList<CacheTableDataDTO> orderAttributesConfig = this.cache.getCacheDetailsFromDBMapAryList("COM_ORDER_ATTRIBUTES_CONFIG", orderType + "_" + level);
      if (orderAttributesConfig == null) {
         log.info("No attribute configuration found for the order type {} and level {}", orderType, level);
      } else {
         this.createDynamicAdditionalDetails(orderFlowContext, orderEntitiesHolder, orderId, subOrderId, orderAttributesConfig, null);
      }
   }

   protected void createOnboardingOrderAttributes(OrderFlowContext orderFlowContext, OrderEntitiesHolder orderEntitiesHolder, String level, String subscription) {
      String orderType = orderFlowContext.getOrder().getOrderType();
      String orderId = orderFlowContext.getOrder().getOrderId();
      if (ObjectUtils.isEmpty(orderEntitiesHolder.getOrderAttribute())) {
         this.setAttributesFromPayload(orderFlowContext, orderEntitiesHolder);
      }

      ArrayList<CacheTableDataDTO> orderAttributesConfig = this.cache.getCacheDetailsFromDBMapAryList("COM_ORDER_ATTRIBUTES_CONFIG", orderType + "_" + level);
      if (orderAttributesConfig == null) {
         log.info("No attribute configuration found for the order type {} and level {}", orderType, level);
      } else {
         String subOrderId = "2".equalsIgnoreCase(level) ? (String)orderFlowContext.getAttributes().get("subOrderId") : "0";
         this.createDynamicAdditionalDetails(orderFlowContext, orderEntitiesHolder, orderId, subOrderId, orderAttributesConfig, subscription);
      }
   }

   protected void setAirFiberParams(OrderFlowContext orderFlowContext) {
      boolean isUpfront = false;
      ArrayList<Subscription> subscriptions = new ArrayList<>();
      List<AdditionalChargesDTO> additionalCharges = (List<AdditionalChargesDTO>)(ObjectUtils.isNotEmpty(orderFlowContext.getOrder().getPayment())
            && ObjectUtils.isNotEmpty(orderFlowContext.getOrder().getPayment().getAdditionalCharges())
         ? orderFlowContext.getOrder().getPayment().getAdditionalCharges()
         : new ArrayList<>());
      List<ServiceGroups> serviceGroups = null;
      if (StringUtils.equalsAnyIgnoreCase(orderFlowContext.getOrder().getOrderType(), new CharSequence[]{"TechnologyChange", "PlanUpgradeDowngrade"})) {
         serviceGroups = orderFlowContext.getOrder().getServiceManagement().getServiceGroups();
      } else {
         serviceGroups = orderFlowContext.getOrder().getProfile().getAccount().getServiceGroups();
      }

      for (ServiceGroups group : serviceGroups) {
         if (ObjectUtils.isNotEmpty(group.getSubscriptions())) {
            subscriptions.addAll(group.getSubscriptions());
         }

         for (in.co.sixdee.bss.om.model.dto.order.Service service : group.getServices()) {
            if (ObjectUtils.isNotEmpty(service.getSubscriptions())) {
               subscriptions.addAll(service.getSubscriptions());
            }
         }
      }

      if (ObjectUtils.isNotEmpty(orderFlowContext.getOrder().getPayment())) {
         isUpfront = this.setCharges(subscriptions, additionalCharges, orderFlowContext.getOrder().getPayment());
      } else {
         OrderPayment payment = new OrderPayment();
         payment.setAmount(String.valueOf(new BigDecimal(0)));
         isUpfront = this.setCharges(subscriptions, additionalCharges, payment);
         if (isUpfront) {
            payment.setUpfrontPayment("true");
            payment.setPaymentChannel("shop");
            orderFlowContext.getOrder().setPayment(payment);
         }
      }

      orderFlowContext.getAttributes().put("isPaymentCallReqd", String.valueOf(isUpfront));
   }

   private boolean setCharges(List<Subscription> subscriptions, List<AdditionalChargesDTO> additionalCharges, OrderPayment payment) {
      BigDecimal paymentAmount = new BigDecimal(payment.getAmount());
      boolean isUpfront = false;
      if (ObjectUtils.isNotEmpty(subscriptions)) {
         for (Subscription sub : subscriptions) {
            if (ObjectUtils.isNotEmpty(sub.getCharacteristics())) {
               isUpfront = sub.getCharacteristics()
                  .stream()
                  .anyMatch(
                     character -> ObjectUtils.isNotEmpty(character.getName())
                           && ObjectUtils.isNotEmpty(character.getValue())
                           && character.getName().equalsIgnoreCase("paymentMode")
                           && character.getValue().equalsIgnoreCase("upfront")
                  );
            }

            if (isUpfront && ObjectUtils.isNotEmpty(sub.getCharges())) {
               for (Charge charge : sub.getCharges()) {
                  AdditionalChargesDTO additionalCharge = new AdditionalChargesDTO();
                  additionalCharge.setChargeType(StringUtils.isNotEmpty(charge.getChargeDesc()) ? charge.getChargeDesc() : "airFiberCharge");
                  additionalCharge.setAmount(charge.getAmount());
                  additionalCharges.add(additionalCharge);
                  paymentAmount = paymentAmount.add(new BigDecimal(additionalCharge.getAmount()));
               }
            }
         }
      }

      if (isUpfront) {
         payment.setAmount(String.valueOf(paymentAmount));
         payment.setAdditionalCharges(additionalCharges);
      }

      return isUpfront;
   }

   protected void createOrderAttributes(OrderFlowContext orderFlowContext, OrderEntitiesHolder orderEntitiesHolder, String level) {
      String orderType = orderFlowContext.getOrder().getOrderType();
      String orderId = orderFlowContext.getOrder().getOrderId();
      if (ObjectUtils.isEmpty(orderEntitiesHolder.getOrderAttribute())) {
         this.setAttributesFromPayload(orderFlowContext, orderEntitiesHolder);
      }

      ArrayList<CacheTableDataDTO> orderAttributesConfig = this.cache.getCacheDetailsFromDBMapAryList("COM_ORDER_ATTRIBUTES_CONFIG", orderType + "_" + level);
      if (orderAttributesConfig == null) {
         log.info("No attribute configuration found for the order type {} and level {}", orderType, level);
      } else {
         String subOrderId = "2".equalsIgnoreCase(level) ? (String)orderFlowContext.getAttributes().get("subOrderId") : "0";
         this.createDynamicAdditionalDetails(orderFlowContext, orderEntitiesHolder, orderId, subOrderId, orderAttributesConfig, null);
      }
   }

   protected void createGiftingOrderAttributes(OrderFlowContext orderFlowContext, OrderEntitiesHolder orderEntitiesHolder, String level, OrderItem orderItem) {
      String orderType = orderFlowContext.getOrder().getOrderType();
      String orderId = orderFlowContext.getOrder().getOrderId();
      if (ObjectUtils.isEmpty(orderEntitiesHolder.getOrderAttribute())) {
         this.setAttributesFromPayload(orderFlowContext, orderEntitiesHolder);
      }

      ArrayList<CacheTableDataDTO> orderAttributesConfig = this.cache.getCacheDetailsFromDBMapAryList("COM_ORDER_ATTRIBUTES_CONFIG", orderType + "_" + level);
      if (orderAttributesConfig == null) {
         log.info("No attribute configuration found for the order type {} and level {}", orderType, level);
      } else {
         String subOrderId = "2".equalsIgnoreCase(level) ? (String)orderFlowContext.getAttributes().get("subOrderId") : "0";
         this.createGiftingDynamicAdditionalDetails(orderFlowContext, orderEntitiesHolder, orderId, subOrderId, orderAttributesConfig, null, orderItem);
      }
   }

   protected void createDynamicAdditionalDetails(
      OrderFlowContext orderFlowContext,
      OrderEntitiesHolder orderEntitiesHolder,
      String orderId,
      String subOrderId,
      List<CacheTableDataDTO> dynamicAttributeConfigs,
      String subscriptions
   ) {
      try {
         if (orderFlowContext.getOrder().getOrderType().equalsIgnoreCase("BookDeposit")) {
            orderFlowContext.getOrder().getDeposit().setAmount(orderFlowContext.getOrder().getDeposit().getDepositAmount());
         }

         DocumentContext ctx = JsonPath.parse(JsonUtils.jsonToObject(this.objectMapper.writeValueAsString(orderFlowContext)));
         String attrValue = null;
         String type = null;

         for (CacheTableDataDTO dynamicAttributeConfig : dynamicAttributeConfigs) {
            String key = (String)dynamicAttributeConfig.getNgTableData().get(CacheConstants.CacheFields.KEY_ID.name());
            String usage = (String)dynamicAttributeConfig.getNgTableData().get(CacheConstants.CacheFields.ATTRIBUTE_USAGE.name());
            if ("Gifting,AddSubscription,AddVasSubscription,CancelSubscription,SuspendSubscription,ResumeSubscription,MpesaBundlePurchase"
                  .contains(orderFlowContext.getOrder().getOrderType())
               && "subscriptions".equals(key)) {
               type = "List";
               attrValue = this.createSubscriptionsFromTMF(orderFlowContext);
            } else if (StringUtils.containsAnyIgnoreCase(
                  orderFlowContext.getOrder().getOrderType(),
                  new CharSequence[]{"Onboarding", "AddService", "AddServiceToNewAccount", "PlanUpgradeDowngrade", "TechnologyChange", "TransferOfServiceBulk"}
               )
               && "subscriptions".equals(key)) {
               type = "List";
               attrValue = subscriptions;
            } else {
               attrValue = this.createGenericAttributes(dynamicAttributeConfig, orderFlowContext, ctx);
               type = (String)orderFlowContext.getAttributes().get("attrType");
            }

            if (attrValue != null) {
               this.createAttribute(type, key, usage, attrValue, orderId, subOrderId, orderFlowContext.getUsername(), orderEntitiesHolder);
            }
         }

         orderFlowContext.getAttributes().remove("attrType");
      } catch (Exception var14) {
         log.error("Exception occurred ", var14);
         throw new CommonException("Json path configured is in correct for the orderType " + orderFlowContext.getOrder().getOrderType());
      }
   }

   protected void createGiftingDynamicAdditionalDetails(
      OrderFlowContext orderFlowContext,
      OrderEntitiesHolder orderEntitiesHolder,
      String orderId,
      String subOrderId,
      List<CacheTableDataDTO> dynamicAttributeConfigs,
      String subscriptions,
      OrderItem orderItem
   ) {
      try {
         if (orderFlowContext.getOrder().getOrderType().equalsIgnoreCase("BookDeposit")) {
            orderFlowContext.getOrder().getDeposit().setAmount(orderFlowContext.getOrder().getDeposit().getDepositAmount());
         }

         DocumentContext ctx = JsonPath.parse(JsonUtils.jsonToObject(this.objectMapper.writeValueAsString(orderFlowContext)));
         String attrValue = null;
         String type = null;

         for (CacheTableDataDTO dynamicAttributeConfig : dynamicAttributeConfigs) {
            String key = (String)dynamicAttributeConfig.getNgTableData().get(CacheConstants.CacheFields.KEY_ID.name());
            String usage = (String)dynamicAttributeConfig.getNgTableData().get(CacheConstants.CacheFields.ATTRIBUTE_USAGE.name());
            if ("Gifting".contains(orderFlowContext.getOrder().getOrderType()) && "subscriptions".equals(key)) {
               type = "List";
               attrValue = this.createGiftingSubscriptionsFromTMF(orderItem);
            } else {
               attrValue = this.createGenericAttributes(dynamicAttributeConfig, orderFlowContext, ctx);
               type = (String)orderFlowContext.getAttributes().get("attrType");
            }

            if (attrValue != null) {
               this.createAttribute(type, key, usage, attrValue, orderId, subOrderId, orderFlowContext.getUsername(), orderEntitiesHolder);
            }
         }

         orderFlowContext.getAttributes().remove("attrType");
      } catch (Exception var15) {
         log.error("Exception occurred ", var15);
         throw new CommonException("Json path configured is in correct for the orderType " + orderFlowContext.getOrder().getOrderType());
      }
   }

   private void createAttribute(
      String type, String key, String usage, String attrValue, String orderId, String subOrderId, String username, OrderEntitiesHolder orderEntitiesHolder
   ) {
      OrderAttribute orderAttribute = new OrderAttribute();
      orderAttribute.setId(SequenceGenerator.getSequencerInstance().nextId());
      orderAttribute.setType(type);
      orderAttribute.setKey(key);
      orderAttribute.setAttributeUsage(usage);
      orderAttribute.setValue(attrValue);
      orderAttribute.setCreatedBy(username != null ? username : "admin");
      orderAttribute.setOrderId(Long.valueOf(orderId));
      orderAttribute.setSubOrderId(Long.valueOf(subOrderId));
      orderEntitiesHolder.getOrderAttribute().add(orderAttribute);
   }

   private String createGenericAttributes(CacheTableDataDTO dynamicAttributeConfig, OrderFlowContext orderFlowContext, DocumentContext ctx) {
      String path = (String)dynamicAttributeConfig.getNgTableData().get("JSON_PATH");
      String key = (String)dynamicAttributeConfig.getNgTableData().get(CacheConstants.CacheFields.KEY_ID.name());
      if (Objects.nonNull(orderFlowContext.getAttributes().get("currentIteration"))
         && CommonUtils.INSTANCE.validateField(path)
         && path.contains("#currentIteration")) {
         path = path.replace("#currentIteration", (CharSequence)orderFlowContext.getAttributes().get("currentIteration"));
      }

      if (Objects.nonNull(orderFlowContext.getAttributes().get("groupIteration"))
         && CommonUtils.INSTANCE.validateField(path)
         && path.contains("#groupIteration")) {
         path = path.replace("#groupIteration", (CharSequence)orderFlowContext.getAttributes().get("groupIteration"));
      }

      Object value = null;
      String attrValue = null;
      String type = null;
      if (CommonUtils.INSTANCE.validateField((String)orderFlowContext.getAttributes().get(path))) {
         attrValue = (String)orderFlowContext.getAttributes().get(path);
         type = "String";
      } else {
         try {
            value = ctx.read(path, new Predicate[0]);
         } catch (Exception var10) {
            log.warn(" unable to find attribute from the path  {}", path);
            return null;
         }

         if (ObjectUtils.isNotEmpty(value)) {
            if (value instanceof JsonObject || value instanceof JSONObject || value instanceof LinkedHashMap) {
               type = "Object";
               attrValue = JsonUtils.toJsonString(value);
            } else if (value instanceof JsonArray || value instanceof ArrayList || value instanceof List) {
               type = "List";
               attrValue = JsonUtils.toJsonString(value);
               if (orderFlowContext.getOrder().getOrderType().equalsIgnoreCase("Gifting")
                  || StringUtils.containsAnyIgnoreCase(
                        orderFlowContext.getOrder().getOrderType(), new CharSequence[]{"AddService", "AddServiceToNewAccount", "Onboarding", "Relocation"}
                     )
                     && (
                        key.equalsIgnoreCase("iccid")
                           || key.equalsIgnoreCase("imsi")
                           || key.equalsIgnoreCase("testIdentifier")
                           || key.equalsIgnoreCase("installationCharge")
                     )
                  || orderFlowContext.getOrder().getOrderType().equalsIgnoreCase("CancelSubscription") && key.equalsIgnoreCase("SUBSCRIPTION_ID")) {
                  type = "String";
                  attrValue = String.valueOf(value).replace("[", "").replace("]", "").replaceAll("\\s", "");
               }
            } else if (value instanceof String
               || value instanceof Integer
               || value instanceof Double
               || value instanceof Float
               || value instanceof Long
               || value instanceof Boolean
               || value instanceof Character) {
               type = "String";
               attrValue = String.valueOf(value);
            }
         }
      }

      if (type != null) {
         orderFlowContext.getAttributes().put("attrType", type);
      }

      return attrValue;
   }

   private String createSubscriptionsFromTMF(OrderFlowContext orderFlowContext) {
      ArrayList<Subscription> subscriptions = new ArrayList<>();

      for (OrderItem orderItem : orderFlowContext.getOrder().getOrderItem()) {
         if (orderItem.getProductOffering() != null && orderItem.getProductOffering().getSubscription() != null) {
            Subscription subIncoming = orderItem.getProductOffering().getSubscription();
            Subscription subscription = new Subscription();
            subscription.setPlanId(subIncoming.getPlanId());
            subscription.setPlanName(subIncoming.getPlanName());
            subscription.setPlanDesc(subIncoming.getPlanDesc());
            subscription.setPlanType(subIncoming.getPlanType());
            subscription.setAutoRenewal(subIncoming.getAutoRenewal());
            if (orderItem.getItemPrice() != null) {
               ArrayList<Charge> charges = new ArrayList<>();

               for (OrderPrice price : orderItem.getItemPrice()) {
                  if (price.getProductOfferingPrice() != null) {
                     Charge charge = new Charge();
                     ProductOfferingPriceRef poPrice = price.getProductOfferingPrice();
                     charge.setChargeId(poPrice.getId());
                     charge.setChargeName(poPrice.getName());
                     charge.setChargeFactor(poPrice.getChargeFactor());
                     charge.setChargeCategory(poPrice.getChargeCategory());
                     charge.setChargeCode(poPrice.getChargeCode());
                     charge.setChargeType(poPrice.getChargeType());
                     charge.setAmount(String.valueOf(price.getPrice().getTotalAmount().getValue()));
                     charges.add(charge);
                  }
               }

               subscription.setCharges(charges);
            }

            subscriptions.add(subscription);
         }
      }

      return this.serializeSubscriptionsintoString(subscriptions);
   }

   private String createGiftingSubscriptionsFromTMF(OrderItem orderItem) {
      ArrayList<Subscription> subscriptions = new ArrayList<>();
      if (orderItem.getProductOffering() != null && orderItem.getProductOffering().getSubscription() != null) {
         Subscription subIncoming = orderItem.getProductOffering().getSubscription();
         Subscription subscription = new Subscription();
         subscription.setPlanId(subIncoming.getPlanId());
         subscription.setPlanName(subIncoming.getPlanName());
         subscription.setPlanDesc(subIncoming.getPlanDesc());
         subscription.setPlanType(subIncoming.getPlanType());
         subscription.setAutoRenewal(subIncoming.getAutoRenewal());
         if (orderItem.getItemPrice() != null) {
            ArrayList<Charge> charges = new ArrayList<>();

            for (OrderPrice price : orderItem.getItemPrice()) {
               if (price.getProductOfferingPrice() != null) {
                  Charge charge = new Charge();
                  ProductOfferingPriceRef poPrice = price.getProductOfferingPrice();
                  charge.setChargeId(poPrice.getId());
                  charge.setChargeName(poPrice.getName());
                  charge.setChargeFactor(poPrice.getChargeFactor());
                  charge.setChargeCategory(poPrice.getChargeCategory());
                  charge.setChargeCode(poPrice.getChargeCode());
                  charge.setChargeType(poPrice.getChargeType());
                  charge.setAmount(String.valueOf(price.getPrice().getTotalAmount().getValue()));
                  charges.add(charge);
               }
            }

            subscription.setCharges(charges);
         }

         subscriptions.add(subscription);
      }

      return this.serializeSubscriptionsintoString(subscriptions);
   }

   protected String serializeSubscriptionsintoString(List<Subscription> subscriptions) {
      String subscription = "";
      if (!subscriptions.isEmpty()) {
         try {
            subscription = this.objectMapper.writeValueAsString(subscriptions);
         } catch (Exception var4) {
            log.error("Exception occurred while serializing subscriptions", var4);
         }
      }

      return subscription;
   }

   private void setAttributesFromPayload(OrderFlowContext orderFlowContext, OrderEntitiesHolder orderEntitiesHolder) {
      Order orderPayload = orderFlowContext.getOrder();
      BigDecimal depositAmount = null;
      if (ObjectUtils.isNotEmpty(orderPayload.getPayment())) {
         if (StringUtils.isNotEmpty(orderPayload.getPayment().getTotalDeposit())) {
            depositAmount = new BigDecimal(orderPayload.getPayment().getTotalDeposit());
            if (depositAmount.compareTo(BigDecimal.ZERO) != 1) {
               if (StringUtils.equalsAnyIgnoreCase(
                     orderFlowContext.getOrder().getOrderType(), new CharSequence[]{"TechnologyChange", "PlanUpgradeDowngrade", "TransferOfServiceBulk"}
                  )
                  || "Onboarding,AddService,AddServiceToNewAccount,Batch-Parent-Onboarding,Batch-Parent-AddService,Batch-Parent-AddServiceToNewAccount"
                        .contains(orderFlowContext.getOrder().getOrderType())
                     && StringUtils.isNotEmpty(orderPayload.getPayment().getAmount())) {
                  orderEntitiesHolder.getOrderAttribute()
                     .add(this.createPaymentAttribute(orderPayload.getPayment().getAmount(), "paymentAmount", "internal", orderFlowContext));
               }
            } else if ((
                  !ObjectUtils.isNotEmpty(orderPayload.getPayment().getPaymentChannel())
                     || !orderPayload.getPayment().getPaymentChannel().equalsIgnoreCase("shop")
               )
               && !ObjectUtils.isEmpty(orderPayload.getPayment().getPaymentChannel())) {
               orderEntitiesHolder.getOrderAttribute()
                  .add(this.createPaymentAttribute(orderFlowContext.getOrder().getPayment().getTotalDeposit(), "depositAmount", "internal", orderFlowContext));
               orderEntitiesHolder.getOrderAttribute()
                  .add(this.createPaymentAttribute(orderPayload.getPayment().getAmount(), "paymentAmount", "internal", orderFlowContext));
            } else {
               this.calculatePaymentAmount(depositAmount, orderPayload.getPayment().getAmount(), orderEntitiesHolder, orderFlowContext);
            }
         } else if (StringUtils.equalsAnyIgnoreCase(
               orderFlowContext.getOrder().getOrderType(), new CharSequence[]{"TechnologyChange", "PlanUpgradeDowngrade", "TransferOfServiceBulk"}
            )
            || "Onboarding,AddService,AddServiceToNewAccount,Batch-Parent-Onboarding,Batch-Parent-AddService,Batch-Parent-AddServiceToNewAccount"
                  .contains(orderFlowContext.getOrder().getOrderType())
               && StringUtils.isNotEmpty(orderPayload.getPayment().getAmount())) {
            orderEntitiesHolder.getOrderAttribute()
               .add(this.createPaymentAttribute(orderPayload.getPayment().getAmount(), "paymentAmount", "internal", orderFlowContext));
         }

         if (StringUtils.isNotEmpty(orderPayload.getPayment().getOrderCharges())) {
            BigDecimal orderCharge = new BigDecimal(orderPayload.getPayment().getOrderCharges());
            if (orderCharge.compareTo(BigDecimal.ZERO) == 1) {
               orderFlowContext.getOrder().getPayment().setUpfrontCallReq("true");
            }
         }
      }
   }

   private void calculatePaymentAmount(BigDecimal depositAmount, String amount, OrderEntitiesHolder orderEntitiesHolder, OrderFlowContext orderFlowContext) {
      BigDecimal paymentAmount = new BigDecimal(amount);
      if (paymentAmount.compareTo(BigDecimal.ZERO) == 1) {
         if (paymentAmount.compareTo(depositAmount) == 1) {
            paymentAmount = paymentAmount.subtract(depositAmount);
            orderEntitiesHolder.getOrderAttribute()
               .add(this.createPaymentAttribute(orderFlowContext.getOrder().getPayment().getTotalDeposit(), "depositAmount", "internal", orderFlowContext));
            orderEntitiesHolder.getOrderAttribute()
               .add(this.createPaymentAttribute(String.valueOf(paymentAmount), "paymentAmount", "internal", orderFlowContext));
            orderFlowContext.getAttributes().put("paymentAmount", String.valueOf(paymentAmount));
         } else if (paymentAmount.compareTo(depositAmount) == 0) {
            orderEntitiesHolder.getOrderAttribute()
               .add(this.createPaymentAttribute(orderFlowContext.getOrder().getPayment().getTotalDeposit(), "depositAmount", "internal", orderFlowContext));
         }
      } else if (!orderFlowContext.getAttributes().containsKey("paymentAmount")) {
         orderFlowContext.getAttributes().put("paymentAmount", "0");
      }
   }

   protected OrderAttribute createPaymentAttribute(String amount, String name, String usage, OrderFlowContext orderFlowContext) {
      OrderAttribute orderAttribute = new OrderAttribute();
      orderAttribute.setId(SequenceGenerator.getSequencerInstance().nextId());
      orderAttribute.setType("String");
      orderAttribute.setKey(name);
      orderAttribute.setAttributeUsage(usage);
      orderAttribute.setValue(amount);
      orderAttribute.setCreatedBy(orderFlowContext.getUsername() != null ? orderFlowContext.getUsername() : "admin");
      orderAttribute.setOrderId(Long.valueOf(orderFlowContext.getOrder().getOrderId()));
      orderAttribute.setSubOrderId(0L);
      return orderAttribute;
   }

   public OrderAttributesProcessor(final ObjectMapper objectMapper, final GetDataFromCache cache) {
      this.objectMapper = objectMapper;
      this.cache = cache;
   }
}
