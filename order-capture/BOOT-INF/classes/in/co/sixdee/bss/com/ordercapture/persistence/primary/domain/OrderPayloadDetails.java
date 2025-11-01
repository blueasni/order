package in.co.sixdee.bss.com.ordercapture.persistence.primary.domain;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import lombok.Generated;
import org.springframework.data.domain.Persistable;

@Entity
@Table(
   name = "COM_ORDER_PAYLOAD_DETAILS"
)
@Generated
public class OrderPayloadDetails extends AbstractAuditingEntity implements Serializable, Persistable<Long> {
   private static final long serialVersionUID = 1L;
   @Id
   @Column(
      name = "SEQ_ID",
      length = 20,
      unique = true
   )
   private Long id;
   @Column(
      name = "CORRELATION_ID",
      length = 20
   )
   private Long correlationId;
   @Column(
      name = "PAYLOAD"
   )
   private String payload;
   @Column(
      name = "PAYLOAD_TYPE"
   )
   private String payloadType;

   public boolean isNew() {
      return true;
   }

   public Long getId() {
      return this.id;
   }

   public Long getCorrelationId() {
      return this.correlationId;
   }

   public String getPayload() {
      return this.payload;
   }

   public String getPayloadType() {
      return this.payloadType;
   }

   public void setId(final Long id) {
      this.id = id;
   }

   public void setCorrelationId(final Long correlationId) {
      this.correlationId = correlationId;
   }

   public void setPayload(final String payload) {
      this.payload = payload;
   }

   public void setPayloadType(final String payloadType) {
      this.payloadType = payloadType;
   }
}
