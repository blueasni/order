package in.co.sixdee.bss.com.ordercapture.persistence.primary.repository;

import in.co.sixdee.bss.com.ordercapture.persistence.primary.domain.OrderAttribute;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderAttributeRepository extends JpaRepository<OrderAttribute, Long> {
   @Query("select o from OrderAttribute o where o.orderId in (:orderId) and o.value =:value and o.key='SUBSCRIPTION_ID'")
   List<OrderAttribute> getCancelSubscriptionPendingOrderByOrderId(@Param("orderId") List<Long> orderId, @Param("value") String value);

   @Query("select o from OrderAttribute o where o.orderId in (:orderId) and o.value =:value and o.key='newState'")
   List<OrderAttribute> getCancelLifeCycleSyncOrderByOrderId(@Param("orderId") List<Long> orderId, @Param("value") String value);
}
