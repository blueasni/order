package in.co.sixdee.bss.com.ordercapture.service;

import in.co.sixdee.bss.om.model.dto.OrderFlowContext;
import in.co.sixdee.bss.om.model.dto.Response;
import in.co.sixdee.bss.om.model.dto.order.Order;

public interface OrderService {
   Response processOrder(Order order);

   Response processOrder(OrderFlowContext orderFlowContext);
}
