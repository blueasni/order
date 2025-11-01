/*
 * Decompiled with CFR 0.152.
 */
package in.co.sixdee.bss.om.model.dto.esb;

import java.io.Serializable;
import java.util.List;

public class ESBSubscriptionResponse
implements Serializable {
    private static final long serialVersionUID = 1L;
    private List<Subscriptionlist> Subscriptionlist;

    public List<Subscriptionlist> getSubscriptionlist() {
        return this.Subscriptionlist;
    }

    public void setSubscriptionlist(List<Subscriptionlist> Subscriptionlist2) {
        this.Subscriptionlist = Subscriptionlist2;
    }

    public static class Subscriptionlist
    implements Serializable {
        private static final long serialVersionUID = 1L;
        private String subscriptionId;
        private String expiryDate;
        private String planStatus;
        private String nextRenewalDate;
        private String lastRenewalDate;
        private String planName;
        private String accountBalance;

        public String getSubscriptionId() {
            return this.subscriptionId;
        }

        public String getExpiryDate() {
            return this.expiryDate;
        }

        public String getPlanStatus() {
            return this.planStatus;
        }

        public String getNextRenewalDate() {
            return this.nextRenewalDate;
        }

        public String getLastRenewalDate() {
            return this.lastRenewalDate;
        }

        public String getPlanName() {
            return this.planName;
        }

        public String getAccountBalance() {
            return this.accountBalance;
        }

        public void setSubscriptionId(String subscriptionId) {
            this.subscriptionId = subscriptionId;
        }

        public void setExpiryDate(String expiryDate) {
            this.expiryDate = expiryDate;
        }

        public void setPlanStatus(String planStatus) {
            this.planStatus = planStatus;
        }

        public void setNextRenewalDate(String nextRenewalDate) {
            this.nextRenewalDate = nextRenewalDate;
        }

        public void setLastRenewalDate(String lastRenewalDate) {
            this.lastRenewalDate = lastRenewalDate;
        }

        public void setPlanName(String planName) {
            this.planName = planName;
        }

        public void setAccountBalance(String accountBalance) {
            this.accountBalance = accountBalance;
        }
    }
}

