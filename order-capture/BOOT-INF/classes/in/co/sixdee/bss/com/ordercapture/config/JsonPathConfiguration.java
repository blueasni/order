package in.co.sixdee.bss.com.ordercapture.config;

import com.jayway.jsonpath.Option;
import com.jayway.jsonpath.Configuration.Defaults;
import com.jayway.jsonpath.spi.json.JacksonJsonProvider;
import com.jayway.jsonpath.spi.json.JsonProvider;
import com.jayway.jsonpath.spi.mapper.JacksonMappingProvider;
import com.jayway.jsonpath.spi.mapper.MappingProvider;
import java.util.EnumSet;
import java.util.Set;
import javax.annotation.PostConstruct;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JsonPathConfiguration {
   @PostConstruct
   protected void initJsonPathConfigs() {
      com.jayway.jsonpath.Configuration.setDefaults(new Defaults() {
         private final JsonProvider jsonProvider = new JacksonJsonProvider();
         private final MappingProvider mappingProvider = new JacksonMappingProvider();

         public JsonProvider jsonProvider() {
            return this.jsonProvider;
         }

         public MappingProvider mappingProvider() {
            return this.mappingProvider;
         }

         public Set<Option> options() {
            return EnumSet.noneOf(Option.class);
         }
      });
   }
}
