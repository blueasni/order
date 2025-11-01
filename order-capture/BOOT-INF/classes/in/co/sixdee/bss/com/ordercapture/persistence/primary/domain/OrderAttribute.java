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
   name = "COM_ORDER_ATTRIBUTES"
)
public class OrderAttribute extends AbstractAuditingEntity implements Serializable, Persistable<Long> {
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
      name = "NAME",
      length = 100
   )
   @Value("NULL")
   private String key;
   @Column(
      name = "VALUE"
   )
   @Value("NULL")
   private String value;
   @Column(
      name = "TYPE",
      length = 50
   )
   @Value("NULL")
   private String type;
   @Column(
      name = "ATTRIBUTE_USAGE",
      length = 50
   )
   @Value("NULL")
   private String attributeUsage;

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

   public String getKey() {
      return this.key;
   }

   public String getValue() {
      return this.value;
   }

   public String getType() {
      return this.type;
   }

   public String getAttributeUsage() {
      return this.attributeUsage;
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

   public void setKey(final String key) {
      this.key = key;
   }

   public void setValue(final String value) {
      this.value = value;
   }

   public void setType(final String type) {
      this.type = type;
   }

   public void setAttributeUsage(final String attributeUsage) {
      this.attributeUsage = attributeUsage;
   }

   @Override
   public String toString() {
      return "OrderAttribute(id="
         + this.getId()
         + ", orderId="
         + this.getOrderId()
         + ", subOrderId="
         + this.getSubOrderId()
         + ", key="
         + this.getKey()
         + ", value="
         + this.getValue()
         + ", type="
         + this.getType()
         + ", attributeUsage="
         + this.getAttributeUsage()
         + ")";
   }
}
