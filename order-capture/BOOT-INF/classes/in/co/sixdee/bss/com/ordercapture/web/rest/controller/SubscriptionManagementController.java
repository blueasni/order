package in.co.sixdee.bss.com.ordercapture.web.rest.controller;

import in.co.sixdee.bss.com.ordercapture.service.OrderService;
import in.co.sixdee.bss.com.ordercapture.web.rest.api.SubscriptionManagementApi;
import in.co.sixdee.bss.om.model.dto.Response;
import in.co.sixdee.bss.om.model.dto.order.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SubscriptionManagementController implements SubscriptionManagementApi {
   protected final OrderService orderService;

   @Override
   public ResponseEntity<Response> createSubscriptionManagementOrder(Order order) {
      return new ResponseEntity(this.orderService.processOrder(order), HttpStatus.CREATED);
   }

   public SubscriptionManagementController(final OrderService orderService) {
      this.orderService = orderService;
   }
}
