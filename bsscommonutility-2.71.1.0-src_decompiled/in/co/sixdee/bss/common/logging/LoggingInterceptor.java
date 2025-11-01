/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.servlet.http.HttpServletRequest
 *  javax.servlet.http.HttpServletResponse
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.slf4j.MDC
 *  org.springframework.beans.factory.annotation.Autowired
 *  org.springframework.boot.web.servlet.DispatcherType
 *  org.springframework.http.HttpMethod
 *  org.springframework.stereotype.Component
 *  org.springframework.web.servlet.HandlerInterceptor
 *  org.springframework.web.servlet.ModelAndView
 */
package in.co.sixdee.bss.common.logging;

import in.co.sixdee.bss.common.logging.LogService;
import java.time.Duration;
import java.time.Instant;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.servlet.DispatcherType;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

@Component
public class LoggingInterceptor
implements HandlerInterceptor {
    private static final Logger log = LogManager.getLogger(LoggingInterceptor.class);
    @Autowired
    LogService logService;

    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        Instant start = Instant.now();
        request.setAttribute("startTime", (Object)start);
        String invokeUrl = request.getRequestURI();
        MDC.put((String)"url", (String)invokeUrl);
        if (DispatcherType.REQUEST.name().equals(request.getDispatcherType().name()) && request.getMethod().equals(HttpMethod.GET.name())) {
            this.logService.logRequest(request, null);
        }
        return true;
    }

    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        try {
            String invokeUrl = request.getRequestURI();
            Instant startTime = (Instant)request.getAttribute("startTime");
            long timeTaken = Duration.between(startTime, Instant.now()).toMillis();
            if (StringUtils.isNoneEmpty((CharSequence[])new CharSequence[]{invokeUrl})) {
                invokeUrl = invokeUrl.substring(invokeUrl.lastIndexOf("/"), invokeUrl.length());
            }
            log.info("------------------------------------------------------------------------------------------------");
            log.info("Request URL :- {} Time Taken For Total Transaction :- {} IP :- {}", (Object)invokeUrl, (Object)timeTaken, (Object)request.getRemoteAddr());
            log.info("------------------------------------------------------------------------------------------------");
        }
        finally {
            MDC.clear();
        }
    }
}

