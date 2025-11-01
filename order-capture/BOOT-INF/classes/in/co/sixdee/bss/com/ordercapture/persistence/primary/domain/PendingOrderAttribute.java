package in.co.sixdee.bss.com.ordercapture.persistence.primary.domain;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import org.hibernate.annotations.DynamicUpdate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Persistable;

@Entity
@DynamicUpdate
@Table(
   name = "COM_PENDING_ORDER_ATTRIBUTES"
)
public class PendingOrderAttribute extends AbstractAuditingEntity implements Serializable, Persistable<Long> {
   private static final long serialVersionUID = 1L;
   @Id
   @Column(
      name = "SEQ_ID",
      length = 20,
      unique = true
   )
   private Long id;
   @Column(
      name = "ORDER_ID",
      length = 20
   )
   private Long orderId;
   @Column(
      name = "SUB_ORDER_ID",
      length = 20
   )
   @Value("NULL")
   private Long subOrderId;
   @Column(
      name = "ORDER_TYPE",
      length = 50
   )
   @Value("NULL")
   private String orderType;
   @Column(
      name = "SERVICE_ID",
      length = 50
   )
   @Value("NULL")
   private String serviceId;

   public boolean isNew() {
      return true;
   }

   public Long getId() {
      return this.id;
   }

   public Long getOrderId() {
      return this.orderId;
   }

   public Long getSubOrderId() {
      return this.subOrderId;
   }

   public String getOrderType() {
      return this.orderType;
   }

   public String getServiceId() {
      return this.serviceId;
   }

   public void setId(final Long id) {
      this.id = id;
   }

   public void setOrderId(final Long orderId) {
      this.orderId = orderId;
   }

   public void setSubOrderId(final Long subOrderId) {
      this.subOrderId = subOrderId;
   }

   public void setOrderType(final String orderType) {
      this.orderType = orderType;
   }

   public void setServiceId(final String serviceId) {
      this.serviceId = serviceId;
   }

   @Override
   public String toString() {
      return "PendingOrderAttribute(id="
         + this.getId()
         + ", orderId="
         + this.getOrderId()
         + ", subOrderId="
         + this.getSubOrderId()
         + ", orderType="
         + this.getOrderType()
         + ", serviceId="
         + this.getServiceId()
         + ")";
   }
}
