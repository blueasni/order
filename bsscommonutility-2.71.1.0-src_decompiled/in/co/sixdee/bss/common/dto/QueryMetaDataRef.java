/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.slf4j.MDC
 */
package in.co.sixdee.bss.common.dto;

import org.slf4j.MDC;

public class QueryMetaDataRef {
    private boolean hasNext;
    private int count;
    private String requestId;
    private String channel;

    public QueryMetaDataRef() {
        this.init();
    }

    private void init() {
        this.hasNext = true;
        this.channel = "CRM";
        this.requestId = MDC.get((String)"requestId");
        this.count = Integer.valueOf(MDC.get((String)"count"));
    }

    public boolean isHasNext() {
        return this.hasNext;
    }

    public int getCount() {
        return this.count;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public String getChannel() {
        return this.channel;
    }

    public void setHasNext(boolean hasNext) {
        this.hasNext = hasNext;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof QueryMetaDataRef)) {
            return false;
        }
        QueryMetaDataRef other = (QueryMetaDataRef)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.isHasNext() != other.isHasNext()) {
            return false;
        }
        if (this.getCount() != other.getCount()) {
            return false;
        }
        String this$requestId = this.getRequestId();
        String other$requestId = other.getRequestId();
        if (this$requestId == null ? other$requestId != null : !this$requestId.equals(other$requestId)) {
            return false;
        }
        String this$channel = this.getChannel();
        String other$channel = other.getChannel();
        return !(this$channel == null ? other$channel != null : !this$channel.equals(other$channel));
    }

    protected boolean canEqual(Object other) {
        return other instanceof QueryMetaDataRef;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        result = result * 59 + (this.isHasNext() ? 79 : 97);
        result = result * 59 + this.getCount();
        String $requestId = this.getRequestId();
        result = result * 59 + ($requestId == null ? 43 : $requestId.hashCode());
        String $channel = this.getChannel();
        result = result * 59 + ($channel == null ? 43 : $channel.hashCode());
        return result;
    }

    public String toString() {
        return "QueryMetaDataRef(hasNext=" + this.isHasNext() + ", count=" + this.getCount() + ", requestId=" + this.getRequestId() + ", channel=" + this.getChannel() + ")";
    }
}

