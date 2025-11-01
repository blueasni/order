package in.co.sixdee.bss.com.ordercapture.model;

import in.co.sixdee.bss.com.ordercapture.persistence.primary.domain.OrderAttribute;
import in.co.sixdee.bss.com.ordercapture.persistence.primary.domain.OrderEntity;
import in.co.sixdee.bss.com.ordercapture.persistence.primary.domain.OrderPayloadDetails;
import in.co.sixdee.bss.com.ordercapture.persistence.primary.domain.OrderStage;
import in.co.sixdee.bss.com.ordercapture.persistence.primary.domain.PendingOrderAttribute;
import in.co.sixdee.bss.com.ordercapture.persistence.primary.domain.SubOrder;
import java.util.ArrayList;
import java.util.List;

public class OrderEntitiesHolder {
   private OrderEntity orderEntityMaster;
   private List<SubOrder> subOrders = new ArrayList<>();
   private List<OrderStage> orderStages = new ArrayList<>();
   private List<OrderPayloadDetails> orderPayloadDetails = new ArrayList<>();
   private List<OrderAttribute> orderAttribute = new ArrayList<>();
   private List<PendingOrderAttribute> pendingOrderAttributes = new ArrayList<>();

   public OrderEntity getOrderEntityMaster() {
      return this.orderEntityMaster;
   }

   public List<SubOrder> getSubOrders() {
      return this.subOrders;
   }

   public List<OrderStage> getOrderStages() {
      return this.orderStages;
   }

   public List<OrderPayloadDetails> getOrderPayloadDetails() {
      return this.orderPayloadDetails;
   }

   public List<OrderAttribute> getOrderAttribute() {
      return this.orderAttribute;
   }

   public List<PendingOrderAttribute> getPendingOrderAttributes() {
      return this.pendingOrderAttributes;
   }

   public void setOrderEntityMaster(final OrderEntity orderEntityMaster) {
      this.orderEntityMaster = orderEntityMaster;
   }

   public void setSubOrders(final List<SubOrder> subOrders) {
      this.subOrders = subOrders;
   }

   public void setOrderStages(final List<OrderStage> orderStages) {
      this.orderStages = orderStages;
   }

   public void setOrderPayloadDetails(final List<OrderPayloadDetails> orderPayloadDetails) {
      this.orderPayloadDetails = orderPayloadDetails;
   }

   public void setOrderAttribute(final List<OrderAttribute> orderAttribute) {
      this.orderAttribute = orderAttribute;
   }

   public void setPendingOrderAttributes(final List<PendingOrderAttribute> pendingOrderAttributes) {
      this.pendingOrderAttributes = pendingOrderAttributes;
   }
}
