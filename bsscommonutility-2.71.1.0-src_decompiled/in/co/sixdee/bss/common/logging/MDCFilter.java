/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.bazaarvoice.jolt.JsonUtils
 *  javax.servlet.FilterChain
 *  javax.servlet.ServletException
 *  javax.servlet.ServletRequest
 *  javax.servlet.ServletResponse
 *  javax.servlet.http.HttpServletRequest
 *  javax.servlet.http.HttpServletResponse
 *  org.apache.commons.lang3.ObjectUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.slf4j.MDC
 *  org.springframework.web.filter.OncePerRequestFilter
 */
package in.co.sixdee.bss.common.logging;

import com.bazaarvoice.jolt.JsonUtils;
import in.co.sixdee.bss.common.core.AppInstanceIdManager;
import in.co.sixdee.bss.common.dto.ErrorResponse;
import in.co.sixdee.bss.common.util.SequenceGenerator;
import in.co.sixdee.bss.common.vaidation.ValidationUtils;
import java.io.IOException;
import java.net.InetAddress;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.slf4j.MDC;
import org.springframework.web.filter.OncePerRequestFilter;

public class MDCFilter
extends OncePerRequestFilter {
    private static final Logger log = LogManager.getLogger(MDCFilter.class);
    private final AppInstanceIdManager appInstanceIdManager;
    private final ValidationUtils validationUtils;

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        Map<String, ArrayList<String>> headersMap = Collections.list(request.getHeaderNames()).stream().collect(Collectors.toMap(Function.identity(), h -> Collections.list(request.getHeaders(h))));
        List<String> missingFields = this.validationUtils.validateHeaders(headersMap);
        if (ObjectUtils.isNotEmpty(missingFields)) {
            response.setStatus(400);
            response.getWriter().write(JsonUtils.toJsonString((Object)this.createResponse(missingFields)));
            return;
        }
        MDC.put((String)"username", (String)request.getHeader("username"));
        MDC.put((String)"useremail", (String)request.getHeader("useremail"));
        MDC.put((String)"channel", (String)request.getHeader("channel"));
        MDC.put((String)"traceId", (String)request.getHeader("x-trace-id"));
        MDC.put((String)"entityId", (String)request.getHeader("entityId"));
        String requestId = request.getHeader("request-id");
        if (requestId == null || requestId.isEmpty()) {
            requestId = String.valueOf(SequenceGenerator.getSequencerInstance().nextId());
        }
        MDC.put((String)"requestId", (String)requestId);
        MDC.put((String)"timestamp", (String)LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'")));
        String hostName = InetAddress.getLocalHost().getHostName();
        System.setProperty("hostName", hostName);
        try {
            filterChain.doFilter((ServletRequest)request, (ServletResponse)response);
        }
        finally {
            MDC.clear();
        }
    }

    protected ErrorResponse createResponse(List<String> missingFields) {
        ErrorResponse response = new ErrorResponse();
        response.setRequestId(String.valueOf(SequenceGenerator.getSequencerInstance().nextId()));
        response.setCode(String.valueOf(400));
        response.setStatus("Bad Request");
        response.setMessage("Mandatory Fields missing : " + String.join((CharSequence)", ", missingFields));
        return response;
    }

    public MDCFilter(AppInstanceIdManager appInstanceIdManager, ValidationUtils validationUtils) {
        this.appInstanceIdManager = appInstanceIdManager;
        this.validationUtils = validationUtils;
    }
}

