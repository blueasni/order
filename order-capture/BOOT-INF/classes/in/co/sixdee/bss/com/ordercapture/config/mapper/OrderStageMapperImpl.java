package in.co.sixdee.bss.com.ordercapture.config.mapper;

import in.co.sixdee.bss.com.ordercapture.persistence.primary.domain.OrderStage;
import in.co.sixdee.bss.om.model.dto.SubOrderStageDTO;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class OrderStageMapperImpl implements OrderStageMapper {
   @Override
   public SubOrderStageDTO toDto(OrderStage orderStageEntity) {
      if (orderStageEntity == null) {
         return null;
      } else {
         SubOrderStageDTO subOrderStageDTO = new SubOrderStageDTO();
         if (orderStageEntity.getId() != null) {
            subOrderStageDTO.setId(String.valueOf(orderStageEntity.getId()));
         }

         if (orderStageEntity.getSubOrderId() != null) {
            subOrderStageDTO.setSubOrderId(String.valueOf(orderStageEntity.getSubOrderId()));
         }

         subOrderStageDTO.setName(orderStageEntity.getName());
         subOrderStageDTO.setStageCode(orderStageEntity.getStageCode());
         subOrderStageDTO.setDescription(orderStageEntity.getDescription());
         subOrderStageDTO.setState(orderStageEntity.getState());
         subOrderStageDTO.setStateReason(orderStageEntity.getStateReason());
         subOrderStageDTO.setCompletionDate(orderStageEntity.getCompletionDate());
         subOrderStageDTO.setCreatedBy(orderStageEntity.getCreatedBy());
         subOrderStageDTO.setExecutionOrder(orderStageEntity.getExecutionOrder());
         return subOrderStageDTO;
      }
   }

   @Override
   public OrderStage toEntity(SubOrderStageDTO orderTask) {
      if (orderTask == null) {
         return null;
      } else {
         OrderStage orderStage = new OrderStage();
         orderStage.setCreatedBy(orderTask.getCreatedBy());
         if (orderTask.getId() != null) {
            orderStage.setId(Long.parseLong(orderTask.getId()));
         }

         if (orderTask.getSubOrderId() != null) {
            orderStage.setSubOrderId(Long.parseLong(orderTask.getSubOrderId()));
         }

         orderStage.setName(orderTask.getName());
         orderStage.setStageCode(orderTask.getStageCode());
         orderStage.setState(orderTask.getState());
         orderStage.setStateReason(orderTask.getStateReason());
         orderStage.setDescription(orderTask.getDescription());
         orderStage.setExecutionOrder(orderTask.getExecutionOrder());
         orderStage.setCompletionDate(orderTask.getCompletionDate());
         return orderStage;
      }
   }

   @Override
   public List<SubOrderStageDTO> toModelList(List<OrderStage> tasks) {
      if (tasks == null) {
         return null;
      } else {
         List<SubOrderStageDTO> list = new ArrayList<>(tasks.size());

         for (OrderStage orderStage : tasks) {
            list.add(this.toDto(orderStage));
         }

         return list;
      }
   }
}
