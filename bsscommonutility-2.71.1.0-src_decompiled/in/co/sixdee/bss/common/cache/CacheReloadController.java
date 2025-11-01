/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.springframework.beans.factory.annotation.Autowired
 *  org.springframework.web.bind.annotation.GetMapping
 *  org.springframework.web.bind.annotation.RequestMapping
 *  org.springframework.web.bind.annotation.RestController
 */
package in.co.sixdee.bss.common.cache;

import in.co.sixdee.bss.common.cache.CacheManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class CacheReloadController {
    private static final Logger log = LogManager.getLogger(CacheReloadController.class);
    @Autowired
    CacheManager cacheManager;

    @GetMapping(value={"/CacheReload"})
    public String reloadCache() {
        try {
            this.cacheManager.initCache();
        }
        catch (Exception e) {
            log.error("Exception:::::;", (Throwable)e);
        }
        return "Reloaded cache successfully......................";
    }
}

