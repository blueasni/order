package in.co.sixdee.bss.com.ordercapture.config;

import in.co.sixdee.bss.com.ordercapture.config.exception.EnrichmentFailedException;
import in.co.sixdee.bss.com.ordercapture.config.exception.PendingOrderValidationFailedException;
import in.co.sixdee.bss.common.constants.ApiConstants.HttpConstants;
import in.co.sixdee.bss.common.core.CommonErrorResponse;
import in.co.sixdee.bss.common.core.CommonException;
import in.co.sixdee.bss.common.core.CommonErrorResponse.Builder;
import in.co.sixdee.bss.common.vaidation.RequestValidationException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.slf4j.MDC;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.MessageHandlingException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@Order(Integer.MIN_VALUE)
@RestControllerAdvice
public class GlobalControllerExceptionHandler extends ResponseEntityExceptionHandler {
   private static final Logger log = LogManager.getLogger(GlobalControllerExceptionHandler.class);

   @ExceptionHandler({Exception.class})
   @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
   public ResponseEntity<CommonErrorResponse> handlerExceptionResolver(Exception e) {
      CommonErrorResponse response = Builder.getInstance()
         .setRequestId(MDC.get("traceId"))
         .setCode(HttpConstants.INTERNAL_SERVER_ERROR.getCodeAsString())
         .setStatus(in.co.sixdee.bss.common.constants.ApiConstants.ResponseStatus.FAILURE.toString())
         .setMessage(e.getMessage())
         .build();
      return new ResponseEntity(response, HttpStatus.INTERNAL_SERVER_ERROR);
   }

   @ExceptionHandler({MessageHandlingException.class})
   @ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
   public ResponseEntity<CommonErrorResponse> handlerAmqpException(MessageHandlingException e) {
      CommonErrorResponse response = Builder.getInstance()
         .setRequestId(MDC.get("traceId"))
         .setCode(HttpConstants.SERVICE_UNAVAILABLE.getCodeAsString())
         .setStatus(in.co.sixdee.bss.common.constants.ApiConstants.ResponseStatus.FAILURE.toString())
         .setMessage(e.getMessage())
         .build();
      return new ResponseEntity(response, HttpStatus.SERVICE_UNAVAILABLE);
   }

   @ExceptionHandler({CommonException.class})
   @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
   public ResponseEntity<CommonErrorResponse> commonException(CommonException ex) {
      int statusCode = ex != null && ex.getStatus() != null ? ex.getStatus().getCode() : HttpConstants.INTERNAL_SERVER_ERROR.getCode();
      String message = ex != null && ex.getMessage() != null ? ex.getMessage() : HttpConstants.INTERNAL_SERVER_ERROR.getCodeAsString();
      CommonErrorResponse response = Builder.getInstance()
         .setRequestId(MDC.get("traceId"))
         .setCode(HttpConstants.INTERNAL_SERVER_ERROR.getCodeAsString())
         .setStatus(in.co.sixdee.bss.common.constants.ApiConstants.ResponseStatus.FAILURE.toString())
         .setMessage(message)
         .build();
      return new ResponseEntity(response, HttpStatus.INTERNAL_SERVER_ERROR);
   }

   @ExceptionHandler({EnrichmentFailedException.class})
   @ResponseStatus(HttpStatus.UNPROCESSABLE_ENTITY)
   public ResponseEntity<CommonErrorResponse> enrichmentFailedException(EnrichmentFailedException ex) {
      String message;
      String errorCode;
      if (ex != null) {
         message = ex.getMessage();
         errorCode = ex.getCode();
      } else {
         message = "Failed to enrich the order";
         errorCode = String.valueOf(HttpStatus.UNPROCESSABLE_ENTITY.value());
      }

      CommonErrorResponse response = Builder.getInstance()
         .setRequestId(MDC.get("traceId"))
         .setCode(errorCode)
         .setStatus(in.co.sixdee.bss.common.constants.ApiConstants.ResponseStatus.FAILURE.toString())
         .setMessage(message)
         .build();
      return new ResponseEntity(response, HttpStatus.UNPROCESSABLE_ENTITY);
   }

   @ExceptionHandler({RequestValidationException.class})
   @ResponseStatus(HttpStatus.BAD_REQUEST)
   public ResponseEntity<CommonErrorResponse> handleRequestValidationException(RequestValidationException ex) {
      String message = ex != null && ex.getMessage() != null ? ex.getMessage() : HttpConstants.CUSTOM_FIELD_VALIDATION.getCodeAsString();
      CommonErrorResponse response = Builder.getInstance()
         .setRequestId(MDC.get("requestId"))
         .setCode(HttpConstants.CUSTOM_FIELD_VALIDATION.getCodeAsString())
         .setStatus(in.co.sixdee.bss.common.constants.ApiConstants.ResponseStatus.FAILURE.toString())
         .setMessage(message)
         .setErrors(ex != null ? ex.getErrorDetails() : null)
         .build();
      return new ResponseEntity(response, HttpStatus.BAD_REQUEST);
   }

   @ExceptionHandler({PendingOrderValidationFailedException.class})
   @ResponseStatus(HttpStatus.UNPROCESSABLE_ENTITY)
   public ResponseEntity<CommonErrorResponse> pendingOrderValFailedException(PendingOrderValidationFailedException ex) {
      CommonErrorResponse response = Builder.getInstance()
         .setRequestId(MDC.get("traceId"))
         .setCode(HttpConstants.PENDING_ORDER_VAL_FAILURE.getCode().toString())
         .setStatus(in.co.sixdee.bss.common.constants.ApiConstants.ResponseStatus.FAILURE.toString())
         .setMessage(ex.getMessage())
         .setPendingOrders(ex.getPendingOrders())
         .build();
      return new ResponseEntity(response, HttpStatus.UNPROCESSABLE_ENTITY);
   }
}
