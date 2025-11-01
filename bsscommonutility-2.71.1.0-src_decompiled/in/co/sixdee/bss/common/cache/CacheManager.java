/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.ObjectUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.springframework.beans.factory.annotation.Autowired
 *  org.springframework.stereotype.Component
 */
package in.co.sixdee.bss.common.cache;

import in.co.sixdee.bss.common.cache.CacheProperties;
import in.co.sixdee.bss.common.cache.CacheTableConfigDTO;
import in.co.sixdee.bss.common.cache.ReloadCache;
import in.co.sixdee.bss.common.cache.dao.CacheConfigDAO;
import in.co.sixdee.bss.common.cache.dao.CacheDataDAO;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CacheManager {
    private static final Logger log = LogManager.getLogger(CacheManager.class);
    @Autowired
    CacheProperties cacheProperties;
    @Autowired
    private CacheConfigDAO cacheConfigDAO;
    @Autowired
    private CacheDataDAO cacheDataDAO;
    public static Map<String, Serializable> util = new ConcurrentHashMap<String, Serializable>();
    private static ArrayList<CacheTableConfigDTO> ngTableConfigDao = null;
    private static Map<String, Serializable> _ngTableData = null;
    private static ArrayList<CacheTableConfigDTO> _ngTableConfig = null;
    private static Timer timer;
    private static boolean isFirstTimesCacheLoad;

    public static boolean isFirstTimesCacheLoad() {
        return isFirstTimesCacheLoad;
    }

    public static void setFirstTimesCacheLoad(boolean isFirstTimesCacheLoad) {
        CacheManager.isFirstTimesCacheLoad = isFirstTimesCacheLoad;
    }

    public static Map<String, Serializable> getPropertyValues() {
        return util;
    }

    public void initCache() {
        log.info("***** initiating app cache *****");
        ArrayList<CacheTableConfigDTO> cacheTables = this.cacheConfigDAO.getTableConfigList();
        if (cacheTables == null || cacheTables.isEmpty()) {
            log.info("No cache tables found.");
            return;
        }
        log.info("below cache tables are found");
        cacheTables.forEach(s -> log.info(s.getTableName()));
        HashMap<String, Serializable> cacheData = this.cacheDataDAO.getCacheTableData(cacheTables);
        if (ObjectUtils.isNotEmpty(cacheData)) {
            util.putAll(cacheData);
        }
        this.loadCache();
    }

    public synchronized void reloadCache() {
        isFirstTimesCacheLoad = false;
        this.reInitializeCache();
        timer.cancel();
        timer.purge();
        timer = null;
        this.loadCache();
    }

    public synchronized void reInitializeCache() {
        _ngTableConfig = this.cacheConfigDAO.getTableConfigList();
        if (_ngTableConfig != null && _ngTableConfig.size() != 0) {
            ngTableConfigDao = _ngTableConfig;
        }
        _ngTableData = this.cacheDataDAO.getNGTableData(ngTableConfigDao);
        HashMap ngTableDataDao = null;
        if (_ngTableData != null && _ngTableData.size() != 0) {
            ngTableDataDao = (HashMap)_ngTableData;
            util.putAll(ngTableDataDao);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public synchronized void loadCache() {
        ReloadCache reloadCache = new ReloadCache();
        timer = new Timer("COMCacheReloadTimer");
        try {
            long cacheReloadInterval = this.cacheProperties.getReloadInterval() > 0L ? this.cacheProperties.getReloadInterval() : 3000L;
            timer.scheduleAtFixedRate((TimerTask)reloadCache, cacheReloadInterval * 1000L, cacheReloadInterval * 1000L);
        }
        finally {
            reloadCache = null;
        }
    }

    static {
        isFirstTimesCacheLoad = true;
    }
}

