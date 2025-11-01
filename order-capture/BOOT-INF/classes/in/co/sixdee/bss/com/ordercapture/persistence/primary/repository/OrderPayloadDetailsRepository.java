package in.co.sixdee.bss.com.ordercapture.persistence.primary.repository;

import in.co.sixdee.bss.com.ordercapture.persistence.primary.domain.OrderPayloadDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface OrderPayloadDetailsRepository extends JpaRepository<OrderPayloadDetails, Long> {
   @Query("select case when count(o)>0 then true else false end from OrderPayloadDetails o where o.correlationId=:id")
   boolean existsByOrderId(Long id);

   @Query("select o.payload from OrderPayloadDetails o where o.correlationId = :id")
   String getPayloadByOrderId(Long id);

   @Modifying(
      clearAutomatically = true
   )
   @Query("UPDATE OrderPayloadDetails o SET o.payload = :payload where o.correlationId = :correlationId")
   int updateProductOrderById(@Param("payload") String payload, @Param("correlationId") Long correlationId);
}
