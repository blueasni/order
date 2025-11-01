/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.slf4j.MDC
 */
package in.co.sixdee.bss.common.logging;

import org.slf4j.MDC;

public class MdcAccess {
    public static void remove(String key) {
        MDC.remove((String)key);
    }

    public static String get(String key) {
        return MDC.get((String)key);
    }

    public static void put(String key, String value) {
        MDC.put((String)key, (String)value);
    }
}

