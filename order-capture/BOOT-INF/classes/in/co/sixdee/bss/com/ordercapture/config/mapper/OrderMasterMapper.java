package in.co.sixdee.bss.com.ordercapture.config.mapper;

import in.co.sixdee.bss.com.ordercapture.persistence.primary.domain.OrderEntity;
import in.co.sixdee.bss.om.model.dto.OrderDTO;
import java.util.List;
import org.mapstruct.Mapper;

@Mapper(
   componentModel = "spring"
)
public interface OrderMasterMapper {
   OrderDTO toDto(OrderEntity orderEntity);

   OrderEntity toEntity(OrderDTO customerOrder);

   List<OrderDTO> toModelList(List<OrderEntity> orderEntityMasters);
}
