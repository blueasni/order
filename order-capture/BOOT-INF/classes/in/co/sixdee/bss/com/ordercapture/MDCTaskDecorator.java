package in.co.sixdee.bss.com.ordercapture;

import java.util.Map;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.slf4j.MDC;
import org.springframework.core.task.TaskDecorator;

public class MDCTaskDecorator implements TaskDecorator {
   private static final Logger log = LogManager.getLogger(MDCTaskDecorator.class);

   public Runnable decorate(Runnable runnable) {
      Map<String, String> contextMap = MDC.getCopyOfContextMap();
      return () -> {
         try {
            MDC.setContextMap(contextMap);
            runnable.run();
         } finally {
            MDC.clear();
         }
      };
   }
}
