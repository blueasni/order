/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.databind.JsonNode
 *  com.networknt.schema.JsonSchema
 *  com.networknt.schema.ValidationMessage
 *  org.apache.commons.collections.MapUtils
 *  org.apache.commons.lang3.ObjectUtils
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.springframework.beans.factory.annotation.Autowired
 *  org.springframework.stereotype.Component
 */
package in.co.sixdee.bss.common.vaidation;

import com.fasterxml.jackson.databind.JsonNode;
import com.networknt.schema.JsonSchema;
import com.networknt.schema.ValidationMessage;
import in.co.sixdee.bss.common.cache.GetDataFromCache;
import in.co.sixdee.bss.common.core.CommonException;
import in.co.sixdee.bss.common.core.ErrorDetail;
import in.co.sixdee.bss.common.vaidation.JsonSchemaLoader;
import in.co.sixdee.bss.common.vaidation.SchemaNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ValidationUtils {
    private static final Logger log = LogManager.getLogger(ValidationUtils.class);
    @Autowired
    JsonSchemaLoader jsonSchemaLoader;
    @Autowired
    protected GetDataFromCache cache;

    public List<String> validateHeaders(Map<String, ArrayList<String>> headersMap) {
        List<Object> missingHeaders = null;
        String[] candidates = null;
        try {
            if (StringUtils.isNotEmpty((CharSequence)this.getHeaders())) {
                candidates = this.getHeaders().split(",");
                missingHeaders = new ArrayList();
                if (MapUtils.isNotEmpty(headersMap)) {
                    for (String candidate : candidates) {
                        if (!ObjectUtils.isEmpty(headersMap.get(candidate))) continue;
                        missingHeaders.add(candidate);
                    }
                } else {
                    missingHeaders = Arrays.asList(candidates);
                }
            }
        }
        catch (Exception e) {
            log.error("Exception occurred in validateHeaders " + e, (Throwable)e);
        }
        return missingHeaders;
    }

    public List<ErrorDetail> validateRequest(String operation, JsonNode requestJson) {
        if (requestJson == null) {
            throw new CommonException("Unable to complete request validation. cause: request json is invalid");
        }
        try {
            JsonSchema schema = this.jsonSchemaLoader.loadSchema(operation);
            Set errors = schema.validate(requestJson);
            return this.createValidationErrors(errors);
        }
        catch (SchemaNotFoundException se) {
            throw new CommonException(se.getMessage());
        }
    }

    protected List<ErrorDetail> createValidationErrors(Set<ValidationMessage> validationErrors) {
        ArrayList<ErrorDetail> errorList = new ArrayList<ErrorDetail>();
        validationErrors.forEach(validationError -> {
            ErrorDetail error = new ErrorDetail();
            error.setMessage(validationError.getMessage());
            String[] errorField = error.getMessage().split(":");
            error.setField(errorField[0].substring(2));
            errorList.add(error);
        });
        return errorList;
    }

    public List<String> getUrlPatterns() {
        List<String> urlPatterns = null;
        String urlValues = null;
        try {
            urlPatterns = new ArrayList<String>();
            if (ObjectUtils.isNotEmpty((Object)this.cache.getCacheDetailsFromDBMap("OM_APPLICATION_CONFIG", "URL_PATTERNS"))) {
                urlValues = this.cache.getCacheDetailsFromDBMap("OM_APPLICATION_CONFIG", "URL_PATTERNS").getNgTableData().get("CONFIG_VALUE");
            }
            if (ObjectUtils.isNotEmpty(urlValues)) {
                urlPatterns = Arrays.asList(urlValues.split(","));
            }
        }
        catch (Exception e) {
            log.error("Exception occured::::", (Throwable)e);
        }
        return urlPatterns;
    }

    public String getHeaders() {
        String headers = null;
        if (ObjectUtils.isNotEmpty((Object)this.cache.getCacheDetailsFromDBMap("OM_APPLICATION_CONFIG", "MANDATORY_HEADERS"))) {
            headers = this.cache.getCacheDetailsFromDBMap("OM_APPLICATION_CONFIG", "MANDATORY_HEADERS").getNgTableData().get("CONFIG_VALUE");
        }
        if (StringUtils.isNotEmpty(headers)) {
            headers = headers.toLowerCase();
        }
        return headers;
    }
}

