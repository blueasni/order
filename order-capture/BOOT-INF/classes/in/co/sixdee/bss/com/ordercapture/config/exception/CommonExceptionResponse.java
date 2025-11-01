package in.co.sixdee.bss.com.ordercapture.config.exception;

import in.co.sixdee.bss.com.ordercapture.model.WorkFlowErrorBean;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class CommonExceptionResponse {
   private String transactionId;
   private String timestamp;
   private Integer code;
   private String status;
   private String message;
   private List<WorkFlowErrorBean> errors;

   public CommonExceptionResponse() {
   }

   public CommonExceptionResponse(String transactionId, Integer code, String message) {
      this.transactionId = transactionId;
      this.code = code;
      this.message = message;
      this.timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'"));
   }

   public CommonExceptionResponse(String transactionId, Integer code, String message, String status, List<WorkFlowErrorBean> errors) {
      this.transactionId = transactionId;
      this.code = code;
      this.message = message;
      this.errors = errors;
      this.status = status;
      this.timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'"));
   }

   public CommonExceptionResponse(Integer code, String defaultMessage, String transactionId) {
      this.transactionId = transactionId;
      this.code = code;
      this.message = defaultMessage;
      this.timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'"));
   }

   public CommonExceptionResponse(String message) {
      this.message = message;
      this.timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'"));
   }

   public CommonExceptionResponse(Integer code, String defaultMessage) {
      this.code = code;
      this.message = defaultMessage;
      this.timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'"));
   }

   public String getTransactionId() {
      return this.transactionId;
   }

   public String getTimestamp() {
      return this.timestamp;
   }

   public Integer getCode() {
      return this.code;
   }

   public String getStatus() {
      return this.status;
   }

   public String getMessage() {
      return this.message;
   }

   public List<WorkFlowErrorBean> getErrors() {
      return this.errors;
   }

   public void setTransactionId(final String transactionId) {
      this.transactionId = transactionId;
   }

   public void setTimestamp(final String timestamp) {
      this.timestamp = timestamp;
   }

   public void setCode(final Integer code) {
      this.code = code;
   }

   public void setStatus(final String status) {
      this.status = status;
   }

   public void setMessage(final String message) {
      this.message = message;
   }

   public void setErrors(final List<WorkFlowErrorBean> errors) {
      this.errors = errors;
   }

   @Override
   public boolean equals(final Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof CommonExceptionResponse)) {
         return false;
      } else {
         CommonExceptionResponse other = (CommonExceptionResponse)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$code = this.getCode();
            Object other$code = other.getCode();
            if (this$code == null ? other$code == null : this$code.equals(other$code)) {
               Object this$transactionId = this.getTransactionId();
               Object other$transactionId = other.getTransactionId();
               if (this$transactionId == null ? other$transactionId == null : this$transactionId.equals(other$transactionId)) {
                  Object this$timestamp = this.getTimestamp();
                  Object other$timestamp = other.getTimestamp();
                  if (this$timestamp == null ? other$timestamp == null : this$timestamp.equals(other$timestamp)) {
                     Object this$status = this.getStatus();
                     Object other$status = other.getStatus();
                     if (this$status == null ? other$status == null : this$status.equals(other$status)) {
                        Object this$message = this.getMessage();
                        Object other$message = other.getMessage();
                        if (this$message == null ? other$message == null : this$message.equals(other$message)) {
                           Object this$errors = this.getErrors();
                           Object other$errors = other.getErrors();
                           return this$errors == null ? other$errors == null : this$errors.equals(other$errors);
                        } else {
                           return false;
                        }
                     } else {
                        return false;
                     }
                  } else {
                     return false;
                  }
               } else {
                  return false;
               }
            } else {
               return false;
            }
         }
      }
   }

   protected boolean canEqual(final Object other) {
      return other instanceof CommonExceptionResponse;
   }

   @Override
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $code = this.getCode();
      result = result * 59 + ($code == null ? 43 : $code.hashCode());
      Object $transactionId = this.getTransactionId();
      result = result * 59 + ($transactionId == null ? 43 : $transactionId.hashCode());
      Object $timestamp = this.getTimestamp();
      result = result * 59 + ($timestamp == null ? 43 : $timestamp.hashCode());
      Object $status = this.getStatus();
      result = result * 59 + ($status == null ? 43 : $status.hashCode());
      Object $message = this.getMessage();
      result = result * 59 + ($message == null ? 43 : $message.hashCode());
      Object $errors = this.getErrors();
      return result * 59 + ($errors == null ? 43 : $errors.hashCode());
   }

   @Override
   public String toString() {
      return "CommonExceptionResponse(transactionId="
         + this.getTransactionId()
         + ", timestamp="
         + this.getTimestamp()
         + ", code="
         + this.getCode()
         + ", status="
         + this.getStatus()
         + ", message="
         + this.getMessage()
         + ", errors="
         + this.getErrors()
         + ")";
   }
}
