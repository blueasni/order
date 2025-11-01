/*
 * Decompiled with CFR 0.152.
 */
package in.co.sixdee.bss.common.constants;

public class ApiConstants {
    public static final String REQUEST_ID = "requestId";
    public static final String TRACE_ID = "traceId";
    public static final String ORDER_ID = "orderId";
    public static final String USER_NAME = "username";
    public static final String USER_EMAIL = "useremail";
    public static final String TIMESTAMP = "timestamp";
    public static final String CHANNEL = "channel";
    public static final String URL = "url";
    public static final String API_DATE_FORMAT = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'";

    public static enum HttpConstants {
        SUCCESS(200, "Success"),
        PARTIAL_CONTENT(206, "Partial Success"),
        CUSTOM_FIELD_VALIDATION(400, "Failure"),
        NOT_FOUND(404, "Not Found"),
        UNAUTHORIZED_STATUS_CODE(401, null),
        FORBIDDEN_STATUS_CODE(403, null),
        INTERNAL_SERVER_ERROR(500, "System error! Unable to process the request"),
        RANGE_NOT_SATISFIABLE(416, null),
        UNPROCESSABLE_ENTITY(422, null),
        SERVICE_UNAVAILABLE(503, null),
        PENDING_ORDER_VAL_FAILURE(409, "Pending order eligibility check failed");

        private Integer code;
        private String desc;

        private HttpConstants(Integer code, String desc) {
            this.code = code;
            this.desc = desc;
        }

        public Integer getCode() {
            return this.code;
        }

        public String getCodeAsString() {
            return String.valueOf(this.code);
        }

        public void setCode(Integer code) {
            this.code = code;
        }

        public String getDesc() {
            return this.desc;
        }

        public void setDesc(String desc) {
            this.desc = desc;
        }
    }

    public static enum ResponseStatus {
        SUCCESS("Success"),
        FAILURE("Failure"),
        PARTIAL_SUCCESS("Partial Success");

        private final String status;

        private ResponseStatus(String status) {
            this.status = status;
        }

        public String toString() {
            return String.valueOf(this.status);
        }
    }
}

