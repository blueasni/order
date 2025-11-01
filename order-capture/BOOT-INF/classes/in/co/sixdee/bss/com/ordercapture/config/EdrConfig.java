package in.co.sixdee.bss.com.ordercapture.config;

import in.co.sixdee.bss.com.edr.async.pool.EdrThreadPool;
import in.co.sixdee.bss.om.model.dto.OrderFlowContext;
import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EdrConfig {
   private EdrThreadPool edrThreadPool;
   @Value("${com.application.edr.maxPoolSize:1}")
   private int maxPoolSize;

   public void addToEdrPool(OrderFlowContext orderFlowContext) {
      this.edrThreadPool.addTask(orderFlowContext);
   }

   @PostConstruct
   void initiateThreadPools() {
      this.edrThreadPool = new EdrThreadPool(this.maxPoolSize, "edr-worker");
   }

   @PreDestroy
   void shutDownThread() {
      this.edrThreadPool.shutdown();
   }
}
