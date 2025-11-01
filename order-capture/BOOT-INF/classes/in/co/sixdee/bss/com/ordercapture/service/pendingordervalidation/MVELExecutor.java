package in.co.sixdee.bss.com.ordercapture.service.pendingordervalidation;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import in.co.sixdee.bss.com.ordercapture.config.exception.PendingOrderValidationFailedException;
import in.co.sixdee.bss.com.ordercapture.config.util.constants.CacheConstants;
import in.co.sixdee.bss.com.ordercapture.persistence.primary.domain.OrderAttribute;
import in.co.sixdee.bss.com.ordercapture.persistence.primary.repository.OrderAttributeRepository;
import in.co.sixdee.bss.common.cache.CacheTableDataDTO;
import in.co.sixdee.bss.common.cache.GetDataFromCache;
import in.co.sixdee.bss.common.constants.ApiConstants.HttpConstants;
import in.co.sixdee.bss.common.core.CommonException;
import in.co.sixdee.bss.common.core.PendingOrders;
import in.co.sixdee.bss.common.util.CommonUtils;
import in.co.sixdee.bss.om.model.dto.OrderFlowContext;
import in.co.sixdee.bss.om.model.dto.order.Characteristic;
import in.co.sixdee.bss.om.model.dto.order.OrderItem;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import org.apache.commons.lang3.BooleanUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mvel2.MVEL;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

@Service
@Scope("prototype")
public class MVELExecutor {
   private static final Logger log = LogManager.getLogger(MVELExecutor.class);
   protected static Map<String, Serializable> expressionMap = new ConcurrentHashMap<>();
   @Autowired
   private GetDataFromCache cache;
   private List<CacheTableDataDTO> conditionList = null;
   @PersistenceContext
   EntityManager entityManager;
   @Autowired
   GetPendingBatchOrderDetailsService pendingBatchOrderDetails;
   @Autowired
   protected OrderAttributeRepository orderAttributeRepository;

   private static Serializable getExpression(String rule) {
      return MVEL.compileExpression(rule);
   }

   public boolean checkEligibility(
      JsonPathParser requestParser,
      JsonObject requestObject,
      Map<String, Object> requestMap,
      String order_type,
      String eligibility_type,
      OrderFlowContext orderFlowContext
   ) {
      List<String[]> entries = null;
      String input = null;
      String ruleID = null;
      String eligibleErrorCodes = null;
      CacheTableDataDTO ngTableDataDTO = null;
      Map<String, List<String[]>> ruleData = null;
      List<String[]> pendingOrderIds = new ArrayList<>();
      String pendingOrderId = "";
      new ArrayList();
      boolean batchPendingValReq = false;

      try {
         CacheTableDataDTO appConfig = this.cache
            .getCacheDetailsFromDBMap(CacheConstants.CacheKeys.OM_APPLICATION_CONFIG.name(), "BATCH_COMMON_ORDER_PENDING_VALIDATION_REQ");
         if (ObjectUtils.isNotEmpty(appConfig)) {
            batchPendingValReq = BooleanUtils.toBoolean((String)appConfig.getNgTableData().get(CacheConstants.CacheFields.CONFIG_VALUE.name()));
         }

         this.conditionList = this.getConditionList(order_type, eligibility_type);
         if (ObjectUtils.isEmpty(this.conditionList)) {
            throw new CommonException("No configurations found for order type " + order_type + " and eligibility type " + eligibility_type);
         }

         Map<String, List<String[]>> var36 = new HashMap();

         for (CacheTableDataDTO condition : this.conditionList) {
            ruleID = (String)condition.getNgTableData().get("RULE_ID");
            eligibleErrorCodes = (String)condition.getNgTableData().get("ELIGIBLE_ERROR_CODES");
            if (CommonUtils.INSTANCE.validateField(ruleID)) {
               entries = (List<String[]>)var36.get(ruleID);
               if (entries == null) {
                  ngTableDataDTO = this.cache.getCacheDetailsFromDBMap(CacheConstants.CacheKeys.COM_ORDER_ELIGIBILITY_RULES.name(), ruleID);
                  if (ngTableDataDTO == null) {
                     throw new CommonException("Rule not found for condition id " + (String)condition.getNgTableData().get("ID"));
                  }

                  if (!((String)ngTableDataDTO.getNgTableData().get("TYPE")).equals("SQL")) {
                     throw new CommonException("Rule type " + (String)ngTableDataDTO.getNgTableData().get("TYPE") + " not proper");
                  }

                  input = this.format(requestParser, this.conditionList, ngTableDataDTO, requestMap);
                  entries = this.executeSQL(input);
                  List<String[]> pendingOrders = this.skipPendingOrderValidationForConfiguredErrorCodes(eligibleErrorCodes, entries);
                  pendingOrders = this.additionalPendingOrderValidation(pendingOrders, orderFlowContext);
                  entries = pendingOrders;
                  if (batchPendingValReq) {
                     entries = this.pendingBatchOrderDetails.checkBatchOrderEligibility(pendingOrders, orderFlowContext);
                  }

                  var36.put(ruleID, entries);
                  entries = (List<String[]>)var36.get(ruleID);
               }
            }

            boolean result = false;
            Map<String, Object> args = new HashMap<>();
            args.put("requestParser", requestParser);
            args.put("requestObject", requestObject);
            args.put("requestMap", requestMap);
            args.put("pendingOrderIds", pendingOrderIds);
            if (condition.getNgTableData().get("CONDITION_INFO") != null) {
               input = "CONDITION_" + (String)condition.getNgTableData().get("ID");
               args.put("resultSet", entries);
               result = executeExpression(input, (String)condition.getNgTableData().get("CONDITION_INFO"), args, false);
               log.info("Condition=" + input + "|Result=" + result);
            }

            if (condition.getNgTableData().get("ACTION_INFO") != null) {
               input = "ACTION_" + (String)condition.getNgTableData().get("ID");
               args.put("result", result);
               result = executeExpression(input, (String)condition.getNgTableData().get("ACTION_INFO"), args, false);
               log.info("Action=" + input + "|Result=" + result);
            }

            if (!result && pendingOrderIds != null) {
               throw new PendingOrderValidationFailedException(
                  HttpConstants.PENDING_ORDER_VAL_FAILURE.getCode(),
                  HttpConstants.PENDING_ORDER_VAL_FAILURE.getDesc(),
                  this.createPendingOrderList(pendingOrderIds)
               );
            }

            entries = null;
         }
      } finally {
         ngTableDataDTO = null;
         entries = null;
         ruleData = null;
      }

      return true;
   }

   private List<String[]> skipPendingOrderValidationForConfiguredErrorCodes(String eligibleErrorCodes, List<String[]> entries) {
      new ArrayList();
      List<String[]> dbEntries = entries;
      if (StringUtils.isNotEmpty(eligibleErrorCodes)) {
         List<String> errorCodes = Arrays.asList(eligibleErrorCodes.split(","));
         if (ObjectUtils.isNotEmpty(errorCodes)) {
            entries = new ArrayList<>();

            for (Object[] entry : dbEntries) {
               boolean pendingOrder = true;
               String[] entryArray = Arrays.stream(entry).map(Object::toString).toArray(String[]::new);
               if (entryArray.length >= 4) {
                  String[] errorMsg = entryArray[3].split("::");
                  if (errorMsg.length == 3) {
                     for (String errorCode : errorCodes) {
                        String[] errorConfigs = errorCode.split("\\|");
                        if (errorConfigs.length == 2
                           && pendingOrder
                           && errorConfigs[0].equalsIgnoreCase(errorMsg[0].trim())
                           && errorConfigs[1].equalsIgnoreCase(errorMsg[2].trim())) {
                           pendingOrder = false;
                           break;
                        }
                     }

                     if (pendingOrder) {
                        entries.add(entryArray);
                     }
                  } else {
                     entries.add(entryArray);
                     log.info("Could not find thrid party system form error message, considering order {} for pending order validation", entryArray[0]);
                  }
               }
            }
         }
      }

      return entries;
   }

   protected static boolean executeExpression(String name, String rule, Map<String, Object> args, boolean isLoadRequired) {
      Serializable expression = null;
      if (isLoadRequired) {
         if (expressionMap.get(name) == null) {
            synchronized (expressionMap) {
               if (expressionMap.get(name) == null) {
                  boolean isLoaded = false;
                  expression = getExpression(rule);
                  if (expression != null) {
                     expressionMap.put(name, expression);
                     isLoaded = true;
                  }

                  log.info("Expression Name->" + name + "|isLoaded->" + isLoaded);
               }
            }
         }

         expression = expressionMap.get(name);
      } else {
         expression = getExpression(rule);
      }

      return (Boolean)MVEL.executeExpression(expression, args);
   }

   private List<CacheTableDataDTO> sortAndGet(String eligibility_type) {
      List<CacheTableDataDTO> sortedList = new ArrayList<>();
      if (CommonUtils.INSTANCE.validateField(eligibility_type)) {
         for (CacheTableDataDTO ngTableDataDTO : this.conditionList) {
            if (ngTableDataDTO.getNgTableData().get("ELIGIBILITY_TYPE") != null
               && ((String)ngTableDataDTO.getNgTableData().get("ELIGIBILITY_TYPE")).equals(eligibility_type)) {
               sortedList.add(ngTableDataDTO);
            }
         }
      } else {
         for (CacheTableDataDTO ngTableDataDTOx : this.conditionList) {
            if (StringUtils.isNotEmpty((CharSequence)ngTableDataDTOx.getNgTableData().get("ELIGIBILITY_TYPE"))) {
               sortedList.add(ngTableDataDTOx);
            }
         }
      }

      Collections.sort(sortedList, new Comparator<CacheTableDataDTO>() {
         public int compare(CacheTableDataDTO d1, CacheTableDataDTO d2) {
            int p1 = Integer.parseInt((String)d1.getNgTableData().get("PRIORITY"));
            int p2 = Integer.parseInt((String)d2.getNgTableData().get("PRIORITY"));
            return p1 - p2;
         }
      });
      return sortedList;
   }

   private String format(
      JsonPathParser requestParser, List<CacheTableDataDTO> conditionList, CacheTableDataDTO ruleNGTableDataDTO, Map<String, Object> requestMap
   ) {
      Map<String, HashSet<String>> payloadMap = new HashMap<>();
      Gson gson = new GsonBuilder().disableHtmlEscaping().create();
      JsonObject payload = null;
      String data = null;

      for (CacheTableDataDTO condition : conditionList) {
         if (((String)condition.getNgTableData().get("RULE_ID")).equals(ruleNGTableDataDTO.getNgTableData().get("ID"))
            && StringUtils.isNotEmpty((CharSequence)condition.getNgTableData().get("PAYLOAD"))) {
            payload = (JsonObject)gson.fromJson((String)condition.getNgTableData().get("PAYLOAD"), JsonObject.class);

            for (Entry<String, JsonElement> entry : payload.entrySet()) {
               HashSet<String> existing = payloadMap.get(entry.getKey());
               if (existing == null) {
                  existing = new HashSet<>();
                  payloadMap.put(entry.getKey(), existing);
               }

               data = entry.getValue().getAsString();
               String[] index = null;
               if (data.startsWith("$")) {
                  Object element = null;

                  try {
                     element = requestParser.parse(null, data);
                  } catch (Exception var19) {
                     throw new CommonException(HttpConstants.CUSTOM_FIELD_VALIDATION, "unable to parse the payload");
                  }

                  if (element instanceof String) {
                     index = new String[]{(String)element};
                  } else if (element instanceof JsonArray) {
                     JsonArray array = (JsonArray)element;
                     index = new String[array.size()];

                     for (int i = 0; i < array.size(); i++) {
                        index[i] = array.get(i).getAsString();
                     }
                  }
               } else {
                  index = new String[]{data};
               }

               for (String pos : index) {
                  existing.add(pos);
               }
            }
         }
      }

      return this.replace((String)ruleNGTableDataDTO.getNgTableData().get("RULE_INFO"), payloadMap, requestMap);
   }

   private String replace(String query, Map<String, HashSet<String>> payloadMap, Map<String, Object> requestMap) {
      StringBuilder builder = new StringBuilder(query);
      if (requestMap == null) {
         requestMap = new LinkedHashMap<>();
      }

      for (Entry<String, HashSet<String>> entry : payloadMap.entrySet()) {
         if (entry.getValue() != null) {
            requestMap.put(entry.getKey(), String.join(", ", entry.getValue()));
         }
      }

      for (Entry<String, Object> entryx : requestMap.entrySet()) {
         int pos = 0;

         while (pos != -1) {
            pos = builder.indexOf("{" + entryx.getKey() + "}");
            if (pos != -1 && entryx.getKey() instanceof String) {
               if (((String)entryx.getValue()).contains(",")) {
                  StringBuilder entity = new StringBuilder();
                  String[] values = ((String)entryx.getValue()).split(",");

                  for (String s : values) {
                     entity.append("'" + s + "',");
                  }

                  if (StringUtils.endsWith(entity, ",")) {
                     entity = entity.deleteCharAt(entity.length() - 1);
                  }

                  entity = entity.deleteCharAt(0);
                  entity = entity.deleteCharAt(entity.length() - 1);
                  builder.replace(pos, pos + entryx.getKey().length() + 2, entity.toString());
               } else {
                  builder.replace(pos, pos + entryx.getKey().length() + 2, (String)entryx.getValue());
               }
            }
         }
      }

      return builder.toString();
   }

   public List<CacheTableDataDTO> getConditionList(String order_type, String eligibility_type) {
      this.conditionList = this.cache.getCacheDetailsFromDBMapAryList(CacheConstants.CacheKeys.COM_ORDER_ELIGIBILITY_CONDITIONS.name(), order_type);
      if (this.conditionList == null) {
         return null;
      } else {
         this.conditionList = this.sortAndGet(eligibility_type);
         return this.conditionList;
      }
   }

   public static boolean clearExpressionMap() {
      boolean result = false;

      try {
         expressionMap.clear();
         result = true;
      } catch (Exception var2) {
         log.info("Exception:" + var2.getMessage(), var2);
      }

      return result;
   }

   public List<String[]> executeSQL(String input) {
      List<String[]> entries = null;
      Query createNativeQuery = this.entityManager.createNativeQuery(input);
      return createNativeQuery.getResultList();
   }

   private List<PendingOrders> createPendingOrderList(List<String[]> pendingOrderIds) {
      List<PendingOrders> pendingOrderArray = new ArrayList<>();
      pendingOrderIds.forEach(pendingOrder -> pendingOrderArray.add(new PendingOrders(pendingOrder[0], null, null)));
      return pendingOrderArray;
   }

   private List<String[]> additionalPendingOrderValidation(List<String[]> entries, OrderFlowContext orderFlowContext) {
      if (ObjectUtils.isNotEmpty(entries)) {
         String orderType = orderFlowContext.getOrder().getOrderType();
         switch (orderType) {
            case "CancelSubscription":
               entries = this.getPendingCancelSubscriptionOrders(entries, orderFlowContext);
               break;
            case "LifeCycleSync":
               entries = this.getPendingLifeCycleSyncOrders(entries, orderFlowContext);
         }
      }

      return entries;
   }

   private List<String[]> getPendingLifeCycleSyncOrders(List<String[]> entries, OrderFlowContext orderFlowContext) {
      List<String[]> pendingOrders = new ArrayList<>();
      String newState = orderFlowContext.getOrder().getServiceManagement().getNewState();
      List<Long> orderIds = new ArrayList<>();

      for (Object[] entry : entries) {
         orderIds.add(Long.valueOf(entry[0].toString()));
      }

      List<OrderAttribute> pendingOrderAttributes = this.orderAttributeRepository.getCancelLifeCycleSyncOrderByOrderId(orderIds, newState);
      if (ObjectUtils.isNotEmpty(pendingOrderAttributes)) {
         for (Object[] entry : entries) {
            String[] strArr = Arrays.stream(entry).map(Object::toString).toArray(String[]::new);

            for (OrderAttribute pendingOrderAttribute : pendingOrderAttributes) {
               if (strArr[0].toString().equalsIgnoreCase(String.valueOf(pendingOrderAttribute.getOrderId()))) {
                  pendingOrders.add(strArr);
               }
            }
         }
      }

      return pendingOrders;
   }

   private List<String[]> getPendingCancelSubscriptionOrders(List<String[]> entries, OrderFlowContext orderFlowContext) {
      List<String[]> pendingOrders = new ArrayList<>();
      String subscriptionId = null;
      Characteristic subscription = ((OrderItem)orderFlowContext.getOrder().getOrderItem().get(0))
         .getItemCharacteristic()
         .stream()
         .filter(item -> "SUBSCRIPTION_ID".equals(item.getName()))
         .findAny()
         .orElse(null);
      if (subscription != null) {
         subscriptionId = subscription.getValue();
      }

      List<Long> orderIds = new ArrayList<>();

      for (Object[] entry : entries) {
         orderIds.add(Long.valueOf(entry[0].toString()));
      }

      List<OrderAttribute> pendingOrderAttributes = this.orderAttributeRepository.getCancelSubscriptionPendingOrderByOrderId(orderIds, subscriptionId);
      if (ObjectUtils.isNotEmpty(pendingOrderAttributes)) {
         for (Object[] entry : entries) {
            String[] strArr = Arrays.stream(entry).map(Object::toString).toArray(String[]::new);

            for (OrderAttribute pendingOrderAttribute : pendingOrderAttributes) {
               if (strArr[0].toString().equalsIgnoreCase(String.valueOf(pendingOrderAttribute.getOrderId()))) {
                  pendingOrders.add(strArr);
               }
            }
         }
      }

      return pendingOrders;
   }
}
