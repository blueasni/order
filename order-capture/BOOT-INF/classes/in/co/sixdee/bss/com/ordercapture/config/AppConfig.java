package in.co.sixdee.bss.com.ordercapture.config;

import in.co.sixdee.bss.common.cache.CacheManager;
import in.co.sixdee.bss.common.config.AppProperties;
import in.co.sixdee.bss.common.connector.RestConnector;
import in.co.sixdee.bss.common.core.AppInstanceIdManager;
import in.co.sixdee.bss.common.logging.LoggingInterceptor;
import in.co.sixdee.bss.common.logging.MDCFilter;
import in.co.sixdee.bss.common.vaidation.ValidationUtils;
import javax.annotation.PostConstruct;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient.Builder;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class AppConfig implements WebMvcConfigurer {
   private final LoggingInterceptor loggingInterceptor;
   private final CacheManager cacheManager;
   private final AppInstanceIdManager appInstanceIdManager;
   private final ValidationUtils validationUtils;

   public void addInterceptors(InterceptorRegistry registry) {
      registry.addInterceptor(this.loggingInterceptor);
   }

   @PostConstruct
   public void initApp() {
      this.cacheManager.initCache();
   }

   @Bean
   public FilterRegistrationBean<MDCFilter> mdcFilter() {
      FilterRegistrationBean<MDCFilter> registrationBean = new FilterRegistrationBean();
      registrationBean.setFilter(new MDCFilter(this.appInstanceIdManager, this.validationUtils));
      registrationBean.addUrlPatterns(new String[]{"/*"});
      return registrationBean;
   }

   @Bean
   public RestConnector restConnector(Builder webClientBuilder, AppProperties applicationProperties) {
      return new RestConnector(webClientBuilder, applicationProperties);
   }

   public AppConfig(
      final LoggingInterceptor loggingInterceptor,
      final CacheManager cacheManager,
      final AppInstanceIdManager appInstanceIdManager,
      final ValidationUtils validationUtils
   ) {
      this.loggingInterceptor = loggingInterceptor;
      this.cacheManager = cacheManager;
      this.appInstanceIdManager = appInstanceIdManager;
      this.validationUtils = validationUtils;
   }
}
