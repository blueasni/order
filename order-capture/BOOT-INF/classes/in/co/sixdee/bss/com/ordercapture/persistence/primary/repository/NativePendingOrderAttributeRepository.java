package in.co.sixdee.bss.com.ordercapture.persistence.primary.repository;

import in.co.sixdee.bss.com.ordercapture.config.ApplicationProperties;
import in.co.sixdee.bss.com.ordercapture.persistence.primary.domain.PendingOrderAttribute;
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
public class NativePendingOrderAttributeRepository {
   private static final Logger log = LogManager.getLogger(NativePendingOrderAttributeRepository.class);
   protected final ApplicationProperties applicationProperties;
   @PersistenceContext
   protected EntityManager em;

   public void save(PendingOrderAttribute attribute) {
      Session session = (Session)this.em.unwrap(Session.class);
      String sql = "insert into COM_PENDING_ORDER_ATTRIBUTES (CREATED_BY, LAST_MODIFIED_BY, ORDER_ID, SUB_ORDER_ID, ORDER_TYPE, SERVICE_ID, SEQ_ID) values (?, ?, ?, ?, ?, ?, ?)";
      AtomicReference<ResultSet> res = new AtomicReference<>();
      session.doWork(connection -> {
         try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, attribute.getCreatedBy());
            ps.setString(2, attribute.getLastModifiedBy());
            ps.setLong(3, attribute.getOrderId());
            ps.setLong(4, attribute.getSubOrderId());
            ps.setString(5, attribute.getOrderType());
            ps.setString(6, attribute.getServiceId());
            ps.setLong(7, attribute.getId());
            ps.executeUpdate();
            res.set(ps.executeQuery());
         } catch (SQLException var9) {
            log.error("An exception occurred in NativeOrderAttributeRepository.save", var9);
         }
      });
   }

   public void saveAll(List<PendingOrderAttribute> attributes) {
      Session session = (Session)this.em.unwrap(Session.class);
      String sql = "insert into COM_PENDING_ORDER_ATTRIBUTES (CREATED_BY, LAST_MODIFIED_BY, ORDER_ID, SUB_ORDER_ID, ORDER_TYPE, SERVICE_ID, SEQ_ID) values (?, ?, ?, ?, ?, ?, ?)";
      session.doWork(connection -> {
         try (PreparedStatement ps = connection.prepareStatement(sql)) {
            int i = 1;

            for (PendingOrderAttribute attribute : attributes) {
               ps.setString(1, attribute.getCreatedBy());
               ps.setString(2, attribute.getLastModifiedBy());
               ps.setLong(3, attribute.getOrderId());
               ps.setLong(4, attribute.getSubOrderId());
               ps.setString(5, attribute.getOrderType());
               ps.setString(6, attribute.getServiceId());
               ps.setLong(7, attribute.getId());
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

   public NativePendingOrderAttributeRepository(final ApplicationProperties applicationProperties) {
      this.applicationProperties = applicationProperties;
   }
}
