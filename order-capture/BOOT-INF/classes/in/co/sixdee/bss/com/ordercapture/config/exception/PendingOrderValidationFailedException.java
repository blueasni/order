package in.co.sixdee.bss.com.ordercapture.config.exception;

import in.co.sixdee.bss.common.core.PendingOrders;
import java.util.List;

public class PendingOrderValidationFailedException extends RuntimeException {
   private static final long serialVersionUID = 1L;
   private int code;
   private List<PendingOrders> pendingOrders;

   public PendingOrderValidationFailedException() {
   }

   public PendingOrderValidationFailedException(String message, Throwable cause) {
      super(message, cause);
   }

   public PendingOrderValidationFailedException(int errorCode, String message, Throwable cause) {
      super(message, cause);
      this.code = errorCode;
   }

   public PendingOrderValidationFailedException(int errorCode, String message, List<PendingOrders> pendingOrders) {
      super(message);
      this.code = errorCode;
      this.pendingOrders = pendingOrders;
   }

   public PendingOrderValidationFailedException(String msg) {
      super(msg);
   }

   public int getCode() {
      return this.code;
   }

   public List<PendingOrders> getPendingOrders() {
      return this.pendingOrders;
   }

   public void setCode(final int code) {
      this.code = code;
   }

   public void setPendingOrders(final List<PendingOrders> pendingOrders) {
      this.pendingOrders = pendingOrders;
   }
}
