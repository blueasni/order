package in.co.sixdee.bss.com.ordercapture.model;

import in.co.sixdee.bss.common.constants.ApiConstants.HttpConstants;
import java.io.Serializable;
import java.util.List;
import org.springframework.validation.annotation.Validated;

@Validated
public class ResponseWrapper implements Serializable {
   private static final long serialVersionUID = 1L;
   private Integer code;
   private String reason;
   private String message;
   private HttpConstants status;
   private List<WorkFlowErrorBean> errors;

   public Integer getCode() {
      return this.code;
   }

   public String getReason() {
      return this.reason;
   }

   public String getMessage() {
      return this.message;
   }

   public HttpConstants getStatus() {
      return this.status;
   }

   public List<WorkFlowErrorBean> getErrors() {
      return this.errors;
   }

   public void setCode(final Integer code) {
      this.code = code;
   }

   public void setReason(final String reason) {
      this.reason = reason;
   }

   public void setMessage(final String message) {
      this.message = message;
   }

   public void setStatus(final HttpConstants status) {
      this.status = status;
   }

   public void setErrors(final List<WorkFlowErrorBean> errors) {
      this.errors = errors;
   }

   @Override
   public boolean equals(final Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ResponseWrapper)) {
         return false;
      } else {
         ResponseWrapper other = (ResponseWrapper)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$code = this.getCode();
            Object other$code = other.getCode();
            if (this$code == null ? other$code == null : this$code.equals(other$code)) {
               Object this$reason = this.getReason();
               Object other$reason = other.getReason();
               if (this$reason == null ? other$reason == null : this$reason.equals(other$reason)) {
                  Object this$message = this.getMessage();
                  Object other$message = other.getMessage();
                  if (this$message == null ? other$message == null : this$message.equals(other$message)) {
                     Object this$status = this.getStatus();
                     Object other$status = other.getStatus();
                     if (this$status == null ? other$status == null : this$status.equals(other$status)) {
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
         }
      }
   }

   protected boolean canEqual(final Object other) {
      return other instanceof ResponseWrapper;
   }

   @Override
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $code = this.getCode();
      result = result * 59 + ($code == null ? 43 : $code.hashCode());
      Object $reason = this.getReason();
      result = result * 59 + ($reason == null ? 43 : $reason.hashCode());
      Object $message = this.getMessage();
      result = result * 59 + ($message == null ? 43 : $message.hashCode());
      Object $status = this.getStatus();
      result = result * 59 + ($status == null ? 43 : $status.hashCode());
      Object $errors = this.getErrors();
      return result * 59 + ($errors == null ? 43 : $errors.hashCode());
   }

   @Override
   public String toString() {
      return "ResponseWrapper(code="
         + this.getCode()
         + ", reason="
         + this.getReason()
         + ", message="
         + this.getMessage()
         + ", status="
         + this.getStatus()
         + ", errors="
         + this.getErrors()
         + ")";
   }

   public ResponseWrapper(final Integer code, final String reason, final String message, final HttpConstants status, final List<WorkFlowErrorBean> errors) {
      this.code = code;
      this.reason = reason;
      this.message = message;
      this.status = status;
      this.errors = errors;
   }

   public ResponseWrapper() {
   }
}
