/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.persistence.EntityManager
 *  javax.persistence.PersistenceContext
 *  javax.persistence.Query
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.springframework.beans.factory.annotation.Autowired
 *  org.springframework.stereotype.Service
 */
package in.co.sixdee.bss.common.cache.dao;

import in.co.sixdee.bss.common.cache.CacheInitializationException;
import in.co.sixdee.bss.common.cache.CacheTableConfigDTO;
import in.co.sixdee.bss.common.cache.CacheTableDataDTO;
import in.co.sixdee.bss.common.core.AppInstanceIdManager;
import in.co.sixdee.bss.common.util.TokenizeString;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.StringTokenizer;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CacheDataDAO {
    private static final Logger log = LogManager.getLogger(CacheDataDAO.class);
    @PersistenceContext
    EntityManager entityManager;
    @Autowired
    AppInstanceIdManager appInstanceIdManager;

    public HashMap<String, Serializable> getCacheTableData(ArrayList<CacheTableConfigDTO> cacheTableConfig) {
        HashMap<String, Serializable> tableDataMap = new HashMap<String, Serializable>();
        for (CacheTableConfigDTO configDTO : cacheTableConfig) {
            boolean isMultiTableCache = configDTO.getTableName().contains(",");
            log.info("cacheKey: " + configDTO.getCacheKey() + " cacheType: " + configDTO.getCacheType() + " tableName: " + configDTO.getTableName() + " tableColumns: " + configDTO.getTableColumns() + " tableColumnsType: " + configDTO.getTableColumnsType() + " mapColumns: " + configDTO.getMapColumns() + " whereClause: " + configDTO.getWhereClause() + " instanceId: " + configDTO.getInstanceId());
            String[] columnList = configDTO.getTableColumns().split(",");
            String[] tableColumnTypeList = configDTO.getTableColumnsType().split(",");
            if (columnList.length != tableColumnTypeList.length) {
                throw new CacheInitializationException("table column size and column type size not matching for the cache key " + configDTO.getCacheKey());
            }
            String[] mapColumnList = configDTO.getMapColumns().split(",");
            List<Object[]> resultList = this.getResultsFromDb(configDTO, columnList);
            ArrayList<CacheTableDataDTO> configAryList = new ArrayList<CacheTableDataDTO>();
            HashMap<String, CacheTableDataDTO> configMap = new HashMap<String, CacheTableDataDTO>();
            HashMap<String, ArrayList> configMapAryList = new HashMap<String, ArrayList>();
            for (Object[] result : resultList) {
                CacheTableDataDTO cacheTableDataDTO = this.createTableData(result, tableColumnTypeList, columnList, isMultiTableCache);
                String synonymKey = null;
                if (configDTO.getCacheType() == 0) {
                    for (String mapColVal : mapColumnList) {
                        synonymKey = synonymKey != null ? synonymKey + "_" + cacheTableDataDTO.getNgTableData().get(mapColVal.trim()) : cacheTableDataDTO.getNgTableData().get(mapColVal.trim());
                    }
                    configMap.put(synonymKey, cacheTableDataDTO);
                    continue;
                }
                if (configDTO.getCacheType() == 2) {
                    for (String mapColVal : mapColumnList) {
                        synonymKey = synonymKey != null ? synonymKey + "_" + cacheTableDataDTO.getNgTableData().get(mapColVal.trim()) : cacheTableDataDTO.getNgTableData().get(mapColVal.trim());
                    }
                    ArrayList al = null;
                    al = configMapAryList.get(synonymKey) == null ? new ArrayList() : (ArrayList)configMapAryList.get(synonymKey);
                    al.add(cacheTableDataDTO);
                    configMapAryList.put(synonymKey, al);
                    continue;
                }
                configAryList.add(cacheTableDataDTO);
            }
            if (configDTO.getCacheType() == 0) {
                tableDataMap.put(configDTO.getCacheKey(), configMap);
                continue;
            }
            if (configDTO.getCacheType() == 1) {
                tableDataMap.put(configDTO.getCacheKey(), configAryList);
                continue;
            }
            if (configDTO.getCacheType() != 2) continue;
            tableDataMap.put(configDTO.getCacheKey(), configMapAryList);
        }
        return tableDataMap;
    }

    private List<Object[]> getResultsFromDb(CacheTableConfigDTO configDTO, String[] columnList) {
        String sql = this.buildSQLQuery(columnList, configDTO.getTableName(), configDTO.getWhereClause());
        Query query = this.entityManager.createNativeQuery(sql);
        log.info("KEY: " + configDTO.getCacheKey() + "\t ::::: SQL: " + sql);
        return query.getResultList();
    }

    private CacheTableDataDTO createTableData(Object[] raw, String[] tableColumnTypeList, String[] columnList, boolean isMultiTableCache) {
        CacheTableDataDTO cacheTableDataDTO = new CacheTableDataDTO();
        HashMap<String, String> tableData = new HashMap<String, String>();
        for (int i = 0; i < tableColumnTypeList.length; ++i) {
            String columnLabel = columnList[i];
            int dataType = Integer.parseInt(tableColumnTypeList[i].trim());
            if (!isMultiTableCache) {
                tableData.put(columnLabel.trim(), String.valueOf(raw[i]));
                continue;
            }
            TokenizeString columnLabelTkn = new TokenizeString(columnLabel.trim(), '.');
            String[] columnLabelTknList = columnLabelTkn.getTokens();
            tableData.put(columnLabelTknList[1].trim(), String.valueOf(raw[i]));
        }
        cacheTableDataDTO.setNgTableData(tableData);
        return cacheTableDataDTO;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public HashMap<String, Serializable> getNGTableData(ArrayList<CacheTableConfigDTO> cacheTableConfig) {
        HashMap<String, Serializable> tableDataMap = null;
        try {
            tableDataMap = new HashMap<String, Serializable>();
            for (CacheTableConfigDTO cacheTableConfigDTO : cacheTableConfig) {
                if (cacheTableConfigDTO == null) continue;
                String cacheKey = null;
                int cacheType = 0;
                String tableName = null;
                String tableColumns = null;
                String tableColumnsType = null;
                String mapColumns = null;
                String whereClause = null;
                String instanceId = null;
                Object resultSet = null;
                String sql = null;
                Object conn = null;
                boolean isMapColumns = false;
                boolean isMultiTableCache = false;
                String[] mapColumnList = null;
                String[] tableColumnList = null;
                String[] tableColumnTypeList = null;
                ArrayList<CacheTableDataDTO> configAryList = null;
                HashMap<String, CacheTableDataDTO> configMap = null;
                HashMap<Object, ArrayList> configMapAryList = null;
                try {
                    TokenizeString mapColTkn;
                    cacheKey = cacheTableConfigDTO.getCacheKey();
                    cacheType = cacheTableConfigDTO.getCacheType();
                    tableName = cacheTableConfigDTO.getTableName();
                    tableColumns = cacheTableConfigDTO.getTableColumns();
                    tableColumnsType = cacheTableConfigDTO.getTableColumnsType();
                    mapColumns = cacheTableConfigDTO.getMapColumns();
                    whereClause = cacheTableConfigDTO.getWhereClause();
                    instanceId = cacheTableConfigDTO.getInstanceId();
                    if (tableName.contains(",")) {
                        isMultiTableCache = true;
                    }
                    log.info("cacheKey: " + cacheKey + " cacheType: " + cacheType + " tableName: " + tableName + " tableColumns: " + tableColumns + " tableColumnsType: " + tableColumnsType + " mapColumns: " + mapColumns + " whereClause: " + whereClause + " instanceId: " + instanceId);
                    int tableColumnSize = 0;
                    int tableColumnTypeSize = 0;
                    if (cacheType == 0) {
                        if (mapColumns != null && !mapColumns.equalsIgnoreCase("")) {
                            mapColTkn = new TokenizeString(mapColumns, ',');
                            mapColumnList = mapColTkn.getTokens();
                            isMapColumns = true;
                        }
                        configMap = new HashMap<String, CacheTableDataDTO>();
                    } else if (cacheType == 1) {
                        configAryList = new ArrayList<CacheTableDataDTO>();
                    } else if (cacheType == 2) {
                        if (mapColumns != null && !mapColumns.equalsIgnoreCase("")) {
                            mapColTkn = new TokenizeString(mapColumns, ',');
                            mapColumnList = mapColTkn.getTokens();
                        }
                        configMapAryList = new HashMap<Object, ArrayList>();
                    }
                    TokenizeString tableColumnTkn = new TokenizeString(tableColumns, ',');
                    tableColumnList = tableColumnTkn.getTokens();
                    tableColumnSize = tableColumnList.length;
                    TokenizeString tableColumnTypeTkn = new TokenizeString(tableColumnsType, ',');
                    tableColumnTypeList = tableColumnTypeTkn.getTokens();
                    tableColumnTypeSize = tableColumnTypeList.length;
                    if (tableColumnTypeSize == tableColumnSize) {
                        sql = this.buildSQLQuery(tableColumnList, tableName, whereClause);
                        Query query = this.entityManager.createNativeQuery(sql);
                        log.info("KEY: " + cacheKey + "\t ::::: SQL: " + sql);
                        List resultList = query.getResultList();
                        for (Object[] result : resultList) {
                            String mapColVal;
                            int i;
                            CacheTableDataDTO cacheTableDataDTO = new CacheTableDataDTO();
                            HashMap<String, String> tableData = new HashMap<String, String>();
                            Object synonymKey = null;
                            for (i = 0; i < tableColumnTypeList.length; ++i) {
                                String columnLabel = tableColumnList[i];
                                int dataType = Integer.parseInt(tableColumnTypeList[i].trim());
                                if (!isMultiTableCache) {
                                    tableData.put(columnLabel.trim(), String.valueOf(result[i]));
                                    continue;
                                }
                                TokenizeString columnLabelTkn = new TokenizeString(columnLabel.trim(), '.');
                                String[] columnLabelTknList = columnLabelTkn.getTokens();
                                tableData.put(columnLabelTknList[1].trim(), String.valueOf(result[i]));
                            }
                            cacheTableDataDTO.setNgTableData(tableData);
                            if (isMapColumns) {
                                for (i = 0; i < mapColumnList.length; ++i) {
                                    mapColVal = mapColumnList[i];
                                    synonymKey = synonymKey != null ? (String)synonymKey + "_" + tableData.get(mapColVal.trim()) : tableData.get(mapColVal.trim());
                                }
                                configMap.put((String)synonymKey, cacheTableDataDTO);
                                continue;
                            }
                            if (cacheType == 2) {
                                for (i = 0; i < mapColumnList.length; ++i) {
                                    mapColVal = mapColumnList[i];
                                    synonymKey = synonymKey != null ? (String)synonymKey + "_" + tableData.get(mapColVal.trim()) : tableData.get(mapColVal.trim());
                                }
                                ArrayList al = null;
                                if (configMapAryList.get(synonymKey) == null) {
                                    al = new ArrayList();
                                    al.add(cacheTableDataDTO);
                                } else {
                                    al = (ArrayList)configMapAryList.get(synonymKey);
                                    al.add(cacheTableDataDTO);
                                }
                                configMapAryList.put(synonymKey, al);
                                continue;
                            }
                            configAryList.add(cacheTableDataDTO);
                        }
                    } else {
                        log.error("ColumnType & Column are not matching for the Cache defined in the DB  - KEY: " + cacheKey);
                    }
                    if (cacheType == 0) {
                        tableDataMap.put(cacheKey, configMap);
                        continue;
                    }
                    if (cacheType == 1) {
                        tableDataMap.put(cacheKey, configAryList);
                        continue;
                    }
                    if (cacheType != 2) continue;
                    tableDataMap.put(cacheKey, configMapAryList);
                }
                catch (Exception e) {
                    log.error("Exception occured for processing DB Cache", (Throwable)e);
                }
            }
        }
        catch (Exception e) {
            log.error("Exception in NG TableDataDAO ", (Throwable)e);
        }
        finally {
            cacheTableConfig = null;
        }
        return tableDataMap;
    }

    public String buildSQLQuery(String[] tableColumnList, String tableName, String whereClause) {
        StringBuffer sql = new StringBuffer("SELECT ");
        for (int i = 0; i < tableColumnList.length; ++i) {
            sql.append(tableColumnList[i]);
            if (i >= tableColumnList.length - 1) continue;
            sql.append(", ");
        }
        sql.append(" FROM ").append(tableName);
        boolean whereUsed = false;
        if (whereClause != null && !whereClause.equals("")) {
            sql.append(" WHERE ").append(whereClause);
            whereUsed = true;
        }
        StringTokenizer st = null;
        ArrayList<String> instances = new ArrayList<String>();
        if (this.appInstanceIdManager.getInstanceId() != null) {
            st = new StringTokenizer(this.appInstanceIdManager.getInstanceId(), ",");
            while (st.hasMoreTokens()) {
                instances.add(st.nextToken());
            }
        } else {
            instances.add("SERVER1");
        }
        instances.add("");
        if (!whereUsed) {
            sql.append(" WHERE INSTANCE_ID in (");
        } else {
            sql.append(" AND INSTANCE_ID in (");
        }
        for (int i = 0; i < instances.size(); ++i) {
            sql.append("'").append((String)instances.get(i)).append("'");
            if (i >= instances.size() - 1) continue;
            sql.append(",");
        }
        sql.append(")");
        return sql.toString();
    }
}

