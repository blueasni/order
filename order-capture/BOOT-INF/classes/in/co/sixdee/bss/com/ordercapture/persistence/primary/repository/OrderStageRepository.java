package in.co.sixdee.bss.com.ordercapture.persistence.primary.repository;

import in.co.sixdee.bss.com.ordercapture.persistence.primary.domain.OrderStage;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
@Transactional
public interface OrderStageRepository extends JpaRepository<OrderStage, Long> {
   @Modifying(
      clearAutomatically = true
   )
   @Query("update OrderStage s set s.state = :state, s.stateReason =:stateReason where s.subOrderId = :subOrderId and s.name=:name")
   int updateStatusAndReasonBySubOrderId(
      @Param("state") String state, @Param("stateReason") String stateReason, @Param("subOrderId") Long subOrderId, @Param("name") String name
   );

   @Modifying(
      clearAutomatically = true
   )
   @Query("update OrderStage s set s.state = :state, s.stateReason=:stateReason where s.orderId = :orderId and s.name=:name")
   int updateStatusAndReasonByOrderId(
      @Param("state") String state, @Param("stateReason") String stateReason, @Param("orderId") Long orderId, @Param("name") String name
   );

   @Query("select case when count(o)>0 then true else false end from OrderStage o where o.id=:id and o.subOrderId = :subOrderId and o.state=:state")
   boolean existsByOrderIdAndStatus(@Param("id") Long id, @Param("subOrderId") Long subOrderId, @Param("state") String state);

   @Query("select case when count(o)>0 then true else false end from OrderStage o where o.orderId=:orderId and o.name=:name")
   boolean existsByOrderIdAndName(@Param("orderId") Long orderId, @Param("name") String stageName);

   @Query("select case when count(o)>0 then false else true end from OrderStage o where o.subOrderId=:subOrderId and o.state <> 'Completed'")
   boolean isAllStagesCompleted(@Param("subOrderId") Long subOrderId);

   @Query("select case when count(o)>0 then true else false end from OrderStage o where o.subOrderId=:subOrderId and o.name =:name")
   boolean existsBySubOrderIdAndName(@Param("subOrderId") Long subOrderId, @Param("name") String stageName);

   @Modifying(
      clearAutomatically = true
   )
   @Query("update OrderStage s set s.state = :state , s.stateReason = :stateReason where s.subOrderId = :subOrderId and s.id=:id")
   int updateStatusAndReasonBySubOrderIdandStageId(
      @Param("state") String state, @Param("stateReason") String stateReason, @Param("subOrderId") Long subOrderId, @Param("id") Long id
   );

   @Query("select o from OrderStage o where o.subOrderId = :subOrderId and o.name = :name")
   OrderStage findStagebySubOrderIdAndName(@Param("subOrderId") Long subOrderId, @Param("name") String name);

   @Modifying(
      clearAutomatically = true
   )
   @Query("update OrderStage o set o.state = :state where o.id = :id")
   int updateStageStatus(@Param("state") String state, @Param("id") Long id);

   @Modifying(
      clearAutomatically = true
   )
   @Query("update OrderStage o set o.state = :state where o.name = :name and o.subOrderId = :subOrderId")
   int updateStageStatusByName(@Param("subOrderId") Long subOrderId, @Param("state") String state, @Param("name") String name);

   @Query("select o from OrderStage o where o.subOrderId = :subOrderId")
   List<OrderStage> findStagebySubOrderId(@Param("subOrderId") Long subOrderId);
}
