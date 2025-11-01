/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.beans.factory.annotation.Autowired
 *  org.springframework.stereotype.Service
 */
package in.co.sixdee.bss.common.cache.dao;

import in.co.sixdee.bss.common.cache.CacheTableConfigDTO;
import in.co.sixdee.bss.common.cache.domain.CacheMetaDataConfigEntity;
import in.co.sixdee.bss.common.cache.repo.CacheTableRepository;
import in.co.sixdee.bss.common.core.AppInstanceIdManager;
import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CacheConfigDAO {
    private static final Logger log = LoggerFactory.getLogger(CacheConfigDAO.class);
    @Autowired
    private CacheTableRepository cacheTableRepository;
    @Autowired
    AppInstanceIdManager appInstanceIdManager;

    public ArrayList<CacheTableConfigDTO> getTableConfigList() {
        ArrayList<CacheTableConfigDTO> tableConfigList = null;
        log.info("SQL : SELECT CACHE_KEY, TYPE_OF_CACHE, TABLE_NAME, TABLE_COLUMNS, TABLE_COLUMNS_TYPE, MAPPING_COLUMNS, WHERE_CLAUSE, INSTANCE_ID FROM NG_TABLE_CONFIG where (INSTANCE_ID=" + this.appInstanceIdManager.getInstanceId() + " OR INSTANCE_ID=null) AND APP_NAME LIKE '%" + this.appInstanceIdManager.getAppName() + "%'");
        List<CacheMetaDataConfigEntity> tableConfigs = this.cacheTableRepository.getTableConfig(this.appInstanceIdManager.getInstanceId(), this.appInstanceIdManager.getAppName());
        if (tableConfigs != null) {
            tableConfigList = new ArrayList<CacheTableConfigDTO>();
            for (CacheMetaDataConfigEntity config : tableConfigs) {
                tableConfigList.add(new CacheTableConfigDTO(config.getCacheKey() != null ? config.getCacheKey().trim().toUpperCase() : "", config.getCacheType(), config.getTableName() != null ? config.getTableName().trim().toUpperCase() : "", config.getTableColumns() != null ? config.getTableColumns().trim().toUpperCase() : "", config.getTableColumnsType() != null ? config.getTableColumnsType().trim().toUpperCase() : "", config.getMapColumns() != null ? config.getMapColumns().trim().toUpperCase() : "", config.getWhereClause() != null ? config.getWhereClause().trim().toUpperCase() : "", config.getInstanceId() != null ? config.getInstanceId().trim().toUpperCase() : ""));
            }
        }
        return tableConfigList;
    }
}

