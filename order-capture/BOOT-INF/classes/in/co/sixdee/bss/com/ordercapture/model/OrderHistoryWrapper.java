package in.co.sixdee.bss.com.ordercapture.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import in.co.sixdee.bss.om.model.dto.OrderDTO;
import in.co.sixdee.bss.om.model.dto.SubOrderDTO;
import in.co.sixdee.bss.om.model.dto.SubOrderStageDTO;
import java.io.Serializable;
import java.util.List;

public class OrderHistoryWrapper implements Serializable {
   private static final long serialVersionUID = 1L;
   private long recordsTotal;
   private long recordsFiltered;
   private List<OrderDTO> orders;
   private List<SubOrderDTO> subOrders;
   @JsonProperty("stages")
   private List<SubOrderStageDTO> orderstages;

   public long getRecordsTotal() {
      return this.recordsTotal;
   }

   public long getRecordsFiltered() {
      return this.recordsFiltered;
   }

   public List<OrderDTO> getOrders() {
      return this.orders;
   }

   public List<SubOrderDTO> getSubOrders() {
      return this.subOrders;
   }

   public List<SubOrderStageDTO> getOrderstages() {
      return this.orderstages;
   }

   public void setRecordsTotal(final long recordsTotal) {
      this.recordsTotal = recordsTotal;
   }

   public void setRecordsFiltered(final long recordsFiltered) {
      this.recordsFiltered = recordsFiltered;
   }

   public void setOrders(final List<OrderDTO> orders) {
      this.orders = orders;
   }

   public void setSubOrders(final List<SubOrderDTO> subOrders) {
      this.subOrders = subOrders;
   }

   @JsonProperty("stages")
   public void setOrderstages(final List<SubOrderStageDTO> orderstages) {
      this.orderstages = orderstages;
   }

   @Override
   public boolean equals(final Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof OrderHistoryWrapper)) {
         return false;
      } else {
         OrderHistoryWrapper other = (OrderHistoryWrapper)o;
         if (!other.canEqual(this)) {
            return false;
         } else if (this.getRecordsTotal() != other.getRecordsTotal()) {
            return false;
         } else if (this.getRecordsFiltered() != other.getRecordsFiltered()) {
            return false;
         } else {
            Object this$orders = this.getOrders();
            Object other$orders = other.getOrders();
            if (this$orders == null ? other$orders == null : this$orders.equals(other$orders)) {
               Object this$subOrders = this.getSubOrders();
               Object other$subOrders = other.getSubOrders();
               if (this$subOrders == null ? other$subOrders == null : this$subOrders.equals(other$subOrders)) {
                  Object this$orderstages = this.getOrderstages();
                  Object other$orderstages = other.getOrderstages();
                  return this$orderstages == null ? other$orderstages == null : this$orderstages.equals(other$orderstages);
               } else {
                  return false;
               }
            } else {
               return false;
            }
         }
      }
   }

   protected boolean canEqual(final Object other) {
      return other instanceof OrderHistoryWrapper;
   }

   @Override
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      long $recordsTotal = this.getRecordsTotal();
      result = result * 59 + (int)($recordsTotal >>> 32 ^ $recordsTotal);
      long $recordsFiltered = this.getRecordsFiltered();
      result = result * 59 + (int)($recordsFiltered >>> 32 ^ $recordsFiltered);
      Object $orders = this.getOrders();
      result = result * 59 + ($orders == null ? 43 : $orders.hashCode());
      Object $subOrders = this.getSubOrders();
      result = result * 59 + ($subOrders == null ? 43 : $subOrders.hashCode());
      Object $orderstages = this.getOrderstages();
      return result * 59 + ($orderstages == null ? 43 : $orderstages.hashCode());
   }

   @Override
   public String toString() {
      return "OrderHistoryWrapper(recordsTotal="
         + this.getRecordsTotal()
         + ", recordsFiltered="
         + this.getRecordsFiltered()
         + ", orders="
         + this.getOrders()
         + ", subOrders="
         + this.getSubOrders()
         + ", orderstages="
         + this.getOrderstages()
         + ")";
   }
}
