package in.co.sixdee.bss.com.ordercapture.web.rest.api;

import in.co.sixdee.bss.om.model.dto.Response;
import in.co.sixdee.bss.om.model.dto.order.Order;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping({"/orders/"})
public interface GroupManagementAPi {
   @PostMapping(
      value = {"/create-group", "/delete-group", "/add-member", "/delete-member", "/create-fnf", "/add-fnf-member", "/remove-all-fnf", "/opt-out-fnf", "/remove-fnf-member"},
      produces = {"application/json"},
      consumes = {"application/json"}
   )
   ResponseEntity<Response> createGroupManagementOrder(@RequestBody Order productOrder);
}
