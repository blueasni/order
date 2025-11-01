package in.co.sixdee.bss.com.ordercapture.persistence.primary.domain;

import java.io.Serializable;
import java.util.Objects;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;
import lombok.Generated;
import org.hibernate.Hibernate;
import org.springframework.data.domain.Persistable;

@Entity
@Table(
   name = "COM_SUB_ORDER_DETAILS",
   uniqueConstraints = {@UniqueConstraint(
      columnNames = {"SUB_ORDER_ID"}
   )}
)
@Generated
public class SubOrder extends AbstractAuditingEntity implements Serializable, Persistable<Long> {
   private static final long serialVersionUID = 1L;
   @Id
   @Column(
      name = "SUB_ORDER_ID",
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
      name = "SUB_ORDER_STATE",
      length = 200
   )
   private String state;
   @Column(
      name = "STATE_REASON",
      length = 30
   )
   private String stateReason;
   @Column(
      name = "SERVICE_ID",
      length = 50
   )
   private String serviceId;
   @Column(
      name = "CHARGING_PATTERN"
   )
   private Integer chargingPattern;
   @Column(
      name = "FAILED_STAGE_CODE",
      length = 100
   )
   private String failedStageCode;

   @Override
   public boolean equals(Object o) {
      if (this == o) {
         return true;
      } else if (o != null && Hibernate.getClass(this) == Hibernate.getClass(o)) {
         SubOrder subOrder = (SubOrder)o;
         return Objects.equals(this.id, subOrder.id);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return this.getClass().hashCode();
   }

   public boolean isNew() {
      return true;
   }

   public Long getId() {
      return this.id;
   }

   public Long getOrderId() {
      return this.orderId;
   }

   public String getState() {
      return this.state;
   }

   public String getStateReason() {
      return this.stateReason;
   }

   public String getServiceId() {
      return this.serviceId;
   }

   public Integer getChargingPattern() {
      return this.chargingPattern;
   }

   public String getFailedStageCode() {
      return this.failedStageCode;
   }

   public void setId(final Long id) {
      this.id = id;
   }

   public void setOrderId(final Long orderId) {
      this.orderId = orderId;
   }

   public void setState(final String state) {
      this.state = state;
   }

   public void setStateReason(final String stateReason) {
      this.stateReason = stateReason;
   }

   public void setServiceId(final String serviceId) {
      this.serviceId = serviceId;
   }

   public void setChargingPattern(final Integer chargingPattern) {
      this.chargingPattern = chargingPattern;
   }

   public void setFailedStageCode(final String failedStageCode) {
      this.failedStageCode = failedStageCode;
   }
}
