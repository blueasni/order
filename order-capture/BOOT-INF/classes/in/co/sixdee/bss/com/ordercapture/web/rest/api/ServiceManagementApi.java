package in.co.sixdee.bss.com.ordercapture.web.rest.api;

import in.co.sixdee.bss.om.model.dto.Response;
import in.co.sixdee.bss.om.model.dto.order.Order;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping({"/orders/"})
public interface ServiceManagementApi {
   @PostMapping(
      value = {"/suspend-service", "/resume-service", "/terminate-service", "/safe-custody", "/change-sim", "/book-deposit", "/adjust-main-account", "/connection-migration", "/add-loyalty-points", "/deduct-loyalty-points", "/transfer-loyalty-points", "/update-service-address", "/transfer-deposit", "/update-language", "/adjust-main-account", "/extend-subscriber-validity", "/manage-hlr-services", "/stop-auto-renewal", "/update-service", "/block-voucher", "/unblock-voucher", "/device-blacklist-whitelist", "/voucher-validity-extension", "/voucher-recharge", "/update-bucket", "/transfer-of-service", "/lifecycle-sync", "/lifecycle-sync/termination", "/update-credit-limit", "/cancel-safecustody", "/create-safecustody", "/delete-safecustody", "/extend-safecustody", "/book-service-fee", "/update-service-fee", "/delete-service-fee", "/credit-refund", "/number-recycle", "/soft-barring", "/hard-barring", "/soft-unbarring", "/hard-unbarring", "/loyalty-enrollment", "/line-barring", "/line-unbarring", "/loyalty-redemption", "/loyalty-deEnrollment", "/loyalty-account-update", "/update-primary-number", "/move-to-fwa", "/register-mpesa", "/deregister-mpesa", "/lock-mpesa", "/unlock-mpesa", "/freeze", "/unfreeze", "/lifecycle-sync-unfreeze", "/create-sb-group", "/add-sb-beneficiary", "/remove-sb-beneficiary", "/update-sb-quota", "/delete-sb-group", "/update-oobflag", "/update-mpesa-allowed", "/delete-mpesa-app", "/overscratched-voucher-recharge", "/add-vas-subscription", "/activate-service", "/cancel-vas-subscription", "/cancel-all-vas-subscriptions", "/renew-vas-subscription", "/airtime-reversal", "/bundle-reversal", "/change-primary-number", "/manage-primary-number-notifications", "/relocation", "/update-custom-data", "/sdp-blacklist", "/transfer-of-service-bulk", "/add-bulk-sms-quota"},
      produces = {"application/json"},
      consumes = {"application/json"}
   )
   ResponseEntity<Response> createServiceManagementOrder(@RequestBody Order productOrder);
}
