/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.jayway.jsonpath.DocumentContext
 *  com.jayway.jsonpath.JsonPath
 *  com.jayway.jsonpath.PathNotFoundException
 *  com.jayway.jsonpath.Predicate
 *  org.apache.commons.lang3.ObjectUtils
 *  org.apache.commons.lang3.StringUtils
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 */
package in.co.sixdee.bss.com.edr;

import com.jayway.jsonpath.DocumentContext;
import com.jayway.jsonpath.JsonPath;
import com.jayway.jsonpath.PathNotFoundException;
import com.jayway.jsonpath.Predicate;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class EdrFormatter {
    private static final Logger log = LoggerFactory.getLogger(EdrFormatter.class);
    public static final EdrFormatter INSTANCE = new EdrFormatter();
    private final Map<String, EDRWrapper> patternMap = new HashMap<String, EDRWrapper>();

    private synchronized EDRWrapper patternToMap(String key, String pattern) {
        EDRWrapper wrapper = null;
        try {
            if (StringUtils.isEmpty((CharSequence)pattern)) {
                throw new NullPointerException("pattern not passing: it is " + pattern);
            }
            if (wrapper == null) {
                HashMap<String, Integer> map = new HashMap<String, Integer>();
                String[] fields = pattern.split("\\|");
                int length = 0;
                for (String element : fields) {
                    if (Objects.nonNull(element) && element.startsWith("{") && element.endsWith("}")) {
                        String[] f = element.replace("{", "").replace("}", "").split("\\,");
                        int index = Integer.parseInt(f[0].trim());
                        map.put(f.length > 1 ? f[1].trim() : "-1", index);
                    } else {
                        map.put(element, length);
                    }
                    ++length;
                }
                wrapper = new EDRWrapper(length, map);
                this.patternMap.put(key, wrapper);
            }
        }
        catch (Exception e) {
            log.error("Error loading tranformation :  " + e.getMessage(), (Throwable)e);
            throw e;
        }
        return wrapper;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public String format(String key, String pattern, Object json, Map<String, Object> edrVariableMap) {
        Object[] edrEntries = null;
        EDRWrapper params = null;
        String edrLine = null;
        try {
            params = this.patternToMap(key, pattern);
            edrEntries = new String[params.length];
            Arrays.fill(edrEntries, "");
            DocumentContext context = JsonPath.parse((String)json.toString());
            for (Map.Entry<String, Integer> entry : params.map.entrySet()) {
                if (entry.getKey().startsWith("$")) {
                    try {
                        Object result = context.read(entry.getKey(), new Predicate[0]);
                        if (result instanceof List) {
                            String rhs = StringUtils.join((Object[])new Object[]{result, ","});
                            edrEntries[entry.getValue().intValue()] = rhs.substring(1, rhs.length() - 2).replaceAll("\\\"", "");
                            continue;
                        }
                        if (!(result instanceof String) && !(result instanceof Integer) && !(result instanceof Boolean) && !(result instanceof Float) && !(result instanceof Double) && !(result instanceof Long)) continue;
                        edrEntries[entry.getValue().intValue()] = String.valueOf(result);
                    }
                    catch (PathNotFoundException pathNotFoundException) {}
                    continue;
                }
                if (ObjectUtils.isNotEmpty((Object)edrVariableMap.get(entry.getKey()))) {
                    edrEntries[entry.getValue().intValue()] = (String)edrVariableMap.get(entry.getKey());
                    continue;
                }
                edrEntries[entry.getValue().intValue()] = entry.getKey();
            }
            edrLine = String.join((CharSequence)"|", (CharSequence[])edrEntries);
        }
        catch (Exception e) {
            log.error("Error formatting " + e.getMessage() + e, (Throwable)e);
        }
        finally {
            edrEntries = null;
            params = null;
        }
        return edrLine;
    }

    private class EDRWrapper {
        int length = 0;
        Map<String, Integer> map = null;

        EDRWrapper(int length, Map<String, Integer> map) {
            this.length = length;
            this.map = map;
        }

        public int getLength() {
            return this.length;
        }

        public void setLength(int length) {
            this.length = length;
        }

        public Map<String, Integer> getMap() {
            return this.map;
        }

        public void setMap(Map<String, Integer> map) {
            this.map = map;
        }
    }
}

