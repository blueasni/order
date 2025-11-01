package in.co.sixdee.bss.com.ordercapture.config.util.order;

public class WorkflowConstants {
   public static final String RETRY_STRATEGY_NORETRY = "NO_RETRY";
   public static final String RETRY_STRATEGY_CONNECTION_ERROR = "HTTP_ERROR";
   public static final String RETRY_STRATEGY_API_ERROR = "API_ERROR";
   public static final String RETRY_STRATEGY_BOTH = "ALL";
   public static final String STAGE_STATE_FAILED = "Failed";
   public static final String STAGE_STATE_COMPLETED = "Completed";
   public static final String STAGE_STATE_INPROGRESS = "InProgress";
   public static final String STAGE_STATE_PENDING = "Pending";
}
