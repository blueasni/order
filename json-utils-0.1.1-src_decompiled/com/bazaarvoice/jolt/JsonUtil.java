/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.core.type.TypeReference
 */
package com.bazaarvoice.jolt;

import com.fasterxml.jackson.core.type.TypeReference;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

public interface JsonUtil {
    public Object jsonToObject(String var1);

    public Object jsonToObject(String var1, String var2);

    public Object jsonToObject(InputStream var1);

    public Map<String, Object> jsonToMap(String var1);

    public Map<String, Object> jsonToMap(String var1, String var2);

    public Map<String, Object> jsonToMap(InputStream var1);

    public List<Object> jsonToList(String var1);

    public List<Object> jsonToList(String var1, String var2);

    public List<Object> jsonToList(InputStream var1);

    public Object filepathToObject(String var1);

    public Map<String, Object> filepathToMap(String var1);

    public List<Object> filepathToList(String var1);

    public Object classpathToObject(String var1);

    public Map<String, Object> classpathToMap(String var1);

    public List<Object> classpathToList(String var1);

    @Deprecated
    public <T> T jsonTo(String var1, TypeReference<T> var2);

    @Deprecated
    public <T> T jsonTo(InputStream var1, TypeReference<T> var2);

    public <T> T stringToType(String var1, TypeReference<T> var2);

    public <T> T stringToType(String var1, Class<T> var2);

    public <T> T classpathToType(String var1, TypeReference<T> var2);

    public <T> T classpathToType(String var1, Class<T> var2);

    public <T> T fileToType(String var1, TypeReference<T> var2);

    public <T> T fileToType(String var1, Class<T> var2);

    public <T> T streamToType(InputStream var1, TypeReference<T> var2);

    public <T> T streamToType(InputStream var1, Class<T> var2);

    public String toJsonString(Object var1);

    public String toPrettyJsonString(Object var1);

    public Object cloneJson(Object var1);
}

