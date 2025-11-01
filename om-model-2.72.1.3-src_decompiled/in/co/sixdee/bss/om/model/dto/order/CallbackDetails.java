/*
 * Decompiled with CFR 0.152.
 */
package in.co.sixdee.bss.om.model.dto.order;

import in.co.sixdee.bss.om.model.dto.order.OrderPayment;
import in.co.sixdee.bss.om.model.dto.order.PaymentDetail;
import java.util.List;

public class CallbackDetails {
    private String amount;
    private OrderPayment payment;
    private String transactionId;
    private String shopId;
    private List<PaymentDetail> paymentDetail;
    private String type;

    public String getAmount() {
        return this.amount;
    }

    public OrderPayment getPayment() {
        return this.payment;
    }

    public String getTransactionId() {
        return this.transactionId;
    }

    public String getShopId() {
        return this.shopId;
    }

    public List<PaymentDetail> getPaymentDetail() {
        return this.paymentDetail;
    }

    public String getType() {
        return this.type;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public void setPayment(OrderPayment payment) {
        this.payment = payment;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public void setShopId(String shopId) {
        this.shopId = shopId;
    }

    public void setPaymentDetail(List<PaymentDetail> paymentDetail) {
        this.paymentDetail = paymentDetail;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String toString() {
        return "CallbackDetails(amount=" + this.getAmount() + ", payment=" + this.getPayment() + ", transactionId=" + this.getTransactionId() + ", shopId=" + this.getShopId() + ", paymentDetail=" + this.getPaymentDetail() + ", type=" + this.getType() + ")";
    }
}

