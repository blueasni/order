/*
 * Decompiled with CFR 0.152.
 */
package in.co.sixdee.bss.common.util;

import java.util.UUID;

public class UUIDGenerator {
    public static String createUniqueId() {
        return UUID.randomUUID().toString().toUpperCase().replace("-", "");
    }
}

