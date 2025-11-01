/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.springframework.beans.factory.annotation.Autowired
 *  org.springframework.beans.factory.annotation.Value
 *  org.springframework.context.annotation.Configuration
 */
package in.co.sixdee.bss.common.core;

import in.co.sixdee.bss.common.core.domain.AppInstanceIdEntity;
import in.co.sixdee.bss.common.core.repo.AppInstanceIdRepository;
import java.net.InetAddress;
import java.net.UnknownHostException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppInstanceIdManager {
    private static final Logger log = LogManager.getLogger(AppInstanceIdManager.class);
    @Autowired
    AppInstanceIdRepository appInstanceIdRepository;
    @Value(value="${spring.application.name}")
    private String appName;
    private String instanceId;

    private void init() throws UnknownHostException {
        String hostAddress = InetAddress.getLocalHost().getHostAddress();
        String hostName = InetAddress.getLocalHost().getHostName();
        this.instanceId = String.valueOf(this.appInstanceIdRepository.getInstanceId(hostAddress, this.appName));
        if (this.instanceId.equals("null")) {
            Integer currentMax = this.appInstanceIdRepository.getMaxInstanceIdByAppName(this.appName);
            if (currentMax == null) {
                currentMax = 0;
            }
            this.instanceId = String.valueOf(currentMax + 1);
            AppInstanceIdEntity appInstanceIdEntity = new AppInstanceIdEntity();
            appInstanceIdEntity.setInstanceId(currentMax + 1);
            appInstanceIdEntity.setApp(this.appName);
            appInstanceIdEntity.setHostAddress(hostAddress);
            this.appInstanceIdRepository.save(appInstanceIdEntity);
        }
        this.instanceId = "SERVER" + this.instanceId;
        System.setProperty("instanceId", this.instanceId);
        System.setProperty("hostName", hostName);
    }

    public String getInstanceId() {
        return this.instanceId;
    }

    public String getAppName() {
        return this.appName;
    }
}

