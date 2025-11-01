/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.core.JsonProcessingException
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  javax.servlet.http.HttpServletRequest
 *  javax.servlet.http.HttpServletResponse
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.springframework.http.HttpHeaders
 *  org.springframework.http.server.ServletServerHttpRequest
 *  org.springframework.http.server.ServletServerHttpResponse
 *  org.springframework.stereotype.Component
 *  org.springframework.util.StringUtils
 */
package in.co.sixdee.bss.common.logging;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import in.co.sixdee.bss.common.logging.LogService;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.HttpHeaders;
import org.springframework.http.server.ServletServerHttpRequest;
import org.springframework.http.server.ServletServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

@Component
public class LogServiceImpl
implements LogService {
    private static final Logger log = LogManager.getLogger(LogServiceImpl.class);
    private final ObjectMapper objectMapper;

    @Override
    public void logRequest(HttpServletRequest request, Object body) {
        String user;
        String client;
        StringBuilder msg = new StringBuilder();
        msg.append("Request received [");
        msg.append(request.getMethod()).append(' ');
        msg.append(request.getRequestURI());
        String queryString = request.getQueryString();
        if (queryString != null) {
            msg.append('?').append(queryString);
        }
        if (StringUtils.hasLength((String)(client = request.getRemoteAddr()))) {
            msg.append(", client=").append(client);
        }
        if ((user = request.getRemoteUser()) != null) {
            msg.append(", user=").append(user);
        }
        HttpHeaders headers = new ServletServerHttpRequest(request).getHeaders();
        msg.append(", headers=").append(headers);
        if (body != null) {
            String payload = null;
            try {
                payload = this.objectMapper.writeValueAsString(body);
            }
            catch (JsonProcessingException e) {
                payload = "UNKNOWN";
            }
            msg.append(", payload=").append(payload);
        }
        log.info(msg.toString());
    }

    @Override
    public void logResponse(HttpServletRequest request, HttpServletResponse response, Object body) {
        String user;
        String client;
        StringBuilder msg = new StringBuilder();
        msg.append("Response sending back [");
        msg.append(request.getMethod()).append(' ');
        msg.append(request.getRequestURI());
        String queryString = request.getQueryString();
        if (queryString != null) {
            msg.append('?').append(queryString);
        }
        if (StringUtils.hasLength((String)(client = request.getRemoteAddr()))) {
            msg.append(", client=").append(client);
        }
        if ((user = request.getRemoteUser()) != null) {
            msg.append(", user=").append(user);
        }
        HttpHeaders headers = new ServletServerHttpResponse(response).getHeaders();
        msg.append(", headers=").append(headers);
        if (body != null) {
            String payload = null;
            try {
                payload = this.objectMapper.writeValueAsString(body);
            }
            catch (JsonProcessingException e) {
                payload = "UNKNOWN";
            }
            msg.append(", payload=").append(payload);
        }
        log.info(msg.toString());
    }

    public LogServiceImpl(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }
}

