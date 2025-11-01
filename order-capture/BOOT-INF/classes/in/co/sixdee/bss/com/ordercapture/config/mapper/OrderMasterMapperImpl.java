package in.co.sixdee.bss.com.ordercapture.config.mapper;

import in.co.sixdee.bss.com.ordercapture.persistence.primary.domain.OrderEntity;
import in.co.sixdee.bss.om.model.dto.OrderDTO;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class OrderMasterMapperImpl implements OrderMasterMapper {
   @Override
   public OrderDTO toDto(OrderEntity orderEntity) {
      if (orderEntity == null) {
         return null;
      } else {
         OrderDTO orderDTO = new OrderDTO();
         if (orderEntity.getOrderId() != null) {
            orderDTO.setOrderId(String.valueOf(orderEntity.getOrderId()));
         }

         if (orderEntity.getParentOrderId() != null) {
            orderDTO.setParentOrderId(String.valueOf(orderEntity.getParentOrderId()));
         }

         orderDTO.setType(orderEntity.getType());
         orderDTO.setExternalId(orderEntity.getExternalId());
         orderDTO.setCategory(orderEntity.getCategory());
         orderDTO.setDescription(orderEntity.getDescription());
         orderDTO.setOrderDate(orderEntity.getOrderDate());
         orderDTO.setCompletionDate(orderEntity.getCompletionDate());
         orderDTO.setRequestedCompletionDate(orderEntity.getRequestedCompletionDate());
         orderDTO.setCancellationDate(orderEntity.getCancellationDate());
         orderDTO.setState(orderEntity.getState());
         orderDTO.setStateReason(orderEntity.getStateReason());
         orderDTO.setCustomerId(orderEntity.getCustomerId());
         orderDTO.setCustomerName(orderEntity.getCustomerName());
         orderDTO.setBillingAccountId(orderEntity.getBillingAccountId());
         orderDTO.setServiceId(orderEntity.getServiceId());
         orderDTO.setChannel(orderEntity.getChannel());
         return orderDTO;
      }
   }

   @Override
   public OrderEntity toEntity(OrderDTO customerOrder) {
      if (customerOrder == null) {
         return null;
      } else {
         OrderEntity orderEntity = new OrderEntity();
         if (customerOrder.getOrderId() != null) {
            orderEntity.setOrderId(Long.parseLong(customerOrder.getOrderId()));
         }

         if (customerOrder.getParentOrderId() != null) {
            orderEntity.setParentOrderId(Long.parseLong(customerOrder.getParentOrderId()));
         }

         orderEntity.setExternalId(customerOrder.getExternalId());
         orderEntity.setCategory(customerOrder.getCategory());
         orderEntity.setType(customerOrder.getType());
         orderEntity.setDescription(customerOrder.getDescription());
         orderEntity.setState(customerOrder.getState());
         orderEntity.setStateReason(customerOrder.getStateReason());
         orderEntity.setChannel(customerOrder.getChannel());
         orderEntity.setCustomerId(customerOrder.getCustomerId());
         orderEntity.setCustomerName(customerOrder.getCustomerName());
         orderEntity.setBillingAccountId(customerOrder.getBillingAccountId());
         orderEntity.setServiceId(customerOrder.getServiceId());
         orderEntity.setOrderDate(customerOrder.getOrderDate());
         orderEntity.setCompletionDate(customerOrder.getCompletionDate());
         orderEntity.setRequestedCompletionDate(customerOrder.getRequestedCompletionDate());
         orderEntity.setCancellationDate(customerOrder.getCancellationDate());
         return orderEntity;
      }
   }

   @Override
   public List<OrderDTO> toModelList(List<OrderEntity> orderEntityMasters) {
      if (orderEntityMasters == null) {
         return null;
      } else {
         List<OrderDTO> list = new ArrayList<>(orderEntityMasters.size());

         for (OrderEntity orderEntity : orderEntityMasters) {
            list.add(this.toDto(orderEntity));
         }

         return list;
      }
   }
}
