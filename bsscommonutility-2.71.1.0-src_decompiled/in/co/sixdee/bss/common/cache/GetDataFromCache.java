/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.collections.MapUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.springframework.stereotype.Component
 */
package in.co.sixdee.bss.common.cache;

import in.co.sixdee.bss.common.cache.CacheManager;
import in.co.sixdee.bss.common.cache.CacheTableDataDTO;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.collections.MapUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Component;

@Component
public class GetDataFromCache {
    private static final Logger log = LogManager.getLogger(GetDataFromCache.class);

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public String getCacheDetailsFromProp(String CacheKey, String ObjectKey) {
        String returnVal = null;
        HashMap objectMap = null;
        try {
            objectMap = (HashMap)CacheManager.getPropertyValues().get(CacheKey);
            if (MapUtils.isNotEmpty((Map)objectMap)) {
                returnVal = (String)objectMap.get(ObjectKey);
            } else {
                log.error("CacheMap got for Key:" + CacheKey + " IS NULL");
            }
        }
        finally {
            objectMap = null;
        }
        return returnVal;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CacheTableDataDTO getCacheDetailsFromDBMap(String CacheKey, String ObjectKey) {
        CacheTableDataDTO returnVal = null;
        HashMap objectMap = null;
        try {
            objectMap = (HashMap)CacheManager.getPropertyValues().get(CacheKey);
            if (MapUtils.isNotEmpty((Map)objectMap)) {
                returnVal = (CacheTableDataDTO)objectMap.get(ObjectKey);
            }
        }
        finally {
            objectMap = null;
        }
        return returnVal;
    }

    public HashMap<String, CacheTableDataDTO> getCacheDetailsFromDBMap(String CacheKey) {
        HashMap objectMap = null;
        objectMap = (HashMap)CacheManager.getPropertyValues().get(CacheKey);
        return objectMap;
    }

    public ArrayList<CacheTableDataDTO> getCacheDetailsFromDBList(String CacheKey) {
        ArrayList objectMap = null;
        objectMap = (ArrayList)CacheManager.getPropertyValues().get(CacheKey);
        return objectMap;
    }

    public ArrayList<CacheTableDataDTO> getCacheDetailsFromDBMapAryList(String CacheKey, String ObjectKey) {
        HashMap objectMap = null;
        ArrayList returnVal = null;
        objectMap = (HashMap)CacheManager.getPropertyValues().get(CacheKey);
        if (MapUtils.isNotEmpty((Map)objectMap)) {
            returnVal = (ArrayList)objectMap.get(ObjectKey);
        }
        return returnVal;
    }
}

