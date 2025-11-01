/*
 * Decompiled with CFR 0.152.
 */
package in.co.sixdee.bss.common.dto;

import java.io.Serializable;
import java.net.URI;
import java.util.Map;

public class CallThirdPartyDTO
implements Serializable {
    private static final long serialVersionUID = 1L;
    private String request;
    private String response;
    private String responseCode;
    private String responseMessage;
    private boolean isError;
    private CallStatus status;
    private String thirdPartyId;
    private String url;
    private String expectedRespCode;
    private TransportMethod transportMethod;
    private String responseCodeJsonPath;
    private String responseMessageJsonPath;
    private String expectedHttpCode;
    private boolean respPayloadValidationRqd;
    private String urlTokens;
    private int readTimeout;
    private int connTimeout;
    private String headers;
    private Map<String, String> headerMap;
    private URI uri;
    private Map<String, String> responseHeaders;
    private String thirdPartySystem;
    private long timeTaken;
    private String queryParams;
    private String permanentErrorCodes;

    public String getRequest() {
        return this.request;
    }

    public String getResponse() {
        return this.response;
    }

    public String getResponseCode() {
        return this.responseCode;
    }

    public String getResponseMessage() {
        return this.responseMessage;
    }

    public boolean isError() {
        return this.isError;
    }

    public CallStatus getStatus() {
        return this.status;
    }

    public String getThirdPartyId() {
        return this.thirdPartyId;
    }

    public String getUrl() {
        return this.url;
    }

    public String getExpectedRespCode() {
        return this.expectedRespCode;
    }

    public TransportMethod getTransportMethod() {
        return this.transportMethod;
    }

    public String getResponseCodeJsonPath() {
        return this.responseCodeJsonPath;
    }

    public String getResponseMessageJsonPath() {
        return this.responseMessageJsonPath;
    }

    public String getExpectedHttpCode() {
        return this.expectedHttpCode;
    }

    public boolean isRespPayloadValidationRqd() {
        return this.respPayloadValidationRqd;
    }

    public String getUrlTokens() {
        return this.urlTokens;
    }

    public int getReadTimeout() {
        return this.readTimeout;
    }

    public int getConnTimeout() {
        return this.connTimeout;
    }

    public String getHeaders() {
        return this.headers;
    }

    public Map<String, String> getHeaderMap() {
        return this.headerMap;
    }

    public URI getUri() {
        return this.uri;
    }

    public Map<String, String> getResponseHeaders() {
        return this.responseHeaders;
    }

    public String getThirdPartySystem() {
        return this.thirdPartySystem;
    }

    public long getTimeTaken() {
        return this.timeTaken;
    }

    public String getQueryParams() {
        return this.queryParams;
    }

    public String getPermanentErrorCodes() {
        return this.permanentErrorCodes;
    }

    public void setRequest(String request) {
        this.request = request;
    }

    public void setResponse(String response) {
        this.response = response;
    }

    public void setResponseCode(String responseCode) {
        this.responseCode = responseCode;
    }

    public void setResponseMessage(String responseMessage) {
        this.responseMessage = responseMessage;
    }

    public void setError(boolean isError) {
        this.isError = isError;
    }

    public void setStatus(CallStatus status) {
        this.status = status;
    }

    public void setThirdPartyId(String thirdPartyId) {
        this.thirdPartyId = thirdPartyId;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public void setExpectedRespCode(String expectedRespCode) {
        this.expectedRespCode = expectedRespCode;
    }

    public void setTransportMethod(TransportMethod transportMethod) {
        this.transportMethod = transportMethod;
    }

    public void setResponseCodeJsonPath(String responseCodeJsonPath) {
        this.responseCodeJsonPath = responseCodeJsonPath;
    }

    public void setResponseMessageJsonPath(String responseMessageJsonPath) {
        this.responseMessageJsonPath = responseMessageJsonPath;
    }

    public void setExpectedHttpCode(String expectedHttpCode) {
        this.expectedHttpCode = expectedHttpCode;
    }

    public void setRespPayloadValidationRqd(boolean respPayloadValidationRqd) {
        this.respPayloadValidationRqd = respPayloadValidationRqd;
    }

    public void setUrlTokens(String urlTokens) {
        this.urlTokens = urlTokens;
    }

    public void setReadTimeout(int readTimeout) {
        this.readTimeout = readTimeout;
    }

    public void setConnTimeout(int connTimeout) {
        this.connTimeout = connTimeout;
    }

    public void setHeaders(String headers) {
        this.headers = headers;
    }

    public void setHeaderMap(Map<String, String> headerMap) {
        this.headerMap = headerMap;
    }

    public void setUri(URI uri) {
        this.uri = uri;
    }

    public void setResponseHeaders(Map<String, String> responseHeaders) {
        this.responseHeaders = responseHeaders;
    }

    public void setThirdPartySystem(String thirdPartySystem) {
        this.thirdPartySystem = thirdPartySystem;
    }

    public void setTimeTaken(long timeTaken) {
        this.timeTaken = timeTaken;
    }

    public void setQueryParams(String queryParams) {
        this.queryParams = queryParams;
    }

    public void setPermanentErrorCodes(String permanentErrorCodes) {
        this.permanentErrorCodes = permanentErrorCodes;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof CallThirdPartyDTO)) {
            return false;
        }
        CallThirdPartyDTO other = (CallThirdPartyDTO)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.isError() != other.isError()) {
            return false;
        }
        if (this.isRespPayloadValidationRqd() != other.isRespPayloadValidationRqd()) {
            return false;
        }
        if (this.getReadTimeout() != other.getReadTimeout()) {
            return false;
        }
        if (this.getConnTimeout() != other.getConnTimeout()) {
            return false;
        }
        if (this.getTimeTaken() != other.getTimeTaken()) {
            return false;
        }
        String this$request = this.getRequest();
        String other$request = other.getRequest();
        if (this$request == null ? other$request != null : !this$request.equals(other$request)) {
            return false;
        }
        String this$response = this.getResponse();
        String other$response = other.getResponse();
        if (this$response == null ? other$response != null : !this$response.equals(other$response)) {
            return false;
        }
        String this$responseCode = this.getResponseCode();
        String other$responseCode = other.getResponseCode();
        if (this$responseCode == null ? other$responseCode != null : !this$responseCode.equals(other$responseCode)) {
            return false;
        }
        String this$responseMessage = this.getResponseMessage();
        String other$responseMessage = other.getResponseMessage();
        if (this$responseMessage == null ? other$responseMessage != null : !this$responseMessage.equals(other$responseMessage)) {
            return false;
        }
        CallStatus this$status = this.getStatus();
        CallStatus other$status = other.getStatus();
        if (this$status == null ? other$status != null : !((Object)((Object)this$status)).equals((Object)other$status)) {
            return false;
        }
        String this$thirdPartyId = this.getThirdPartyId();
        String other$thirdPartyId = other.getThirdPartyId();
        if (this$thirdPartyId == null ? other$thirdPartyId != null : !this$thirdPartyId.equals(other$thirdPartyId)) {
            return false;
        }
        String this$url = this.getUrl();
        String other$url = other.getUrl();
        if (this$url == null ? other$url != null : !this$url.equals(other$url)) {
            return false;
        }
        String this$expectedRespCode = this.getExpectedRespCode();
        String other$expectedRespCode = other.getExpectedRespCode();
        if (this$expectedRespCode == null ? other$expectedRespCode != null : !this$expectedRespCode.equals(other$expectedRespCode)) {
            return false;
        }
        TransportMethod this$transportMethod = this.getTransportMethod();
        TransportMethod other$transportMethod = other.getTransportMethod();
        if (this$transportMethod == null ? other$transportMethod != null : !((Object)((Object)this$transportMethod)).equals((Object)other$transportMethod)) {
            return false;
        }
        String this$responseCodeJsonPath = this.getResponseCodeJsonPath();
        String other$responseCodeJsonPath = other.getResponseCodeJsonPath();
        if (this$responseCodeJsonPath == null ? other$responseCodeJsonPath != null : !this$responseCodeJsonPath.equals(other$responseCodeJsonPath)) {
            return false;
        }
        String this$responseMessageJsonPath = this.getResponseMessageJsonPath();
        String other$responseMessageJsonPath = other.getResponseMessageJsonPath();
        if (this$responseMessageJsonPath == null ? other$responseMessageJsonPath != null : !this$responseMessageJsonPath.equals(other$responseMessageJsonPath)) {
            return false;
        }
        String this$expectedHttpCode = this.getExpectedHttpCode();
        String other$expectedHttpCode = other.getExpectedHttpCode();
        if (this$expectedHttpCode == null ? other$expectedHttpCode != null : !this$expectedHttpCode.equals(other$expectedHttpCode)) {
            return false;
        }
        String this$urlTokens = this.getUrlTokens();
        String other$urlTokens = other.getUrlTokens();
        if (this$urlTokens == null ? other$urlTokens != null : !this$urlTokens.equals(other$urlTokens)) {
            return false;
        }
        String this$headers = this.getHeaders();
        String other$headers = other.getHeaders();
        if (this$headers == null ? other$headers != null : !this$headers.equals(other$headers)) {
            return false;
        }
        Map<String, String> this$headerMap = this.getHeaderMap();
        Map<String, String> other$headerMap = other.getHeaderMap();
        if (this$headerMap == null ? other$headerMap != null : !((Object)this$headerMap).equals(other$headerMap)) {
            return false;
        }
        URI this$uri = this.getUri();
        URI other$uri = other.getUri();
        if (this$uri == null ? other$uri != null : !((Object)this$uri).equals(other$uri)) {
            return false;
        }
        Map<String, String> this$responseHeaders = this.getResponseHeaders();
        Map<String, String> other$responseHeaders = other.getResponseHeaders();
        if (this$responseHeaders == null ? other$responseHeaders != null : !((Object)this$responseHeaders).equals(other$responseHeaders)) {
            return false;
        }
        String this$thirdPartySystem = this.getThirdPartySystem();
        String other$thirdPartySystem = other.getThirdPartySystem();
        if (this$thirdPartySystem == null ? other$thirdPartySystem != null : !this$thirdPartySystem.equals(other$thirdPartySystem)) {
            return false;
        }
        String this$queryParams = this.getQueryParams();
        String other$queryParams = other.getQueryParams();
        if (this$queryParams == null ? other$queryParams != null : !this$queryParams.equals(other$queryParams)) {
            return false;
        }
        String this$permanentErrorCodes = this.getPermanentErrorCodes();
        String other$permanentErrorCodes = other.getPermanentErrorCodes();
        return !(this$permanentErrorCodes == null ? other$permanentErrorCodes != null : !this$permanentErrorCodes.equals(other$permanentErrorCodes));
    }

    protected boolean canEqual(Object other) {
        return other instanceof CallThirdPartyDTO;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        result = result * 59 + (this.isError() ? 79 : 97);
        result = result * 59 + (this.isRespPayloadValidationRqd() ? 79 : 97);
        result = result * 59 + this.getReadTimeout();
        result = result * 59 + this.getConnTimeout();
        long $timeTaken = this.getTimeTaken();
        result = result * 59 + (int)($timeTaken >>> 32 ^ $timeTaken);
        String $request = this.getRequest();
        result = result * 59 + ($request == null ? 43 : $request.hashCode());
        String $response = this.getResponse();
        result = result * 59 + ($response == null ? 43 : $response.hashCode());
        String $responseCode = this.getResponseCode();
        result = result * 59 + ($responseCode == null ? 43 : $responseCode.hashCode());
        String $responseMessage = this.getResponseMessage();
        result = result * 59 + ($responseMessage == null ? 43 : $responseMessage.hashCode());
        CallStatus $status = this.getStatus();
        result = result * 59 + ($status == null ? 43 : ((Object)((Object)$status)).hashCode());
        String $thirdPartyId = this.getThirdPartyId();
        result = result * 59 + ($thirdPartyId == null ? 43 : $thirdPartyId.hashCode());
        String $url = this.getUrl();
        result = result * 59 + ($url == null ? 43 : $url.hashCode());
        String $expectedRespCode = this.getExpectedRespCode();
        result = result * 59 + ($expectedRespCode == null ? 43 : $expectedRespCode.hashCode());
        TransportMethod $transportMethod = this.getTransportMethod();
        result = result * 59 + ($transportMethod == null ? 43 : ((Object)((Object)$transportMethod)).hashCode());
        String $responseCodeJsonPath = this.getResponseCodeJsonPath();
        result = result * 59 + ($responseCodeJsonPath == null ? 43 : $responseCodeJsonPath.hashCode());
        String $responseMessageJsonPath = this.getResponseMessageJsonPath();
        result = result * 59 + ($responseMessageJsonPath == null ? 43 : $responseMessageJsonPath.hashCode());
        String $expectedHttpCode = this.getExpectedHttpCode();
        result = result * 59 + ($expectedHttpCode == null ? 43 : $expectedHttpCode.hashCode());
        String $urlTokens = this.getUrlTokens();
        result = result * 59 + ($urlTokens == null ? 43 : $urlTokens.hashCode());
        String $headers = this.getHeaders();
        result = result * 59 + ($headers == null ? 43 : $headers.hashCode());
        Map<String, String> $headerMap = this.getHeaderMap();
        result = result * 59 + ($headerMap == null ? 43 : ((Object)$headerMap).hashCode());
        URI $uri = this.getUri();
        result = result * 59 + ($uri == null ? 43 : ((Object)$uri).hashCode());
        Map<String, String> $responseHeaders = this.getResponseHeaders();
        result = result * 59 + ($responseHeaders == null ? 43 : ((Object)$responseHeaders).hashCode());
        String $thirdPartySystem = this.getThirdPartySystem();
        result = result * 59 + ($thirdPartySystem == null ? 43 : $thirdPartySystem.hashCode());
        String $queryParams = this.getQueryParams();
        result = result * 59 + ($queryParams == null ? 43 : $queryParams.hashCode());
        String $permanentErrorCodes = this.getPermanentErrorCodes();
        result = result * 59 + ($permanentErrorCodes == null ? 43 : $permanentErrorCodes.hashCode());
        return result;
    }

    public String toString() {
        return "CallThirdPartyDTO(request=" + this.getRequest() + ", response=" + this.getResponse() + ", responseCode=" + this.getResponseCode() + ", responseMessage=" + this.getResponseMessage() + ", isError=" + this.isError() + ", status=" + this.getStatus() + ", thirdPartyId=" + this.getThirdPartyId() + ", url=" + this.getUrl() + ", expectedRespCode=" + this.getExpectedRespCode() + ", transportMethod=" + this.getTransportMethod() + ", responseCodeJsonPath=" + this.getResponseCodeJsonPath() + ", responseMessageJsonPath=" + this.getResponseMessageJsonPath() + ", expectedHttpCode=" + this.getExpectedHttpCode() + ", respPayloadValidationRqd=" + this.isRespPayloadValidationRqd() + ", urlTokens=" + this.getUrlTokens() + ", readTimeout=" + this.getReadTimeout() + ", connTimeout=" + this.getConnTimeout() + ", headers=" + this.getHeaders() + ", headerMap=" + this.getHeaderMap() + ", uri=" + this.getUri() + ", responseHeaders=" + this.getResponseHeaders() + ", thirdPartySystem=" + this.getThirdPartySystem() + ", timeTaken=" + this.getTimeTaken() + ", queryParams=" + this.getQueryParams() + ", permanentErrorCodes=" + this.getPermanentErrorCodes() + ")";
    }

    public static enum CallStatus {
        Success,
        Failure;

    }

    public static enum TransportMethod {
        GET,
        POST,
        PUT,
        PATCH,
        DELETE;

    }
}

