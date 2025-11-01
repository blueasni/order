package in.co.sixdee.bss.com.ordercapture.config.util.constants;

public class OrderConstants {
   public static final String ATTRIBUTE_LEVEL_ORDER = "1";
   public static final String ATTRIBUTE_LEVEL_SUBORDER = "2";

   public static enum OrderEntityType {
      ORDER_MASTER,
      SUB_ORDER,
      ORDER_STAGE,
      ORDER_PRODUCT_DETAILS,
      ORDER_ACCOUNT_DETAILS,
      ORDER_SERVICE_DETAIS,
      ORDER_RELATED_PARTIES;
   }
}
