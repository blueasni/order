/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.servlet.http.HttpServletRequest
 *  javax.servlet.http.HttpServletResponse
 *  org.springframework.stereotype.Component
 */
package in.co.sixdee.bss.common.logging;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;

@Component
public interface LogService {
    public void logRequest(HttpServletRequest var1, Object var2);

    public void logResponse(HttpServletRequest var1, HttpServletResponse var2, Object var3);
}

