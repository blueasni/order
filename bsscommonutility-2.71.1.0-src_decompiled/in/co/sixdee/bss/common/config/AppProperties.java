/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.beans.factory.annotation.Value
 *  org.springframework.context.annotation.Configuration
 */
package in.co.sixdee.bss.common.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppProperties {
    @Value(value="${http.connection.max-pool-size:10}")
    private int maxPoolSize;
    @Value(value="${http.connection.max-idle-time:10}")
    private int maxIdleTime;
    @Value(value="${http.connection.max-life-time:10}")
    private int maxLifeTime;
    @Value(value="${http.connection.pending-timeout:10}")
    private int pendingTimeout;
    @Value(value="${http.connection.evict-in-background:10}")
    private int evictInBackground;
    @Value(value="${http.connection.connect-timeout:10}")
    private int connectTimeout;
    @Value(value="${http.connection.wire-tap:false}")
    private boolean wireTapEnable;
    @Value(value="${http.connection.connection-pool-enabled:false}")
    private boolean connectionPoolEnabled;

    public int getMaxPoolSize() {
        return this.maxPoolSize;
    }

    public int getMaxIdleTime() {
        return this.maxIdleTime;
    }

    public int getMaxLifeTime() {
        return this.maxLifeTime;
    }

    public int getPendingTimeout() {
        return this.pendingTimeout;
    }

    public int getEvictInBackground() {
        return this.evictInBackground;
    }

    public int getConnectTimeout() {
        return this.connectTimeout;
    }

    public boolean isWireTapEnable() {
        return this.wireTapEnable;
    }

    public boolean isConnectionPoolEnabled() {
        return this.connectionPoolEnabled;
    }

    public void setMaxPoolSize(int maxPoolSize) {
        this.maxPoolSize = maxPoolSize;
    }

    public void setMaxIdleTime(int maxIdleTime) {
        this.maxIdleTime = maxIdleTime;
    }

    public void setMaxLifeTime(int maxLifeTime) {
        this.maxLifeTime = maxLifeTime;
    }

    public void setPendingTimeout(int pendingTimeout) {
        this.pendingTimeout = pendingTimeout;
    }

    public void setEvictInBackground(int evictInBackground) {
        this.evictInBackground = evictInBackground;
    }

    public void setConnectTimeout(int connectTimeout) {
        this.connectTimeout = connectTimeout;
    }

    public void setWireTapEnable(boolean wireTapEnable) {
        this.wireTapEnable = wireTapEnable;
    }

    public void setConnectionPoolEnabled(boolean connectionPoolEnabled) {
        this.connectionPoolEnabled = connectionPoolEnabled;
    }
}

