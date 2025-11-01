/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.bazaarvoice.jolt.Chainr
 *  com.bazaarvoice.jolt.JsonUtils
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.commons.text.StringSubstitutor
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.springframework.beans.factory.annotation.Autowired
 *  org.springframework.stereotype.Component
 */
package in.co.sixdee.bss.common.jolt;

import com.bazaarvoice.jolt.Chainr;
import com.bazaarvoice.jolt.JsonUtils;
import in.co.sixdee.bss.common.cache.CacheTableDataDTO;
import in.co.sixdee.bss.common.cache.GetDataFromCache;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.text.StringSubstitutor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class JoltUtils {
    private static final Logger log = LogManager.getLogger(JoltUtils.class);
    @Autowired
    private GetDataFromCache cache;

    protected String getTransformation(String spec, String feature, String ... args) throws Exception {
        String transformation;
        block5: {
            transformation = null;
            CacheTableDataDTO specConfig = null;
            try {
                if (StringUtils.isNotEmpty((CharSequence)spec) && StringUtils.isNotEmpty((CharSequence)feature)) {
                    specConfig = this.cache.getCacheDetailsFromDBMap("COM_JOLT_SPECS_CONFIG", feature + "_" + spec);
                    if (Objects.nonNull(specConfig)) {
                        transformation = specConfig.getNgTableData().get("SPEC");
                        log.info("spec loaded successfully for spec_key {}", (Object)spec);
                    } else {
                        log.info("spec not found for order_type {} and spec_key {}", (Object)feature, (Object)spec);
                    }
                    break block5;
                }
                throw new Exception("transformation is not valid......");
            }
            catch (Exception e) {
                log.fatal("Error loading transformation :  " + e.getMessage(), (Throwable)e);
                throw e;
            }
        }
        return transformation;
    }

    public String convert(String spec, String feature, Object inputJSON, Map<String, String> values) throws Exception {
        String transformation = new StringSubstitutor((Map)(values != null ? values : new HashMap())).replace(this.getTransformation(spec, feature, new String[0]));
        return JsonUtils.toPrettyJsonString((Object)Chainr.fromSpec((Object)JsonUtils.jsonToList((String)transformation)).transform(inputJSON));
    }

    public Object readFromDbSpec(String spec, String feature) throws Exception {
        return JsonUtils.jsonToObject((String)this.getTransformation(spec, feature, new String[0]));
    }
}

