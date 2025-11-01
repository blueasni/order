package in.co.sixdee.bss.com.ordercapture.persistence.primary.repository;

import in.co.sixdee.bss.com.ordercapture.config.ApplicationProperties;
import in.co.sixdee.bss.com.ordercapture.persistence.primary.domain.OrderStage;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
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
public class NativeStageRepository {
   private static final Logger log = LogManager.getLogger(NativeStageRepository.class);
   @PersistenceContext
   protected EntityManager em;
   protected final ApplicationProperties applicationProperties;

   public void save(OrderStage stage) {
      Session session = (Session)this.em.unwrap(Session.class);
      String sql = "insert into COM_ORDER_STAGES (CREATED_BY, LAST_MODIFIED_BY, DESCRIPTION, EXECUTION_ORDER, NAME, ORDER_ID, STAGE_CODE, STATE, STATE_REASON, SUB_ORDER_ID, STAGE_ID, THIRD_PARTY_SYSTEM) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
      session.doWork(connection -> {
         try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, stage.getCreatedBy());
            ps.setString(2, stage.getLastModifiedBy());
            ps.setString(3, stage.getDescription());
            ps.setInt(4, stage.getExecutionOrder());
            ps.setString(5, stage.getName());
            ps.setLong(6, stage.getOrderId());
            ps.setString(7, stage.getStageCode());
            ps.setString(8, stage.getState());
            ps.setString(9, stage.getStateReason());
            ps.setLong(10, stage.getSubOrderId());
            ps.setLong(11, stage.getId());
            ps.setString(12, stage.getSystem());
            ResultSet var4 = ps.executeQuery();
         } catch (SQLException var8) {
            log.error("An exception occurred in NativeStageRepository.save", var8);
         }
      });
   }

   public void saveAll(List<OrderStage> orderStages) {
      Session session = (Session)this.em.unwrap(Session.class);
      String sql = "insert into COM_ORDER_STAGES (CREATED_BY, LAST_MODIFIED_BY, DESCRIPTION, EXECUTION_ORDER, NAME, ORDER_ID, STAGE_CODE, STATE, STATE_REASON, SUB_ORDER_ID, STAGE_ID, THIRD_PARTY_SYSTEM) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
      session.doWork(connection -> {
         try (PreparedStatement ps = connection.prepareStatement(sql)) {
            int i = 1;

            for (OrderStage stage : orderStages) {
               ps.setString(1, stage.getCreatedBy());
               ps.setString(2, stage.getLastModifiedBy());
               ps.setString(3, stage.getDescription());
               ps.setInt(4, stage.getExecutionOrder());
               ps.setString(5, stage.getName());
               ps.setLong(6, stage.getOrderId());
               ps.setString(7, stage.getStageCode());
               ps.setString(8, stage.getState());
               ps.setString(9, stage.getStateReason());
               ps.setLong(10, stage.getSubOrderId());
               ps.setLong(11, stage.getId());
               ps.setString(12, stage.getSystem());
               ps.addBatch();
               if (i % this.applicationProperties.getJdbcBatchSize() == 0) {
                  ps.executeBatch();
               }

               i++;
            }

            ps.executeBatch();
         } catch (SQLException var10) {
            log.error("An exception occurred in NativeStageRepository.saveAll", var10);
         }
      });
   }

   public NativeStageRepository(final ApplicationProperties applicationProperties) {
      this.applicationProperties = applicationProperties;
   }
}
