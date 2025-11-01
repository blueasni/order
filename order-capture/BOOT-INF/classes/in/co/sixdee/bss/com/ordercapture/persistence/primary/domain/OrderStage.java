package in.co.sixdee.bss.com.ordercapture.persistence.primary.domain;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import lombok.Generated;
import org.hibernate.Hibernate;
import org.springframework.data.domain.Persistable;

@Entity
@Table(
   name = "COM_ORDER_STAGES"
)
@Generated
public class OrderStage extends AbstractAuditingEntity implements Serializable, Persistable<Long> {
   private static final long serialVersionUID = 1L;
   @Id
   @Column(
      name = "STAGE_ID",
      nullable = false
   )
   private Long id;
   @Column(
      name = "SUB_ORDER_ID",
      length = 20
   )
   private Long subOrderId;
   @Column(
      name = "ORDER_ID",
      length = 20
   )
   private Long orderId;
   @Column(
      name = "NAME",
      length = 50
   )
   private String name;
   @Column(
      name = "STAGE_CODE",
      length = 100
   )
   private String stageCode;
   @Column(
      name = "STATE",
      length = 50
   )
   private String state;
   @Column(
      name = "STATE_REASON",
      length = 50
   )
   private String stateReason;
   @Column(
      name = "DESCRIPTION",
      length = 50
   )
   private String description;
   @Column(
      name = "THIRD_PARTY_SYSTEM",
      length = 50
   )
   private String system;
   @Column(
      name = "EXECUTION_ORDER",
      length = 20
   )
   private Integer executionOrder;
   @Temporal(TemporalType.TIMESTAMP)
   @Column(
      name = "COMPLETION_DATE",
      columnDefinition = "DATETIME DEFAULT CURRENT_TIMESTAMP",
      insertable = false,
      updatable = false
   )
   private Date completionDate;

   @Override
   public boolean equals(Object o) {
      if (this == o) {
         return true;
      } else if (o != null && Hibernate.getClass(this) == Hibernate.getClass(o)) {
         OrderStage that = (OrderStage)o;
         return Objects.equals(this.id, that.id);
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

   public Long getSubOrderId() {
      return this.subOrderId;
   }

   public Long getOrderId() {
      return this.orderId;
   }

   public String getName() {
      return this.name;
   }

   public String getStageCode() {
      return this.stageCode;
   }

   public String getState() {
      return this.state;
   }

   public String getStateReason() {
      return this.stateReason;
   }

   public String getDescription() {
      return this.description;
   }

   public String getSystem() {
      return this.system;
   }

   public Integer getExecutionOrder() {
      return this.executionOrder;
   }

   public Date getCompletionDate() {
      return this.completionDate;
   }

   public void setId(final Long id) {
      this.id = id;
   }

   public void setSubOrderId(final Long subOrderId) {
      this.subOrderId = subOrderId;
   }

   public void setOrderId(final Long orderId) {
      this.orderId = orderId;
   }

   public void setName(final String name) {
      this.name = name;
   }

   public void setStageCode(final String stageCode) {
      this.stageCode = stageCode;
   }

   public void setState(final String state) {
      this.state = state;
   }

   public void setStateReason(final String stateReason) {
      this.stateReason = stateReason;
   }

   public void setDescription(final String description) {
      this.description = description;
   }

   public void setSystem(final String system) {
      this.system = system;
   }

   public void setExecutionOrder(final Integer executionOrder) {
      this.executionOrder = executionOrder;
   }

   public void setCompletionDate(final Date completionDate) {
      this.completionDate = completionDate;
   }
}
