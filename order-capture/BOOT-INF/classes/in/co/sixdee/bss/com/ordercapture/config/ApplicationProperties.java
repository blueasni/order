package in.co.sixdee.bss.com.ordercapture.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties("com.application")
public class ApplicationProperties {
   @Value("${spring.jpa.properties.hibernate.jdbc.batch_size}")
   private int jdbcBatchSize;
   public static final String PREFIX = "com.application";
   private boolean nativeQueryInsertion;

   public int getJdbcBatchSize() {
      return this.jdbcBatchSize;
   }

   public boolean isNativeQueryInsertion() {
      return this.nativeQueryInsertion;
   }

   public void setJdbcBatchSize(final int jdbcBatchSize) {
      this.jdbcBatchSize = jdbcBatchSize;
   }

   public void setNativeQueryInsertion(final boolean nativeQueryInsertion) {
      this.nativeQueryInsertion = nativeQueryInsertion;
   }
}
