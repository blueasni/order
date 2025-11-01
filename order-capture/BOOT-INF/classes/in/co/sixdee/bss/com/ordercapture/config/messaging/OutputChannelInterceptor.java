package in.co.sixdee.bss.com.ordercapture.config.messaging;

import javax.validation.constraints.NotNull;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.slf4j.MDC;
import org.springframework.integration.config.GlobalChannelInterceptor;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.support.ChannelInterceptor;
import org.springframework.messaging.support.GenericMessage;
import org.springframework.messaging.support.MessageHeaderAccessor;
import org.springframework.stereotype.Service;

@Service
@GlobalChannelInterceptor(
   patterns = {"*-out"}
)
public class OutputChannelInterceptor implements ChannelInterceptor {
   private static final Logger log = LogManager.getLogger(OutputChannelInterceptor.class);

   public Message<?> preSend(@NotNull Message<?> message, @NotNull MessageChannel channel) {
      MessageHeaderAccessor mutableAccessor = MessageHeaderAccessor.getMutableAccessor(message);
      mutableAccessor.copyHeaders(message.getHeaders());
      mutableAccessor.setHeader("traceId", MDC.get("traceId"));
      mutableAccessor.setHeader("channel", MDC.get("channel"));
      log.info("Sending message :: {} ", message);
      return new GenericMessage(message.getPayload(), mutableAccessor.getMessageHeaders());
   }
}
