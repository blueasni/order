package in.co.sixdee.bss.com.ordercapture.web.rest.api;

import in.co.sixdee.bss.om.model.dto.Response;
import in.co.sixdee.bss.om.model.dto.order.Order;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping({"/orders/"})
public interface AccountManagementApi {
   @PostMapping(
      value = {"/create-account", "/change-risk-category", "/createAdjustment", "/make-payment", "/update-account", "/update-account-address", "/transfer-of-ownership", "/change-bill-cycle", "/detach-contact", "/attach-contact", "/create-adjustment", "/payment-reversal", "/update-apn-name", "/update-contact"},
      produces = {"application/json"},
      consumes = {"application/json"}
   )
   ResponseEntity<Response> createAccountManagementOrder(@RequestBody Order productOrder);
}
