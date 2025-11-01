package in.co.sixdee.bss.com.ordercapture.config.mapper;

import in.co.sixdee.bss.com.ordercapture.persistence.primary.domain.SubOrder;
import in.co.sixdee.bss.om.model.dto.SubOrderDTO;
import java.util.List;
import org.mapstruct.Mapper;

@Mapper(
   componentModel = "spring"
)
public interface SubOrderMapper {
   SubOrderDTO toDto(SubOrder lineItemEntity);

   SubOrder toEntity(SubOrderDTO lineItem);

   List<SubOrderDTO> toModelList(List<SubOrder> lineItems);
}
