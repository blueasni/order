package in.co.sixdee.bss.com.ordercapture.config.messaging;

import in.co.sixdee.bss.com.ordercapture.service.OrderService;
import in.co.sixdee.bss.om.model.dto.OrderFlowContext;
import java.util.function.Consumer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MessageListener {
   protected final OrderService orderService;

   @Bean
   public Consumer<OrderFlowContext> recieveBatchOrderMessages() {
      return this.orderService::processOrder;
   }

   public MessageListener(final OrderService orderService) {
      this.orderService = orderService;
   }
}
