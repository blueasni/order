package in.co.sixdee.bss.com.ordercapture.persistence.primary.domain;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(
   name = "COM_BATCH_COMMON_ORDER_DETAILS"
)
public class BatchCommonOrderEntity implements Serializable {
   private static final long serialVersionUID = 1L;
   @Id
   @Column(
      name = "BATCH_ID",
      length = 20,
      unique = true
   )
   private Long batchId;
   @Column(
      name = "BATCH_TYPE"
   )
   private String batchType;
   @Column(
      name = "ORDER_ID",
      length = 20,
      unique = true
   )
   private Long orderId;
   @Column(
      name = "ORDER_TYPE"
   )
   private String orderType;
   @Column(
      name = "DATA"
   )
   private String data;
   @Column(
      name = "ORDER_STATE"
   )
   private String orderState;

   public Long getBatchId() {
      return this.batchId;
   }

   public String getBatchType() {
      return this.batchType;
   }

   public Long getOrderId() {
      return this.orderId;
   }

   public String getOrderType() {
      return this.orderType;
   }

   public String getData() {
      return this.data;
   }

   public String getOrderState() {
      return this.orderState;
   }

   public void setBatchId(final Long batchId) {
      this.batchId = batchId;
   }

   public void setBatchType(final String batchType) {
      this.batchType = batchType;
   }

   public void setOrderId(final Long orderId) {
      this.orderId = orderId;
   }

   public void setOrderType(final String orderType) {
      this.orderType = orderType;
   }

   public void setData(final String data) {
      this.data = data;
   }

   public void setOrderState(final String orderState) {
      this.orderState = orderState;
   }
}
