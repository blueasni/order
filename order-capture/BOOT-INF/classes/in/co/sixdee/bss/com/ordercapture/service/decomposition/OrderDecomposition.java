package in.co.sixdee.bss.com.ordercapture.service.decomposition;

import in.co.sixdee.bss.com.ordercapture.model.OrderEntitiesHolder;
import in.co.sixdee.bss.com.ordercapture.persistence.primary.domain.OrderEntity;
import in.co.sixdee.bss.om.model.dto.OrderFlowContext;

public interface OrderDecomposition {
   OrderEntitiesHolder decompose(OrderFlowContext orderFlowContext, OrderEntity orderEntity);
}
