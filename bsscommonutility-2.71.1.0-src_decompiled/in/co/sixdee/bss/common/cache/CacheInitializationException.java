/*
 * Decompiled with CFR 0.152.
 */
package in.co.sixdee.bss.common.cache;

public class CacheInitializationException
extends RuntimeException {
    public CacheInitializationException(String msg) {
        super(msg);
    }

    public CacheInitializationException(String code, String msg) {
        super(code + "::" + msg);
    }
}

