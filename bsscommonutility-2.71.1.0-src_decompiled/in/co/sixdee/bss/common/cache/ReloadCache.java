/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package in.co.sixdee.bss.common.cache;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.TimerTask;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ReloadCache
extends TimerTask {
    private static final Logger log = LogManager.getLogger(ReloadCache.class);

    @Override
    public void run() {
        String DATE_FORMAT = "dd-MM-yyyy HH:mm:ss:S";
        Calendar cal2 = Calendar.getInstance();
        SimpleDateFormat sdf = new SimpleDateFormat(DATE_FORMAT);
        String Time1 = sdf.format(cal2.getTime());
        log.info("Cache Reloading process is over :" + Time1);
        log.info("----------------------------------------------------");
    }
}

