package in.co.sixdee.bss.com.ordercapture.persistence.primary.repository;

import in.co.sixdee.bss.com.ordercapture.persistence.primary.domain.OrderEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
@Transactional
public interface OrderRepository extends JpaRepository<OrderEntity, Long> {
   @Modifying(
      clearAutomatically = true
   )
   @Query("UPDATE OrderEntity o SET o.state = :state, o.stateReason = :stateReason where o.orderId = :orderId")
   int orderStatus(@Param("state") String state, @Param("stateReason") String stateReason, @Param("orderId") Long orderId);

   @Query("select o.type from OrderEntity o where o.orderId = :orderId")
   String findOrderTypeByOrderId(@Param("orderId") Long orderId);

   @Query("select o.orderId from OrderEntity o where o.type IN ('PlanUpgradeDowngrade','TechnologyChange') AND  state IN ('Pending','In-Progress','Failed') AND orderId IN :orderId")
   List<Long> findOrderIdByOrderTypeAndState(@Param("orderId") List orderId);

   @Modifying(
      clearAutomatically = true
   )
   @Query("UPDATE OrderEntity o SET o.customerId = :customerId where o.orderId = :orderId")
   int updateCustomerId(@Param("orderId") Long orderId, @Param("customerId") String customerId);

   @Modifying(
      clearAutomatically = true
   )
   @Query("UPDATE OrderEntity o SET o.billingAccountId = :billingAccountId where o.orderId = :orderId")
   int updateAccountId(@Param("orderId") Long orderId, @Param("billingAccountId") String billingAccountId);

   @Modifying(
      clearAutomatically = true
   )
   @Query("UPDATE OrderEntity o SET o.serviceId = :serviceId where o.orderId = :orderId")
   int updateOrderServiceId(@Param("orderId") Long orderId, @Param("serviceId") String serviceId);
}
