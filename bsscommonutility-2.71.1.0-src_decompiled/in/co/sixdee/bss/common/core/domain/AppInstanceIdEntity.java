/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.persistence.Column
 *  javax.persistence.Entity
 *  javax.persistence.GeneratedValue
 *  javax.persistence.GenerationType
 *  javax.persistence.Id
 *  javax.persistence.Table
 *  org.hibernate.annotations.DynamicUpdate
 */
package in.co.sixdee.bss.common.core.domain;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import org.hibernate.annotations.DynamicUpdate;

@Entity
@DynamicUpdate
@Table(name="COM_APP_INSTANCE_DETAILS")
public class AppInstanceIdEntity
implements Serializable {
    private static final long serialVersionUID = 1L;
    @Column(name="SEQ_ID", length=11)
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long seqId;
    @Column(name="HOST_ADDRESS", length=100)
    private String hostAddress;
    @Column(name="INSTANCE_ID", length=11)
    private Integer instanceId;
    @Column(name="APP_NAME", length=100)
    private String app;

    public Long getSeqId() {
        return this.seqId;
    }

    public String getHostAddress() {
        return this.hostAddress;
    }

    public Integer getInstanceId() {
        return this.instanceId;
    }

    public String getApp() {
        return this.app;
    }

    public void setSeqId(Long seqId) {
        this.seqId = seqId;
    }

    public void setHostAddress(String hostAddress) {
        this.hostAddress = hostAddress;
    }

    public void setInstanceId(Integer instanceId) {
        this.instanceId = instanceId;
    }

    public void setApp(String app) {
        this.app = app;
    }

    public String toString() {
        return "AppInstanceIdEntity(seqId=" + this.getSeqId() + ", hostAddress=" + this.getHostAddress() + ", instanceId=" + this.getInstanceId() + ", app=" + this.getApp() + ")";
    }
}

