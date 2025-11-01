package in.co.sixdee.bss.com.ordercapture.service.pendingordervalidation;

import com.bazaarvoice.jolt.JsonUtils;
import com.google.gson.JsonObject;
import in.co.sixdee.bss.com.ordercapture.config.exception.PendingOrderValidationFailedException;
import in.co.sixdee.bss.com.ordercapture.persistence.primary.repository.OrderRepository;
import in.co.sixdee.bss.com.ordercapture.persistence.primary.repository.PendingOrderAttributeRepository;
import in.co.sixdee.bss.com.ordercapture.persistence.primary.repository.SubOrderRepository;
import in.co.sixdee.bss.common.constants.ApiConstants.HttpConstants;
import in.co.sixdee.bss.common.core.CommonException;
import in.co.sixdee.bss.common.core.PendingOrders;
import in.co.sixdee.bss.om.model.dto.OrderFlowContext;
import in.co.sixdee.bss.om.model.dto.order.ServiceGroups;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Service;

@Service
public class GetPendingOrderDetailsService {
   private static final Logger log = LogManager.getLogger(GetPendingOrderDetailsService.class);
   @Autowired
   private ApplicationContext applicationContext;
   @Autowired
   private SubOrderRepository subOrderRepository;
   @Autowired
   private OrderRepository orderRepository;
   @Autowired
   private PendingOrderAttributeRepository pendingOrderAttributeRepository;
   protected MVELExecutor mvelExecutor;
   protected static Map<String, Serializable> expressionMap = new ConcurrentHashMap<>();
   private static final String JSON_PATH_ROOT = "$.order";

   public void execute(OrderFlowContext orderFlowContext) {
      JsonPathParser parser = null;
      String orderType = "";
      String eligibilityType = "";
      JsonObject root = null;

      try {
         this.mvelExecutor = (MVELExecutor)this.applicationContext.getBean(MVELExecutor.class);
         if (StringUtils.isNotEmpty(orderFlowContext.getOrder().getOrderType())) {
            orderType = orderFlowContext.getOrder().getOrderType();
         }

         if (orderType == null) {
            throw new CommonException("Required attribute operation_code not found");
         }

         if (!StringUtils.equalsAnyIgnoreCase(orderType, new CharSequence[]{"PlanUpgradeDowngrade", "TechnologyChange"})) {
            String input = JsonUtils.toJsonString(orderFlowContext);
            parser = new JsonPathParser();
            parser.init(input);

            try {
               root = (JsonObject)parser.parse(input, "$.order");
            } catch (Exception var11) {
               throw new CommonException(HttpConstants.CUSTOM_FIELD_VALIDATION, "unable to parse the orderFlowContext");
            }

            log.info("Invoking mvelExecutor for checking eligibility");
            if (this.mvelExecutor.checkEligibility(parser, root, null, orderType, eligibilityType, orderFlowContext)) {
               log.info("Order is eligible");
            }

            return;
         }

         this.isOrderEligible(orderFlowContext);
      } finally {
         parser = null;
      }
   }

   private void isOrderEligible(OrderFlowContext orderFlowContext) {
      List<Long> pendingOrders = null;
      ArrayList<String> serviceIds = new ArrayList<>();

      for (ServiceGroups group : orderFlowContext.getOrder().getServiceManagement().getServiceGroups()) {
         for (in.co.sixdee.bss.om.model.dto.order.Service service : group.getServices()) {
            if (StringUtils.isNotEmpty(service.getServiceId())) {
               serviceIds.add(service.getServiceId());
            }
         }
      }

      pendingOrders = this.pendingOrderAttributeRepository.getPendingOrders(serviceIds);
      if (ObjectUtils.isNotEmpty(pendingOrders)) {
         throw new PendingOrderValidationFailedException(
            HttpConstants.PENDING_ORDER_VAL_FAILURE.getCode(), HttpConstants.PENDING_ORDER_VAL_FAILURE.getDesc(), this.createPendingOrderList(pendingOrders)
         );
      } else {
         log.info("Order is eligible");
      }
   }

   private List<PendingOrders> createPendingOrderList(List<Long> pendingOrderIds) {
      List<PendingOrders> pendingOrderArray = new ArrayList<>();
      pendingOrderIds.forEach(pendingOrder -> pendingOrderArray.add(new PendingOrders(String.valueOf(pendingOrder), null, null)));
      return pendingOrderArray;
   }
}
