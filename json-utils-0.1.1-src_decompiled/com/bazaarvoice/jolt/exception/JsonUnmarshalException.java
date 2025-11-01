/*
 * Decompiled with CFR 0.152.
 */
package com.bazaarvoice.jolt.exception;

public class JsonUnmarshalException
extends RuntimeException {
    public JsonUnmarshalException(String msg) {
        super(msg);
    }

    public JsonUnmarshalException(String msg, Throwable t) {
        super(msg, t);
    }
}

