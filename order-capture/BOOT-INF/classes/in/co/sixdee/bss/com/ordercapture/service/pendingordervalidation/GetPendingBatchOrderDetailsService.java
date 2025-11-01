package in.co.sixdee.bss.com.ordercapture.service.pendingordervalidation;

import in.co.sixdee.bss.com.ordercapture.persistence.primary.domain.BatchCommonOrderEntity;
import in.co.sixdee.bss.com.ordercapture.persistence.primary.repository.BatchCommonOrderRepository;
import in.co.sixdee.bss.om.model.dto.OrderFlowContext;
import in.co.sixdee.bss.om.model.dto.order.OrderItem;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GetPendingBatchOrderDetailsService {
   private static final Logger log = LogManager.getLogger(GetPendingBatchOrderDetailsService.class);
   @Autowired
   BatchCommonOrderRepository batchCommonOrderRepository;

   public List<String[]> checkBatchOrderEligibility(List<String[]> entries, OrderFlowContext orderFlowContext) {
      String orderType = orderFlowContext.getOrder().getOrderType();
      if ("ConnectionMigration,LoyaltyAccountUpdate,LoyaltyEnrollment,TransferOfService,UpdateCreditLimit,ChangeSubscription,AddMemberToGroup,RemoveMemberFromGroup,AddSubscription"
         .contains(orderType)) {
         for (BatchCommonOrderEntity pendingBatchOrderDetail : this.batchCommonOrderRepository.getPendingBatchOrderDetails(orderType)) {
            String custmerId = null;
            if (StringUtils.equalsAnyIgnoreCase(
               orderType, new CharSequence[]{"ConnectionMigration", "TransferOfService", "UpdateCreditLimit", "ChangeSubscription"}
            )) {
               custmerId = orderFlowContext.getOrder().getServiceManagement().getServiceId();
            } else if (StringUtils.equalsAnyIgnoreCase(orderType, new CharSequence[]{"RemoveMemberFromGroup", "AddMemberToGroup"})) {
               custmerId = orderFlowContext.getOrder().getGroupManagement().getServiceId();
            } else if (StringUtils.equalsAnyIgnoreCase(orderType, new CharSequence[]{"LoyaltyAccountUpdate", "LoyaltyEnrollment"})) {
               custmerId = orderFlowContext.getOrder().getLoyaltyManagement().getCustomerId();
            } else if (StringUtils.equalsAnyIgnoreCase(orderType, new CharSequence[]{"AddSubscription"})) {
               custmerId = ((OrderItem)orderFlowContext.getOrder().getOrderItem().get(0)).getService().getId();
            }

            if (pendingBatchOrderDetail.getData().contains(custmerId) && ObjectUtils.isNotEmpty(pendingBatchOrderDetail.getOrderId())) {
               List<String> list = new ArrayList<>();
               list.add(pendingBatchOrderDetail.getOrderId().toString());
               list.add(pendingBatchOrderDetail.getOrderType());
               list.add(pendingBatchOrderDetail.getOrderState());
               String[] strings = list.stream().toArray(String[]::new);
               entries.add(strings);
            }
         }
      }

      return entries;
   }
}
