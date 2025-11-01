/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonInclude$Include
 *  com.fasterxml.jackson.core.JsonProcessingException
 *  com.fasterxml.jackson.core.type.TypeReference
 *  com.fasterxml.jackson.databind.DeserializationFeature
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  com.fasterxml.jackson.databind.PropertyNamingStrategy
 *  com.fasterxml.jackson.databind.SerializationFeature
 *  com.google.gson.JsonParser
 *  org.apache.commons.lang3.StringUtils
 */
package in.co.sixdee.bss.common.util;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.PropertyNamingStrategy;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.util.Collection;
import org.apache.commons.lang3.StringUtils;

public final class JsonUtils {
    protected JsonUtils() {
    }

    public static String marshall(Object value, PropertyNamingStrategy namingStrategy) throws Exception {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.setDefaultPropertyInclusion(JsonInclude.Include.NON_NULL);
            objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
            if (namingStrategy != null) {
                objectMapper.setPropertyNamingStrategy(namingStrategy);
            }
            return objectMapper.writeValueAsString(value);
        }
        catch (JsonProcessingException jpe) {
            throw new Exception("Failed to marshall object", jpe);
        }
    }

    public static <T extends Collection<?>> T unmarshall(String source, TypeReference<T> typeReference) throws Exception {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            objectMapper.setDefaultPropertyInclusion(JsonInclude.Include.NON_NULL);
            if (StringUtils.isNotBlank((CharSequence)source)) {
                return (T)((Collection)objectMapper.readValue(source, typeReference));
            }
            return (T)((Collection)objectMapper.readValue("[]", typeReference));
        }
        catch (IOException ioe) {
            throw new Exception("Failed to read JSON value", ioe);
        }
    }

    public static <T> T unmarshall(String source, Class<T> clazz) throws Exception {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            objectMapper.setDefaultPropertyInclusion(JsonInclude.Include.NON_NULL);
            if (StringUtils.isNotBlank((CharSequence)source)) {
                return (T)objectMapper.readValue(source, clazz);
            }
            return null;
        }
        catch (IOException ioe) {
            throw new Exception("Failed to read JSON value", ioe);
        }
    }

    public static boolean isJson(String source) {
        if (source == null) {
            return false;
        }
        try {
            JsonParser.parseString((String)source);
        }
        catch (Exception e) {
            return false;
        }
        return true;
    }
}

