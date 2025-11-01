package in.co.sixdee.bss.com.ordercapture.config.mapper;

import in.co.sixdee.bss.com.ordercapture.persistence.primary.domain.SubOrder;
import in.co.sixdee.bss.om.model.dto.SubOrderDTO;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class SubOrderMapperImpl implements SubOrderMapper {
   @Override
   public SubOrderDTO toDto(SubOrder lineItemEntity) {
      if (lineItemEntity == null) {
         return null;
      } else {
         SubOrderDTO subOrderDTO = new SubOrderDTO();
         if (lineItemEntity.getId() != null) {
            subOrderDTO.setId(String.valueOf(lineItemEntity.getId()));
         }

         if (lineItemEntity.getOrderId() != null) {
            subOrderDTO.setOrderId(String.valueOf(lineItemEntity.getOrderId()));
         }

         subOrderDTO.setState(lineItemEntity.getState());
         subOrderDTO.setStateReason(lineItemEntity.getStateReason());
         subOrderDTO.setServiceId(lineItemEntity.getServiceId());
         return subOrderDTO;
      }
   }

   @Override
   public SubOrder toEntity(SubOrderDTO lineItem) {
      if (lineItem == null) {
         return null;
      } else {
         SubOrder subOrder = new SubOrder();
         if (lineItem.getId() != null) {
            subOrder.setId(Long.parseLong(lineItem.getId()));
         }

         if (lineItem.getOrderId() != null) {
            subOrder.setOrderId(Long.parseLong(lineItem.getOrderId()));
         }

         subOrder.setState(lineItem.getState());
         subOrder.setStateReason(lineItem.getStateReason());
         subOrder.setServiceId(lineItem.getServiceId());
         return subOrder;
      }
   }

   @Override
   public List<SubOrderDTO> toModelList(List<SubOrder> lineItems) {
      if (lineItems == null) {
         return null;
      } else {
         List<SubOrderDTO> list = new ArrayList<>(lineItems.size());

         for (SubOrder subOrder : lineItems) {
            list.add(this.toDto(subOrder));
         }

         return list;
      }
   }
}
