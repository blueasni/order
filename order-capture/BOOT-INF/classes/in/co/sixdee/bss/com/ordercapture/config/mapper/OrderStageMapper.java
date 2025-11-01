package in.co.sixdee.bss.com.ordercapture.config.mapper;

import in.co.sixdee.bss.com.ordercapture.persistence.primary.domain.OrderStage;
import in.co.sixdee.bss.om.model.dto.SubOrderStageDTO;
import java.util.List;
import org.mapstruct.Mapper;

@Mapper(
   componentModel = "spring"
)
public interface OrderStageMapper {
   SubOrderStageDTO toDto(OrderStage orderStageEntity);

   OrderStage toEntity(SubOrderStageDTO orderTask);

   List<SubOrderStageDTO> toModelList(List<OrderStage> tasks);
}
