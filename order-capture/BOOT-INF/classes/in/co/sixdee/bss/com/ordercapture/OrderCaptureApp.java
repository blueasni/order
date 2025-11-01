package in.co.sixdee.bss.com.ordercapture;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Optional;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.core.env.Environment;

@SpringBootApplication
@ComponentScan(
   basePackages = {"in.co.sixdee.bss"}
)
@EnableDiscoveryClient
public class OrderCaptureApp {
   private static final Logger log = LogManager.getLogger(OrderCaptureApp.class);
   protected final DiscoveryClient discoveryClient;

   public static void main(String[] args) {
      SpringApplication app = new SpringApplication(new Class[]{OrderCaptureApp.class});
      Environment env = app.run(args).getEnvironment();
      logApplicationStartup(env);
   }

   private static void logApplicationStartup(Environment env) {
      String protocol = Optional.ofNullable(env.getProperty("server.ssl.key-store")).map(key -> "https").orElse("http");
      String serverPort = env.getProperty("server.port");
      String contextPath = Optional.ofNullable(env.getProperty("server.servlet.context-path")).filter(StringUtils::isNotBlank).orElse("/");
      String hostAddress = "localhost";

      try {
         hostAddress = InetAddress.getLocalHost().getHostAddress();
      } catch (UnknownHostException var6) {
         log.warn("The host name could not be determined, using `localhost` as fallback");
      }

      log.info(
         "\n----------------------------------------------------------\n\tApplication '{}' is running! Access URLs:\n\tLocal: \t\t{}://localhost:{}{}\n\tExternal: \t{}://{}:{}{}\n\tProfile(s): \t{}\n----------------------------------------------------------",
         env.getProperty("spring.application.name"),
         protocol,
         serverPort,
         contextPath,
         protocol,
         hostAddress,
         serverPort,
         contextPath,
         env.getActiveProfiles()
      );
   }

   public OrderCaptureApp(final DiscoveryClient discoveryClient) {
      this.discoveryClient = discoveryClient;
   }
}
