package in.co.sixdee.bss.com.ordercapture.config;

import in.co.sixdee.bss.common.logging.aop.LoggingAspect;
import in.co.sixdee.bss.common.logging.aop.PerformanceLoggingAspect;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.core.env.Environment;

@Configuration
@EnableAspectJAutoProxy
public class LoggingAspectConfiguration {
   @Bean
   public LoggingAspect loggingAspect(Environment environment) {
      return new LoggingAspect(environment);
   }

   @Bean
   @ConditionalOnProperty(
      value = {"app.logging.log-method-execution-time"},
      havingValue = "true",
      matchIfMissing = false
   )
   public PerformanceLoggingAspect performanceLoggingAspect(Environment environment) {
      return new PerformanceLoggingAspect(environment);
   }
}
