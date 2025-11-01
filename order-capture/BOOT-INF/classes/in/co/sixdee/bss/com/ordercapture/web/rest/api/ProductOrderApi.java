package in.co.sixdee.bss.com.ordercapture.web.rest.api;

import in.co.sixdee.bss.om.model.dto.Response;
import in.co.sixdee.bss.om.model.dto.order.Order;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping({"/orders/"})
public interface ProductOrderApi {
   @PostMapping(
      value = {"/onboarding", "/add-service", "/add-service-to-new-account", "/starter-pack"},
      produces = {"application/json"},
      consumes = {"application/json"}
   )
   ResponseEntity<Response> createProductOrder(@RequestBody Order order);
}
