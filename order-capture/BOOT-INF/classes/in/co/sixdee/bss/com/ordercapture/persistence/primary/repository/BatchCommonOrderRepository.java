package in.co.sixdee.bss.com.ordercapture.persistence.primary.repository;

import in.co.sixdee.bss.com.ordercapture.persistence.primary.domain.BatchCommonOrderEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface BatchCommonOrderRepository extends JpaRepository<BatchCommonOrderEntity, Long> {
   @Query("select o from BatchCommonOrderEntity o where o.batchType = :batchType and o.orderState IN ('Pending', 'ACKNOWLEDGED', 'In-Progress', 'Failed')")
   List<BatchCommonOrderEntity> getPendingBatchOrderDetails(@Param("batchType") String batchType);

   @Transactional
   @Modifying(
      clearAutomatically = true
   )
   @Query("UPDATE BatchCommonOrderEntity o SET o.orderId =:orderId where o.batchId = :batchId")
   int updateOrderIDforBatchCommonOrder(@Param("batchId") Long batchId, @Param("orderId") Long orderId);
}
