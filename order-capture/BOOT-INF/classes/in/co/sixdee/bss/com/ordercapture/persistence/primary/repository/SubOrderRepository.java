package in.co.sixdee.bss.com.ordercapture.persistence.primary.repository;

import in.co.sixdee.bss.com.ordercapture.persistence.primary.domain.SubOrder;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
@Transactional
public interface SubOrderRepository extends JpaRepository<SubOrder, Long> {
   @Modifying(
      clearAutomatically = true
   )
   @Query("UPDATE SubOrder so SET so.state = :state, so.stateReason = :stateReason where so.id = :id")
   int updateSubOrderStatus(@Param("state") String state, @Param("stateReason") String stateReason, @Param("id") Long id);

   @Modifying(
      clearAutomatically = true
   )
   @Query("UPDATE SubOrder so SET so.state = :state, so.stateReason = :stateReason where so.orderId = :orderId")
   int updateSubOrderStatusByOrderId(@Param("state") String state, @Param("stateReason") String stateReason, @Param("orderId") Long orderId);

   @Query("select case when count(so)>0 then false else true end from SubOrder so where so.orderId=:orderId and so.state <> 'Completed'")
   boolean isAllSubOrdersCompleted(@Param("orderId") Long orderId);

   @Query("select s from SubOrder s where s.orderId=:orderId")
   List<SubOrder> getSubordersByOrderId(@Param("orderId") Long orderId);

   @Query("select distinct s.orderId from SubOrder s where s.serviceId IN :serviceId and s.state IN ('Pending','In-Progress','Failed')")
   List<Long> getSubOrdersByServiceId(@Param("serviceId") List serviceId);
}
