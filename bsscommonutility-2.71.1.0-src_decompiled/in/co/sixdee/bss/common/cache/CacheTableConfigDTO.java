/*
 * Decompiled with CFR 0.152.
 */
package in.co.sixdee.bss.common.cache;

import java.io.Serializable;

public class CacheTableConfigDTO
implements Serializable {
    private static final long serialVersionUID = 1L;
    private String cacheKey;
    private int cacheType;
    private String tableName;
    private String tableColumns;
    private String tableColumnsType;
    private String mapColumns;
    private String whereClause;
    private String instanceId;

    public CacheTableConfigDTO(String cacheKey, int cacheType, String tableName, String tableColumns, String tableColumnsType, String mapColumns, String whereClause, String instanceId) {
        this.cacheKey = cacheKey;
        this.cacheType = cacheType;
        this.tableName = tableName;
        this.tableColumns = tableColumns;
        this.tableColumnsType = tableColumnsType;
        this.mapColumns = mapColumns;
        this.whereClause = whereClause;
        this.instanceId = instanceId;
    }

    public CacheTableConfigDTO() {
    }

    public String getCacheKey() {
        return this.cacheKey;
    }

    public void setCacheKey(String cacheKey) {
        this.cacheKey = cacheKey;
    }

    public int getCacheType() {
        return this.cacheType;
    }

    public void setCacheType(int cacheType) {
        this.cacheType = cacheType;
    }

    public String getTableName() {
        return this.tableName;
    }

    public void setTableName(String tableName) {
        this.tableName = tableName;
    }

    public String getTableColumns() {
        return this.tableColumns;
    }

    public void setTableColumns(String tableColumns) {
        this.tableColumns = tableColumns;
    }

    public String getTableColumnsType() {
        return this.tableColumnsType;
    }

    public void setTableColumnsType(String tableColumnsType) {
        this.tableColumnsType = tableColumnsType;
    }

    public String getMapColumns() {
        return this.mapColumns;
    }

    public void setMapColumns(String mapColumns) {
        this.mapColumns = mapColumns;
    }

    public String getWhereClause() {
        return this.whereClause;
    }

    public void setWhereClause(String whereClause) {
        this.whereClause = whereClause;
    }

    public String getInstanceId() {
        return this.instanceId;
    }

    public void setInstanceId(String instanceId) {
        this.instanceId = instanceId;
    }

    public String toString() {
        return "NGTableConfigDTO [cacheKey=" + this.cacheKey + ", cacheType=" + this.cacheType + ", tableName=" + this.tableName + ", tableColumns=" + this.tableColumns + ", tableColumnsType=" + this.tableColumnsType + ", mapColumns=" + this.mapColumns + ", whereClause=" + this.whereClause + ", instanceId=" + this.instanceId + "]";
    }
}

