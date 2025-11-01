package in.co.sixdee.bss.com.ordercapture.persistence.primary.repository;

import in.co.sixdee.bss.com.ordercapture.config.ApplicationProperties;
import in.co.sixdee.bss.com.ordercapture.persistence.primary.domain.OrderAttribute;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
@Transactional
public class NativeOrderAttributeRepository {
   private static final Logger log = LogManager.getLogger(NativeOrderAttributeRepository.class);
   protected final ApplicationProperties applicationProperties;
   @PersistenceContext
   protected EntityManager em;

   public void save(OrderAttribute attribute) {
      Session session = (Session)this.em.unwrap(Session.class);
      String sql = "insert into COM_ORDER_ATTRIBUTES (CREATED_BY, LAST_MODIFIED_BY, NAME, ORDER_ID, SUB_ORDER_ID, TYPE, VALUE, SEQ_ID, ATTRIBUTE_USAGE) values (?, ?, ?, ?, ?, ?, ?, ?, ?)";
      AtomicReference<ResultSet> res = new AtomicReference<>();
      session.doWork(connection -> {
         try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, attribute.getCreatedBy());
            ps.setString(2, attribute.getLastModifiedBy());
            ps.setString(3, attribute.getKey());
            ps.setLong(4, attribute.getOrderId());
            ps.setLong(5, attribute.getSubOrderId());
            ps.setString(6, attribute.getType());
            ps.setString(7, attribute.getValue());
            ps.setLong(8, attribute.getId());
            ps.setString(9, attribute.getAttributeUsage());
            ps.executeUpdate();
            res.set(ps.executeQuery());
         } catch (SQLException var9) {
            log.error("An exception occurred in NativeOrderAttributeRepository.save", var9);
         }
      });
   }

   public void saveAll(List<OrderAttribute> attributes) {
      Session session = (Session)this.em.unwrap(Session.class);
      String sql = "insert into COM_ORDER_ATTRIBUTES (CREATED_BY, LAST_MODIFIED_BY, NAME, ORDER_ID, SUB_ORDER_ID, TYPE, VALUE, SEQ_ID, ATTRIBUTE_USAGE) values (?, ?, ?, ?, ?, ?, ?, ?, ?)";
      session.doWork(connection -> {
         try (PreparedStatement ps = connection.prepareStatement(sql)) {
            int i = 1;

            for (OrderAttribute attribute : attributes) {
               ps.setString(1, attribute.getCreatedBy());
               ps.setString(2, attribute.getLastModifiedBy());
               ps.setString(3, attribute.getKey());
               ps.setLong(4, attribute.getOrderId());
               ps.setLong(5, attribute.getSubOrderId());
               ps.setString(6, attribute.getType());
               ps.setString(7, attribute.getValue());
               ps.setLong(8, attribute.getId());
               ps.setString(9, attribute.getAttributeUsage());
               ps.addBatch();
               if (i % this.applicationProperties.getJdbcBatchSize() == 0) {
                  ps.executeBatch();
               }

               i++;
            }

            ps.executeBatch();
         } catch (SQLException var10) {
            log.error("An exception occurred in NativeOrderAttributeRepository.saveAll", var10);
         }
      });
   }

   public NativeOrderAttributeRepository(final ApplicationProperties applicationProperties) {
      this.applicationProperties = applicationProperties;
   }
}
