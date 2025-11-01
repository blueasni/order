package in.co.sixdee.bss.com.ordercapture.config.exception;

import in.co.sixdee.bss.common.constants.ApiConstants.HttpConstants;
import java.util.Arrays;
import java.util.List;

public class CommonException extends RuntimeException {
   private static final long serialVersionUID = 1L;
   private HttpConstants status;
   private String message;
   private List<String> errors;

   public CommonException(HttpConstants status, String message, List<String> errors) {
      this.status = status;
      this.message = message;
      this.errors = errors;
   }

   public CommonException(HttpConstants status, String message, String error) {
      this.status = status;
      this.message = message;
      this.errors = Arrays.asList(error);
   }

   public CommonException(HttpConstants status, String message) {
      this.status = status;
      this.message = message;
   }

   public CommonException(String msg) {
      this.message = msg;
   }

   public HttpConstants getStatus() {
      return this.status;
   }

   public void setStatus(HttpConstants status) {
      this.status = status;
   }

   @Override
   public String getMessage() {
      return this.message;
   }

   public void setMessage(String message) {
      this.message = message;
   }

   public List<String> getErrors() {
      return this.errors;
   }

   public void setErrors(List<String> errors) {
      this.errors = errors;
   }
}
