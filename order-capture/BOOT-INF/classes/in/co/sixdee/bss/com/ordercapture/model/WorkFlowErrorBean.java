package in.co.sixdee.bss.com.ordercapture.model;

import java.io.Serializable;

public class WorkFlowErrorBean implements Serializable {
   private static final long serialVersionUID = 1L;
   private Integer code;
   private String message;
   private String field;
   private String system;

   public Integer getCode() {
      return this.code;
   }

   public String getMessage() {
      return this.message;
   }

   public String getField() {
      return this.field;
   }

   public String getSystem() {
      return this.system;
   }

   public void setCode(final Integer code) {
      this.code = code;
   }

   public void setMessage(final String message) {
      this.message = message;
   }

   public void setField(final String field) {
      this.field = field;
   }

   public void setSystem(final String system) {
      this.system = system;
   }

   @Override
   public boolean equals(final Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof WorkFlowErrorBean)) {
         return false;
      } else {
         WorkFlowErrorBean other = (WorkFlowErrorBean)o;
         if (!other.canEqual(this)) {
            return false;
         } else {
            Object this$code = this.getCode();
            Object other$code = other.getCode();
            if (this$code == null ? other$code == null : this$code.equals(other$code)) {
               Object this$message = this.getMessage();
               Object other$message = other.getMessage();
               if (this$message == null ? other$message == null : this$message.equals(other$message)) {
                  Object this$field = this.getField();
                  Object other$field = other.getField();
                  if (this$field == null ? other$field == null : this$field.equals(other$field)) {
                     Object this$system = this.getSystem();
                     Object other$system = other.getSystem();
                     return this$system == null ? other$system == null : this$system.equals(other$system);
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
      return other instanceof WorkFlowErrorBean;
   }

   @Override
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object $code = this.getCode();
      result = result * 59 + ($code == null ? 43 : $code.hashCode());
      Object $message = this.getMessage();
      result = result * 59 + ($message == null ? 43 : $message.hashCode());
      Object $field = this.getField();
      result = result * 59 + ($field == null ? 43 : $field.hashCode());
      Object $system = this.getSystem();
      return result * 59 + ($system == null ? 43 : $system.hashCode());
   }

   @Override
   public String toString() {
      return "WorkFlowErrorBean(code="
         + this.getCode()
         + ", message="
         + this.getMessage()
         + ", field="
         + this.getField()
         + ", system="
         + this.getSystem()
         + ")";
   }
}
