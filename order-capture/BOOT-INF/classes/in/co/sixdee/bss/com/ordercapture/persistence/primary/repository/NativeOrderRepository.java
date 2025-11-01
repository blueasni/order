package in.co.sixdee.bss.com.ordercapture.persistence.primary.repository;

import in.co.sixdee.bss.com.ordercapture.persistence.primary.domain.OrderEntity;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
@Transactional
public class NativeOrderRepository {
   private static final Logger log = LogManager.getLogger(NativeOrderRepository.class);
   @PersistenceContext
   protected EntityManager em;

   public void save(OrderEntity orderEntity) {
      Session session = (Session)this.em.unwrap(Session.class);
      String sql = "insert into COM_ORDER_MASTER (CREATED_BY, LAST_MODIFIED_BY, BATCH_ID, BILLING_ACCOUNT_ID, CHANNEL, CUSTOMER_ID, CUSTOMER_NAME, DESCRIPTION, EXTERNAL_ID, SERVICE_ID, ORDER_STATE, STATE_REASON, ORDER_TYPE, ORDER_ID, PARENT_ORDER_ID, ORDER_CHARGES, CATEGORY, PAYMENT_CHANNEL, SA_FORM_ID, NETWORK_TYPE, CHARGING_PATTERN, TEST_IDENTIFIER) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
      session.doWork(connection -> {
         try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, orderEntity.getCreatedBy());
            ps.setString(2, orderEntity.getLastModifiedBy());
            ps.setLong(3, orderEntity.getBatchId() != null ? orderEntity.getBatchId() : 0L);
            ps.setString(4, orderEntity.getBillingAccountId());
            ps.setString(5, orderEntity.getChannel());
            ps.setString(6, orderEntity.getCustomerId());
            ps.setString(7, orderEntity.getCustomerName());
            ps.setString(8, orderEntity.getDescription());
            ps.setString(9, orderEntity.getExternalId());
            ps.setString(10, orderEntity.getServiceId());
            ps.setString(11, orderEntity.getState());
            ps.setString(12, orderEntity.getStateReason());
            ps.setString(13, orderEntity.getType());
            ps.setLong(14, orderEntity.getOrderId());
            ps.setLong(15, orderEntity.getParentOrderId() != null ? orderEntity.getParentOrderId() : 0L);
            ps.setString(16, orderEntity.getOrderCharges());
            ps.setString(17, orderEntity.getCategory());
            ps.setString(18, orderEntity.getPaymentChannel());
            ps.setString(19, orderEntity.getSaFormId());
            ps.setString(20, orderEntity.getNetworkType());
            ps.setString(21, orderEntity.getChargingPattern());
            ps.setString(22, orderEntity.getTestIdentifier());
            ps.executeUpdate();
         } catch (SQLException var8) {
            log.error("An exception occurred in NativeOrderRepository.save", var8);
         }
      });
   }
}
