package in.co.sixdee.bss.com.ordercapture.config.util.constants;

public class CacheConstants {
   public static enum CacheFields {
      JSON_SCHEMA,
      CONFIG_VALUE,
      ENABLE_VALIDATION,
      URL,
      READ_TIMEOUT,
      CONNECTION_TIMEOUT,
      HEADERS,
      TRANSPORT_METHOD,
      ROUTING_KEY,
      KEY_ID,
      ATTRIBUTE_USAGE;
   }

   public static enum CacheKeys {
      PAYLOAD_VALIDATION_CONFIG,
      OM_APPLICATION_CONFIG,
      COM_THIRD_PARTY_URL_CONFIG,
      COM_ORDER_ELIGIBILITY_RULES,
      COM_ORDER_ELIGIBILITY_CONDITIONS,
      COM_ORDER_TYPE_CONFIG,
      COM_ORDER_PRIORITY_CONFIG;
   }
}
