/*
 * Decompiled with CFR 0.152.
 */
package in.co.sixdee.bss.common.util;

public enum TransportMethodType {
    GET("get"),
    POST("post"),
    DELETE("delete"),
    PUT("put");

    private String name;

    private TransportMethodType(String name) {
        this.name = name;
    }

    public static final TransportMethodType nameOf(String name) throws IllegalArgumentException {
        for (TransportMethodType tp : TransportMethodType.values()) {
            if (!tp.getName().equalsIgnoreCase(name)) continue;
            return tp;
        }
        throw new IllegalArgumentException("No enum const TransportMethodType with name as " + name);
    }

    public String getName() {
        return this.name;
    }
}

