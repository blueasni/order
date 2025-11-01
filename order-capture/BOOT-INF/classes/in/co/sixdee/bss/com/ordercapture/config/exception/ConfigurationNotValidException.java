package in.co.sixdee.bss.com.ordercapture.config.exception;

public class ConfigurationNotValidException extends RuntimeException {
   private static final long serialVersionUID = 933382937208867189L;
   private int errorCode;
   private String errorDetail;
   private String errorSystem;

   public ConfigurationNotValidException() {
   }

   public ConfigurationNotValidException(String message) {
      super(message);
   }

   public ConfigurationNotValidException(int errorCode, String message) {
      super(message);
      this.setErrorCode(errorCode);
   }

   public ConfigurationNotValidException(Throwable cause) {
      super(cause);
   }

   public ConfigurationNotValidException(int errorCode, Throwable cause) {
      super(cause);
      this.setErrorCode(errorCode);
   }

   public ConfigurationNotValidException(String message, Throwable cause) {
      super(message, cause);
   }

   public ConfigurationNotValidException(int errorCode, String message, Throwable cause) {
      super(message, cause);
      this.setErrorCode(errorCode);
   }

   public ConfigurationNotValidException(int errorCode, String message, String errorDetail, String errorSystem) {
      super(message);
      this.setErrorCode(errorCode);
      this.setErrorDetail(errorDetail);
      this.setErrorSystem(errorSystem);
   }

   public int getErrorCode() {
      return this.errorCode;
   }

   public String getErrorDetail() {
      return this.errorDetail;
   }

   public String getErrorSystem() {
      return this.errorSystem;
   }

   public void setErrorCode(final int errorCode) {
      this.errorCode = errorCode;
   }

   public void setErrorDetail(final String errorDetail) {
      this.errorDetail = errorDetail;
   }

   public void setErrorSystem(final String errorSystem) {
      this.errorSystem = errorSystem;
   }

   @Override
   public boolean equals(final Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ConfigurationNotValidException)) {
         return false;
      } else {
         ConfigurationNotValidException other = (ConfigurationNotValidException)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (this.getErrorCode() != other.getErrorCode()) {
            return false;
         } else {
            Object this$errorDetail = this.getErrorDetail();
            Object other$errorDetail = other.getErrorDetail();
            if (this$errorDetail == null ? other$errorDetail == null : this$errorDetail.equals(other$errorDetail)) {
               Object this$errorSystem = this.getErrorSystem();
               Object other$errorSystem = other.getErrorSystem();
               return this$errorSystem == null ? other$errorSystem == null : this$errorSystem.equals(other$errorSystem);
            } else {
               return false;
            }
         }
      }
   }

   protected boolean canEqual(final Object other) {
      return other instanceof ConfigurationNotValidException;
   }

   @Override
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      result = result * 59 + this.getErrorCode();
      Object $errorDetail = this.getErrorDetail();
      result = result * 59 + ($errorDetail == null ? 43 : $errorDetail.hashCode());
      Object $errorSystem = this.getErrorSystem();
      return result * 59 + ($errorSystem == null ? 43 : $errorSystem.hashCode());
   }

   @Override
   public String toString() {
      return "ConfigurationNotValidException(errorCode="
         + this.getErrorCode()
         + ", errorDetail="
         + this.getErrorDetail()
         + ", errorSystem="
         + this.getErrorSystem()
         + ")";
   }
}
