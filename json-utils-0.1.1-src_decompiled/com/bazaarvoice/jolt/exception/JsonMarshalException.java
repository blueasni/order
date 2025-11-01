/*
 * Decompiled with CFR 0.152.
 */
package com.bazaarvoice.jolt.exception;

public class JsonMarshalException
extends RuntimeException {
    public JsonMarshalException(String msg) {
        super(msg);
    }

    public JsonMarshalException(String msg, Throwable t) {
        super(msg, t);
    }
}

