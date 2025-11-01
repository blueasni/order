package in.co.sixdee.bss.com.ordercapture.persistence.primary.repository;

import in.co.sixdee.bss.com.ordercapture.persistence.primary.domain.PendingOrderAttribute;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface PendingOrderAttributeRepository extends JpaRepository<PendingOrderAttribute, Long> {
   @Query("select distinct o.orderId from PendingOrderAttribute o where o.serviceId IN :serviceId")
   List<Long> getPendingOrders(@Param("serviceId") List<String> serviceId);
}
