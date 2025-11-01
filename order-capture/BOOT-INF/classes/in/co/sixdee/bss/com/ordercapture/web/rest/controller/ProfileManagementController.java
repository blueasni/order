package in.co.sixdee.bss.com.ordercapture.web.rest.controller;

import in.co.sixdee.bss.com.ordercapture.service.OrderService;
import in.co.sixdee.bss.com.ordercapture.web.rest.api.ProfileManagementApi;
import in.co.sixdee.bss.om.model.dto.Response;
import in.co.sixdee.bss.om.model.dto.order.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProfileManagementController implements ProfileManagementApi {
   protected final OrderService orderService;

   @Override
   public ResponseEntity<Response> createProfileManagementOrder(Order order) {
      return new ResponseEntity(this.orderService.processOrder(order), HttpStatus.CREATED);
   }

   public ProfileManagementController(final OrderService orderService) {
      this.orderService = orderService;
   }
}
