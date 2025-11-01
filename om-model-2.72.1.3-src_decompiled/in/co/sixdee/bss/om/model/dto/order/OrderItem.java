/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 *  io.swagger.annotations.ApiModelProperty
 */
package in.co.sixdee.bss.om.model.dto.order;

import in.co.sixdee.bss.om.model.dto.order.BillingAccount;
import in.co.sixdee.bss.om.model.dto.order.BucketDetails;
import in.co.sixdee.bss.om.model.dto.order.Characteristic;
import in.co.sixdee.bss.om.model.dto.order.Deposit;
import in.co.sixdee.bss.om.model.dto.order.OrderItemActionType;
import in.co.sixdee.bss.om.model.dto.order.OrderPrice;
import in.co.sixdee.bss.om.model.dto.order.Product;
import in.co.sixdee.bss.om.model.dto.order.ProductOffering;
import in.co.sixdee.bss.om.model.dto.order.ProductOrderItemStateType;
import in.co.sixdee.bss.om.model.dto.order.Service;
import in.co.sixdee.bss.om.model.dto.order.Term;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;
import java.util.List;
import java.util.Set;

@ApiModel(description="An identified part of the order. A product order is decomposed into one or more order items.")
public class OrderItem
implements Serializable {
    private static final long serialVersionUID = 7434647809282350307L;
    @ApiModelProperty(required=true, value="Identifier of the line item (generally it is a sequence number 01, 02, 03, ...)")
    private String id;
    @ApiModelProperty(value="Quantity ordered")
    private Integer quantity;
    @ApiModelProperty(required=true, value="The action to be carried out on the Product. Can be: add, modify, delete, noChange")
    private OrderItemActionType action;
    @ApiModelProperty(value="")
    private ProductOrderItemStateType state;
    @ApiModelProperty(value="")
    private Service service;
    @ApiModelProperty(value="")
    private List<Term> itemTerm;
    @ApiModelProperty(value="")
    private ProductOffering productOffering;
    @ApiModelProperty(value="")
    private List<Characteristic> itemCharacteristic;
    @ApiModelProperty(value="billing account reference")
    private BillingAccount billingAccount;
    @ApiModelProperty(value="")
    private Product product;
    @ApiModelProperty(value="")
    private List<OrderPrice> itemPrice;
    private String subOrderId;
    private boolean somCallRqd;
    private boolean esbCallRqd;
    private String reasonCode;
    private Deposit deposit;
    private String creditLimit;
    private String creditClass;
    private String creditLimitUpdateReqd;
    private String depositReqd;
    private List<BucketDetails> buckets;
    private String subscriptionLevel;
    private Set<String> counters;

    public String getId() {
        return this.id;
    }

    public Integer getQuantity() {
        return this.quantity;
    }

    public OrderItemActionType getAction() {
        return this.action;
    }

    public ProductOrderItemStateType getState() {
        return this.state;
    }

    public Service getService() {
        return this.service;
    }

    public List<Term> getItemTerm() {
        return this.itemTerm;
    }

    public ProductOffering getProductOffering() {
        return this.productOffering;
    }

    public List<Characteristic> getItemCharacteristic() {
        return this.itemCharacteristic;
    }

    public BillingAccount getBillingAccount() {
        return this.billingAccount;
    }

    public Product getProduct() {
        return this.product;
    }

    public List<OrderPrice> getItemPrice() {
        return this.itemPrice;
    }

    public String getSubOrderId() {
        return this.subOrderId;
    }

    public boolean isSomCallRqd() {
        return this.somCallRqd;
    }

    public boolean isEsbCallRqd() {
        return this.esbCallRqd;
    }

    public String getReasonCode() {
        return this.reasonCode;
    }

    public Deposit getDeposit() {
        return this.deposit;
    }

    public String getCreditLimit() {
        return this.creditLimit;
    }

    public String getCreditClass() {
        return this.creditClass;
    }

    public String getCreditLimitUpdateReqd() {
        return this.creditLimitUpdateReqd;
    }

    public String getDepositReqd() {
        return this.depositReqd;
    }

    public List<BucketDetails> getBuckets() {
        return this.buckets;
    }

    public String getSubscriptionLevel() {
        return this.subscriptionLevel;
    }

    public Set<String> getCounters() {
        return this.counters;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public void setAction(OrderItemActionType action) {
        this.action = action;
    }

    public void setState(ProductOrderItemStateType state) {
        this.state = state;
    }

    public void setService(Service service) {
        this.service = service;
    }

    public void setItemTerm(List<Term> itemTerm) {
        this.itemTerm = itemTerm;
    }

    public void setProductOffering(ProductOffering productOffering) {
        this.productOffering = productOffering;
    }

    public void setItemCharacteristic(List<Characteristic> itemCharacteristic) {
        this.itemCharacteristic = itemCharacteristic;
    }

    public void setBillingAccount(BillingAccount billingAccount) {
        this.billingAccount = billingAccount;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public void setItemPrice(List<OrderPrice> itemPrice) {
        this.itemPrice = itemPrice;
    }

    public void setSubOrderId(String subOrderId) {
        this.subOrderId = subOrderId;
    }

    public void setSomCallRqd(boolean somCallRqd) {
        this.somCallRqd = somCallRqd;
    }

    public void setEsbCallRqd(boolean esbCallRqd) {
        this.esbCallRqd = esbCallRqd;
    }

    public void setReasonCode(String reasonCode) {
        this.reasonCode = reasonCode;
    }

    public void setDeposit(Deposit deposit) {
        this.deposit = deposit;
    }

    public void setCreditLimit(String creditLimit) {
        this.creditLimit = creditLimit;
    }

    public void setCreditClass(String creditClass) {
        this.creditClass = creditClass;
    }

    public void setCreditLimitUpdateReqd(String creditLimitUpdateReqd) {
        this.creditLimitUpdateReqd = creditLimitUpdateReqd;
    }

    public void setDepositReqd(String depositReqd) {
        this.depositReqd = depositReqd;
    }

    public void setBuckets(List<BucketDetails> buckets) {
        this.buckets = buckets;
    }

    public void setSubscriptionLevel(String subscriptionLevel) {
        this.subscriptionLevel = subscriptionLevel;
    }

    public void setCounters(Set<String> counters) {
        this.counters = counters;
    }

    public String toString() {
        return "OrderItem(id=" + this.getId() + ", quantity=" + this.getQuantity() + ", action=" + (Object)((Object)this.getAction()) + ", state=" + (Object)((Object)this.getState()) + ", service=" + this.getService() + ", itemTerm=" + this.getItemTerm() + ", productOffering=" + this.getProductOffering() + ", itemCharacteristic=" + this.getItemCharacteristic() + ", billingAccount=" + this.getBillingAccount() + ", product=" + this.getProduct() + ", itemPrice=" + this.getItemPrice() + ", subOrderId=" + this.getSubOrderId() + ", somCallRqd=" + this.isSomCallRqd() + ", esbCallRqd=" + this.isEsbCallRqd() + ", reasonCode=" + this.getReasonCode() + ", deposit=" + this.getDeposit() + ", creditLimit=" + this.getCreditLimit() + ", creditClass=" + this.getCreditClass() + ", creditLimitUpdateReqd=" + this.getCreditLimitUpdateReqd() + ", depositReqd=" + this.getDepositReqd() + ", buckets=" + this.getBuckets() + ", subscriptionLevel=" + this.getSubscriptionLevel() + ", counters=" + this.getCounters() + ")";
    }
}

