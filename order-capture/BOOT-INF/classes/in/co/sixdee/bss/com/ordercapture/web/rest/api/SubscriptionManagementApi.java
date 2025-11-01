package in.co.sixdee.bss.com.ordercapture.web.rest.api;

import in.co.sixdee.bss.om.model.dto.Response;
import in.co.sixdee.bss.om.model.dto.order.Order;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping({"/orders/"})
public interface SubscriptionManagementApi {
   @PostMapping(
      value = {"/add-subscription", "/change-subscription", "/cancel-subscription", "/resume-subscription", "/suspend-subscription", "/gifting", "/plan-upgrade-downgrade", "/update-subscription", "/technology-change", "/mpesa-bundle-purchase"},
      produces = {"application/json"},
      consumes = {"application/json"}
   )
   ResponseEntity<Response> createSubscriptionManagementOrder(@RequestBody Order Order);
}
