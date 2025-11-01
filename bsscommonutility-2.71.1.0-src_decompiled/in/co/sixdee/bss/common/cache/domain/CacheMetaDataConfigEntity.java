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
 *  lombok.Generated
 *  org.springframework.beans.factory.annotation.Value
 */
package in.co.sixdee.bss.common.cache.domain;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import lombok.Generated;
import org.springframework.beans.factory.annotation.Value;

@Entity
@Table(name="COM_CACHE_TABLE_CONFIG")
@Generated
public class CacheMetaDataConfigEntity
implements Serializable {
    private static final long serialVersionUID = 1L;
    @Column(name="SEQ_NO", length=11)
    @Id
    @GeneratedValue(strategy=GenerationType.SEQUENCE)
    private Integer seqNo;
    @Column(name="CACHE_KEY", length=50)
    private String cacheKey;
    @Column(name="TYPE_OF_CACHE", length=2)
    @Value(value="0")
    private int cacheType;
    @Column(name="TABLE_NAME", length=50)
    private String tableName;
    @Column(name="TABLE_COLUMNS", length=1000)
    private String tableColumns;
    @Column(name="TABLE_COLUMNS_TYPE", length=300)
    private String tableColumnsType;
    @Column(name="MAPPING_COLUMNS", length=800)
    @Value(value="null")
    private String mapColumns;
    @Column(name="WHERE_CLAUSE", length=300)
    @Value(value="null")
    private String whereClause;
    @Column(name="INSTANCE_ID", length=25)
    private String instanceId;
    @Column(name="APP_NAME", length=25)
    private String appName;

    public Integer getSeqNo() {
        return this.seqNo;
    }

    public String getCacheKey() {
        return this.cacheKey;
    }

    public int getCacheType() {
        return this.cacheType;
    }

    public String getTableName() {
        return this.tableName;
    }

    public String getTableColumns() {
        return this.tableColumns;
    }

    public String getTableColumnsType() {
        return this.tableColumnsType;
    }

    public String getMapColumns() {
        return this.mapColumns;
    }

    public String getWhereClause() {
        return this.whereClause;
    }

    public String getInstanceId() {
        return this.instanceId;
    }

    public String getAppName() {
        return this.appName;
    }

    public void setSeqNo(Integer seqNo) {
        this.seqNo = seqNo;
    }

    public void setCacheKey(String cacheKey) {
        this.cacheKey = cacheKey;
    }

    public void setCacheType(int cacheType) {
        this.cacheType = cacheType;
    }

    public void setTableName(String tableName) {
        this.tableName = tableName;
    }

    public void setTableColumns(String tableColumns) {
        this.tableColumns = tableColumns;
    }

    public void setTableColumnsType(String tableColumnsType) {
        this.tableColumnsType = tableColumnsType;
    }

    public void setMapColumns(String mapColumns) {
        this.mapColumns = mapColumns;
    }

    public void setWhereClause(String whereClause) {
        this.whereClause = whereClause;
    }

    public void setInstanceId(String instanceId) {
        this.instanceId = instanceId;
    }

    public void setAppName(String appName) {
        this.appName = appName;
    }
}

