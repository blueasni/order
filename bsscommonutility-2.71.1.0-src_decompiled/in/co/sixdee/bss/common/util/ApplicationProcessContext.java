/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package in.co.sixdee.bss.common.util;

import in.co.sixdee.bss.common.logging.MdcAccess;
import java.util.LinkedHashMap;
import java.util.Map;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ApplicationProcessContext {
    protected Logger logger = LogManager.getLogger((String)ApplicationProcessContext.class.getName());
    protected String mdcPropertyAppInstanceId;
    protected String mdcPropertyTraceId;
    protected String mdcPropertyTransactionId;
    protected String mdcPropertyChannel;
    protected String mdcPropertyUsername;
    protected Map<String, String> mdcPropertyMap = new LinkedHashMap<String, String>();
    protected boolean handleMdc = false;

    public ApplicationProcessContext(String appInstanceId, String traceId, String transactionId, String channel, String username) {
        this.mdcPropertyAppInstanceId = appInstanceId;
        if (StringUtils.isNotEmpty((CharSequence)this.mdcPropertyAppInstanceId)) {
            this.mdcPropertyMap.put("appInstanceId", this.mdcPropertyAppInstanceId);
        }
        this.mdcPropertyTraceId = traceId;
        if (StringUtils.isNotEmpty((CharSequence)this.mdcPropertyTraceId)) {
            this.mdcPropertyMap.put("traceId", this.mdcPropertyTraceId);
        }
        this.mdcPropertyTransactionId = transactionId;
        if (StringUtils.isNotEmpty((CharSequence)this.mdcPropertyTransactionId)) {
            this.mdcPropertyMap.put("requestId", this.mdcPropertyTransactionId);
        }
        this.mdcPropertyChannel = channel;
        if (StringUtils.isNotEmpty((CharSequence)this.mdcPropertyChannel)) {
            this.mdcPropertyMap.put("channel", this.mdcPropertyChannel);
        }
        this.mdcPropertyUsername = username;
        if (StringUtils.isNotEmpty((CharSequence)this.mdcPropertyUsername)) {
            this.mdcPropertyMap.put("username", this.mdcPropertyUsername);
        }
        this.handleMdc = !this.mdcPropertyMap.isEmpty();
    }

    public ApplicationProcessContext(String appInstanceId, String traceId) {
        this.mdcPropertyAppInstanceId = appInstanceId;
        if (StringUtils.isNotEmpty((CharSequence)this.mdcPropertyAppInstanceId)) {
            this.mdcPropertyMap.put("appInstanceId", this.mdcPropertyAppInstanceId);
        }
        this.mdcPropertyTraceId = traceId;
        if (StringUtils.isNotEmpty((CharSequence)this.mdcPropertyTraceId)) {
            this.mdcPropertyMap.put("traceId", this.mdcPropertyTraceId);
        }
        this.handleMdc = !this.mdcPropertyMap.isEmpty();
    }

    public void clearMdc() {
        if (this.handleMdc) {
            for (Map.Entry<String, String> e : this.mdcPropertyMap.entrySet()) {
                MdcAccess.remove(e.getKey());
            }
        }
    }

    public void setMdc() {
        if (this.handleMdc) {
            for (Map.Entry<String, String> e : this.mdcPropertyMap.entrySet()) {
                MdcAccess.put(e.getKey(), e.getValue());
            }
        }
    }
}

