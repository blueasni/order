package in.co.sixdee.bss.com.ordercapture.persistence.primary.domain;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;
import lombok.Generated;
import org.hibernate.Hibernate;
import org.springframework.data.domain.Persistable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.DateTimeFormat.ISO;

@Entity
@Table(
   name = "COM_ORDER_MASTER",
   uniqueConstraints = {@UniqueConstraint(
      columnNames = {"ORDER_ID"}
   )}
)
@Generated
public class OrderEntity extends AbstractAuditingEntity implements Serializable, Persistable<Long> {
   private static final long serialVersionUID = 1L;
   @Id
   @Column(
      name = "ORDER_ID"
   )
   private Long orderId;
   @Column(
      name = "PARENT_ORDER_ID"
   )
   private Long parentOrderId;
   @Column(
      name = "EXTERNAL_ID"
   )
   private String externalId;
   @Column(
      name = "CATEGORY",
      length = 20
   )
   private String category;
   @Column(
      name = "NETWORK_TYPE",
      length = 10
   )
   private String networkType;
   @Column(
      name = "ORDER_TYPE"
   )
   private String type;
   @Column(
      name = "DESCRIPTION",
      length = 300
   )
   private String description;
   @Column(
      name = "ORDER_STATE",
      length = 20
   )
   private String state;
   @Column(
      name = "STATE_REASON",
      length = 50
   )
   private String stateReason;
   @Column(
      name = "CHANNEL",
      length = 30
   )
   private String channel;
   @Column(
      name = "CUSTOMER_ID",
      length = 50
   )
   private String customerId;
   @Column(
      name = "CUSTOMER_NAME",
      length = 50
   )
   private String customerName;
   @Column(
      name = "BILLING_ACCOUNT_ID",
      length = 50
   )
   private String billingAccountId;
   @Column(
      name = "SERVICE_ID",
      length = 80
   )
   private String serviceId;
   @Column(
      name = "BATCH_ID",
      length = 20
   )
   private Long batchId;
   @Column(
      name = "ORDER_DATE",
      columnDefinition = "DATETIME DEFAULT CURRENT_TIMESTAMP",
      insertable = false,
      updatable = false
   )
   @DateTimeFormat(
      iso = ISO.DATE_TIME
   )
   private Date orderDate;
   @Column(
      name = "COMPLETION_DATE",
      columnDefinition = "DATETIME",
      insertable = false,
      updatable = false
   )
   private Date completionDate;
   @Column(
      name = "REQUESTED_COMPLETION_DATE",
      columnDefinition = "DATETIME",
      insertable = false,
      updatable = false
   )
   private Date requestedCompletionDate;
   @Column(
      name = "CANCELLATION_DATE",
      columnDefinition = "DATETIME",
      insertable = false,
      updatable = false
   )
   private Date cancellationDate;
   @Column(
      name = "ORDER_CHARGES",
      length = 20
   )
   private String orderCharges;
   @Column(
      name = "PAYMENT_CHANNEL",
      length = 20
   )
   private String paymentChannel;
   @Column(
      name = "SA_FORM_ID",
      length = 50
   )
   private String saFormId;
   @Column(
      name = "CHARGING_PATTERN",
      length = 10
   )
   private String chargingPattern;
   @Column(
      name = "TEST_IDENTIFIER",
      length = 30
   )
   private String testIdentifier;

   @Override
   public boolean equals(Object o) {
      if (this == o) {
         return true;
      } else if (o != null && Hibernate.getClass(this) == Hibernate.getClass(o)) {
         OrderEntity orderEntity = (OrderEntity)o;
         return Objects.equals(this.orderId, orderEntity.orderId);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return this.getClass().hashCode();
   }

   public Long getId() {
      return this.orderId;
   }

   public boolean isNew() {
      return true;
   }

   public Long getOrderId() {
      return this.orderId;
   }

   public Long getParentOrderId() {
      return this.parentOrderId;
   }

   public String getExternalId() {
      return this.externalId;
   }

   public String getCategory() {
      return this.category;
   }

   public String getNetworkType() {
      return this.networkType;
   }

   public String getType() {
      return this.type;
   }

   public String getDescription() {
      return this.description;
   }

   public String getState() {
      return this.state;
   }

   public String getStateReason() {
      return this.stateReason;
   }

   public String getChannel() {
      return this.channel;
   }

   public String getCustomerId() {
      return this.customerId;
   }

   public String getCustomerName() {
      return this.customerName;
   }

   public String getBillingAccountId() {
      return this.billingAccountId;
   }

   public String getServiceId() {
      return this.serviceId;
   }

   public Long getBatchId() {
      return this.batchId;
   }

   public Date getOrderDate() {
      return this.orderDate;
   }

   public Date getCompletionDate() {
      return this.completionDate;
   }

   public Date getRequestedCompletionDate() {
      return this.requestedCompletionDate;
   }

   public Date getCancellationDate() {
      return this.cancellationDate;
   }

   public String getOrderCharges() {
      return this.orderCharges;
   }

   public String getPaymentChannel() {
      return this.paymentChannel;
   }

   public String getSaFormId() {
      return this.saFormId;
   }

   public String getChargingPattern() {
      return this.chargingPattern;
   }

   public String getTestIdentifier() {
      return this.testIdentifier;
   }

   public void setOrderId(final Long orderId) {
      this.orderId = orderId;
   }

   public void setParentOrderId(final Long parentOrderId) {
      this.parentOrderId = parentOrderId;
   }

   public void setExternalId(final String externalId) {
      this.externalId = externalId;
   }

   public void setCategory(final String category) {
      this.category = category;
   }

   public void setNetworkType(final String networkType) {
      this.networkType = networkType;
   }

   public void setType(final String type) {
      this.type = type;
   }

   public void setDescription(final String description) {
      this.description = description;
   }

   public void setState(final String state) {
      this.state = state;
   }

   public void setStateReason(final String stateReason) {
      this.stateReason = stateReason;
   }

   public void setChannel(final String channel) {
      this.channel = channel;
   }

   public void setCustomerId(final String customerId) {
      this.customerId = customerId;
   }

   public void setCustomerName(final String customerName) {
      this.customerName = customerName;
   }

   public void setBillingAccountId(final String billingAccountId) {
      this.billingAccountId = billingAccountId;
   }

   public void setServiceId(final String serviceId) {
      this.serviceId = serviceId;
   }

   public void setBatchId(final Long batchId) {
      this.batchId = batchId;
   }

   public void setOrderDate(final Date orderDate) {
      this.orderDate = orderDate;
   }

   public void setCompletionDate(final Date completionDate) {
      this.completionDate = completionDate;
   }

   public void setRequestedCompletionDate(final Date requestedCompletionDate) {
      this.requestedCompletionDate = requestedCompletionDate;
   }

   public void setCancellationDate(final Date cancellationDate) {
      this.cancellationDate = cancellationDate;
   }

   public void setOrderCharges(final String orderCharges) {
      this.orderCharges = orderCharges;
   }

   public void setPaymentChannel(final String paymentChannel) {
      this.paymentChannel = paymentChannel;
   }

   public void setSaFormId(final String saFormId) {
      this.saFormId = saFormId;
   }

   public void setChargingPattern(final String chargingPattern) {
      this.chargingPattern = chargingPattern;
   }

   public void setTestIdentifier(final String testIdentifier) {
      this.testIdentifier = testIdentifier;
   }
}
