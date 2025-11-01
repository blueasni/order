package in.co.sixdee.bss.com.ordercapture.service.pendingordervalidation;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.jayway.jsonpath.Configuration;
import com.jayway.jsonpath.DocumentContext;
import com.jayway.jsonpath.JsonPath;
import com.jayway.jsonpath.Predicate;
import com.jayway.jsonpath.spi.json.GsonJsonProvider;
import com.jayway.jsonpath.spi.mapper.GsonMappingProvider;
import in.co.sixdee.bss.common.cache.CacheTableDataDTO;
import org.apache.commons.lang3.StringUtils;

public class JsonPathParser implements GenericParser {
   private DocumentContext CONTEXT = null;

   @Override
   public Object parse(String input, Object object) throws Exception {
      Object node = null;

      try {
         if (object instanceof CacheTableDataDTO) {
            CacheTableDataDTO ngTableDataDTO = (CacheTableDataDTO)object;
            String spec = (String)ngTableDataDTO.getNgTableData().get("SPEC");
            node = this.CONTEXT.read(spec, new Predicate[0]);
         } else {
            if (!(object instanceof String)) {
               throw new RuntimeException("Type not found: " + object.getClass().getName());
            }

            node = this.CONTEXT.read((String)object, new Predicate[0]);
         }
      } finally {
         if (node != null) {
            return this.convertAndSend(node);
         }
      }

      return node;
   }

   private Object convertAndSend(Object node) {
      if (node instanceof JsonPrimitive) {
         return ((JsonElement)node).getAsString();
      } else if (node instanceof JsonObject) {
         return ((JsonElement)node).getAsJsonObject();
      } else {
         return node instanceof JsonArray ? ((JsonElement)node).getAsJsonArray() : null;
      }
   }

   @Override
   public void init(String input) {
      Configuration GSON_CONFIGURATION = Configuration.builder().mappingProvider(new GsonMappingProvider()).jsonProvider(new GsonJsonProvider()).build();
      this.CONTEXT = JsonPath.using(GSON_CONFIGURATION).parse(input);
   }

   public boolean set(String jsonPath, Object value) {
      boolean result = false;
      if (StringUtils.isNotEmpty(jsonPath)) {
         this.CONTEXT.set(jsonPath, value, new Predicate[0]);
         return true;
      } else {
         return result;
      }
   }

   public String getJsonAsString() {
      Gson gson = new GsonBuilder().disableHtmlEscaping().create();
      return gson.toJson((JsonElement)this.CONTEXT.json());
   }
}
