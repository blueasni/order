package in.co.sixdee.bss.com.ordercapture.persistence.primary.repository;

import in.co.sixdee.bss.com.ordercapture.config.ApplicationProperties;
import in.co.sixdee.bss.com.ordercapture.persistence.primary.domain.SubOrder;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
@Transactional
public class NativeSubOrderRepository {
   private static final Logger log = LogManager.getLogger(NativeSubOrderRepository.class);
   protected final ApplicationProperties applicationProperties;
   @PersistenceContext
   protected EntityManager em;

   public void save(SubOrder subOrderEntity) {
      Session session = (Session)this.em.unwrap(Session.class);
      String sql = "insert into COM_SUB_ORDER_DETAILS (CREATED_BY, LAST_MODIFIED_BY , ORDER_ID, SERVICE_ID, SUB_ORDER_STATE, STATE_REASON, SUB_ORDER_ID) values (?, ?, ?, ?, ?, ?, ?)";
      session.doWork(connection -> {
         try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, subOrderEntity.getCreatedBy());
            ps.setString(2, subOrderEntity.getLastModifiedBy());
            ps.setLong(3, subOrderEntity.getOrderId());
            ps.setString(4, subOrderEntity.getServiceId());
            ps.setString(5, subOrderEntity.getState());
            ps.setString(6, subOrderEntity.getStateReason());
            ps.setLong(7, subOrderEntity.getId());
            ps.executeUpdate();
         } catch (SQLException var8) {
            log.error("An exception occurred in NativeSubOrderRepository.save", var8);
         }
      });
   }

   public void saveAll(List<SubOrder> subOrders) {
      Session session = (Session)this.em.unwrap(Session.class);
      String sql = "insert into COM_SUB_ORDER_DETAILS (CREATED_BY, LAST_MODIFIED_BY , ORDER_ID, SERVICE_ID, SUB_ORDER_STATE, STATE_REASON, SUB_ORDER_ID) values (?, ?, ?, ?, ?, ?, ?)";
      session.doWork(connection -> {
         try (PreparedStatement ps = connection.prepareStatement(sql)) {
            int i = 1;

            for (SubOrder subOrder : subOrders) {
               ps.setString(1, subOrder.getCreatedBy());
               ps.setString(2, subOrder.getLastModifiedBy());
               ps.setLong(3, subOrder.getOrderId());
               ps.setString(4, subOrder.getServiceId());
               ps.setString(5, subOrder.getState());
               ps.setString(6, subOrder.getStateReason());
               ps.setLong(7, subOrder.getId());
               ps.addBatch();
               if (i % this.applicationProperties.getJdbcBatchSize() == 0) {
                  ps.executeBatch();
               }

               i++;
            }

            ps.executeBatch();
         } catch (SQLException var10) {
            log.error("An exception occurred in NativeSubOrderRepository.saveAll", var10);
         }
      });
   }

   public void saveAllSubOrder(List<SubOrder> subOrders) {
      Session session = (Session)this.em.unwrap(Session.class);
      String sql = "insert into COM_SUB_ORDER_DETAILS (CREATED_BY, LAST_MODIFIED_BY , ORDER_ID, SERVICE_ID, SUB_ORDER_STATE, STATE_REASON, SUB_ORDER_ID, CHARGING_PATTERN) values (?, ?, ?, ?, ?, ?, ?, ?)";
      session.doWork(connection -> {
         try (PreparedStatement ps = connection.prepareStatement(sql)) {
            int i = 1;

            for (SubOrder subOrder : subOrders) {
               ps.setString(1, subOrder.getCreatedBy());
               ps.setString(2, subOrder.getLastModifiedBy());
               ps.setLong(3, subOrder.getOrderId());
               ps.setString(4, subOrder.getServiceId());
               ps.setString(5, subOrder.getState());
               ps.setString(6, subOrder.getStateReason());
               ps.setLong(7, subOrder.getId());
               ps.setInt(8, subOrder.getChargingPattern());
               ps.addBatch();
               if (i % this.applicationProperties.getJdbcBatchSize() == 0) {
                  ps.executeBatch();
               }

               i++;
            }

            ps.executeBatch();
         } catch (SQLException var10) {
            log.error("An exception occurred in NativeSubOrderRepository.saveAll", var10);
         }
      });
   }

   public NativeSubOrderRepository(final ApplicationProperties applicationProperties) {
      this.applicationProperties = applicationProperties;
   }
}
