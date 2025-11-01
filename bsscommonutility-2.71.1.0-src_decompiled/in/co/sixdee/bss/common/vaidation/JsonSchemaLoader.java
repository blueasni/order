/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  com.networknt.schema.JsonSchema
 *  com.networknt.schema.JsonSchemaFactory
 *  com.networknt.schema.SpecVersion$VersionFlag
 *  javax.annotation.PostConstruct
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.springframework.beans.factory.annotation.Autowired
 *  org.springframework.core.io.ClassPathResource
 *  org.springframework.stereotype.Component
 */
package in.co.sixdee.bss.common.vaidation;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.networknt.schema.JsonSchema;
import com.networknt.schema.JsonSchemaFactory;
import com.networknt.schema.SpecVersion;
import in.co.sixdee.bss.common.cache.CacheTableDataDTO;
import in.co.sixdee.bss.common.cache.GetDataFromCache;
import in.co.sixdee.bss.common.core.CommonException;
import in.co.sixdee.bss.common.vaidation.SchemaNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.PostConstruct;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

@Component
public class JsonSchemaLoader {
    private static final Logger log = LogManager.getLogger(JsonSchemaLoader.class);
    Map<String, JsonSchema> schemaMap;
    @Autowired
    private GetDataFromCache cache;
    @Autowired
    private ObjectMapper objectMapper;
    private JsonSchemaFactory factory;
    private String schemaDirectory;

    @PostConstruct
    public void init() {
        this.factory = JsonSchemaFactory.builder((JsonSchemaFactory)JsonSchemaFactory.getInstance((SpecVersion.VersionFlag)SpecVersion.VersionFlag.V7)).objectMapper(this.objectMapper).build();
        this.initSchemaDirectory();
        this.schemaMap = new HashMap<String, JsonSchema>();
    }

    private void initSchemaDirectory() {
        CacheTableDataDTO appConfig = this.cache.getCacheDetailsFromDBMap("APPLICATION_CONFIG", "SCHEMA_DIRECTORY");
        if (appConfig == null) {
            return;
        }
        this.schemaDirectory = appConfig.getNgTableData().get("CONFIG_VALUE");
    }

    private String getSchema(String operation) {
        CacheTableDataDTO payloadValidationConfig = this.cache.getCacheDetailsFromDBMap("PAYLOAD_VALIDATION_CONFIG", operation);
        if (payloadValidationConfig == null) {
            return null;
        }
        return payloadValidationConfig.getNgTableData().get("JSON_SCHEMA");
    }

    public JsonSchema loadSchema(String operation) {
        if (operation == null) {
            throw new CommonException("Unable load validation schema for operation");
        }
        String schema = this.getSchema(operation);
        if (schema == null) {
            throw new CommonException("Unable load validation schema");
        }
        return this.factory.getSchema(schema);
    }

    public synchronized JsonSchema loadSchemaFromFilePath(String operation) {
        if (operation == null) {
            throw new CommonException("Unable load validation schema");
        }
        JsonSchema schema = this.schemaMap.get(operation);
        if (schema == null) {
            String schemaPath = this.schemaDirectory + "schemas/" + operation + ".json";
            log.info("Loading schema from path {}", (Object)schemaPath);
            try (InputStream resource = new ClassPathResource(schemaPath).getInputStream();){
                schema = this.factory.getSchema(resource);
            }
            catch (IOException e) {
                throw new SchemaNotFoundException(e.getMessage());
            }
        }
        return schema;
    }
}

