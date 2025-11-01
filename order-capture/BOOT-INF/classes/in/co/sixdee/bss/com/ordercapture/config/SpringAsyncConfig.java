package in.co.sixdee.bss.com.ordercapture.config;

import in.co.sixdee.bss.com.ordercapture.MDCTaskDecorator;
import java.util.concurrent.Executor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

@Configuration
@EnableAsync
public class SpringAsyncConfig {
   @Value("${app.executor.decomposition.queue-capacity:100}")
   int decompositionQueueCapacity;
   @Value("${app.executor.decomposition.core-pool-size:5}")
   int decompositionCorePoolSize;
   @Value("${app.executor.decomposition.max-pool-size:10}")
   int decompositionMaxPoolSize;

   @Bean(
      name = {"decompositionThreadPoolTaskExecutor"}
   )
   public Executor decompositionThreadPoolTaskExecutor() {
      ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
      executor.setCorePoolSize(this.decompositionCorePoolSize);
      executor.setQueueCapacity(this.decompositionQueueCapacity);
      executor.setMaxPoolSize(this.decompositionMaxPoolSize);
      executor.setThreadNamePrefix("Decomposition-");
      executor.setTaskDecorator(new MDCTaskDecorator());
      executor.initialize();
      return executor;
   }
}
