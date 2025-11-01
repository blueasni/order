package in.co.sixdee.bss.com.ordercapture.config.messaging;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.integration.support.MessageBuilder;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestParam;

@Component
public class MessageSender {
   @Value("${exchange.name:orderCapture}")
   private String exchangeName;
   protected final StreamBridge streamBridge;

   public <T> void sendOrderCreatedMessage(@NonNull T message, @RequestParam String routingKey, String orderId) {
      this.streamBridge.send(this.exchangeName, MessageBuilder.withPayload(message).setHeader("orderType", routingKey).setHeader("orderId", orderId).build());
   }

   public MessageSender(final StreamBridge streamBridge) {
      this.streamBridge = streamBridge;
   }
}
