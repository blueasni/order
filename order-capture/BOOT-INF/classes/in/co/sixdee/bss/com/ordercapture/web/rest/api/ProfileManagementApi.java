package in.co.sixdee.bss.com.ordercapture.web.rest.api;

import in.co.sixdee.bss.om.model.dto.Response;
import in.co.sixdee.bss.om.model.dto.order.Order;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping({"/orders/"})
public interface ProfileManagementApi {
   @PostMapping(
      value = {"/create-profile", "/update-profile", "/update-identification", "/delete-identification", "/update-profile-address", "/update-payment-preference", "/create-identification", "/update-starterpack-kyc", "/create-document", "/update-document", "/delete-document", "/remove-child-profiles"},
      produces = {"application/json"},
      consumes = {"application/json"}
   )
   ResponseEntity<Response> createProfileManagementOrder(@RequestBody Order productOrder);
}
