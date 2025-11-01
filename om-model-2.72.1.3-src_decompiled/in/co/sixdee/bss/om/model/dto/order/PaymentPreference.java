/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  io.swagger.annotations.ApiModel
 */
package in.co.sixdee.bss.om.model.dto.order;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.annotations.ApiModel;
import java.io.Serializable;
import java.util.List;

@ApiModel(description="A Payment preference which  can  be used to specify the preferences of payment for the customer")
public class PaymentPreference
implements Serializable {
    private static final long serialVersionUID = 1L;
    private String subscriberId;
    private String subscriberLevel;
    private List<Preferences> preferences;

    public String getSubscriberId() {
        return this.subscriberId;
    }

    public String getSubscriberLevel() {
        return this.subscriberLevel;
    }

    public List<Preferences> getPreferences() {
        return this.preferences;
    }

    public void setSubscriberId(String subscriberId) {
        this.subscriberId = subscriberId;
    }

    public void setSubscriberLevel(String subscriberLevel) {
        this.subscriberLevel = subscriberLevel;
    }

    public void setPreferences(List<Preferences> preferences) {
        this.preferences = preferences;
    }

    public String toString() {
        return "PaymentPreference(subscriberId=" + this.getSubscriberId() + ", subscriberLevel=" + this.getSubscriberLevel() + ", preferences=" + this.getPreferences() + ")";
    }

    @JsonIgnoreProperties(ignoreUnknown=true)
    public static class Preferences
    implements Serializable {
        private static final long serialVersionUID = 1L;
        private String paymentPreferenceId;
        private String paymentPreferenceName;

        public String getPaymentPreferenceId() {
            return this.paymentPreferenceId;
        }

        public String getPaymentPreferenceName() {
            return this.paymentPreferenceName;
        }

        public void setPaymentPreferenceId(String paymentPreferenceId) {
            this.paymentPreferenceId = paymentPreferenceId;
        }

        public void setPaymentPreferenceName(String paymentPreferenceName) {
            this.paymentPreferenceName = paymentPreferenceName;
        }

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof Preferences)) {
                return false;
            }
            Preferences other = (Preferences)o;
            if (!other.canEqual(this)) {
                return false;
            }
            String this$paymentPreferenceId = this.getPaymentPreferenceId();
            String other$paymentPreferenceId = other.getPaymentPreferenceId();
            if (this$paymentPreferenceId == null ? other$paymentPreferenceId != null : !this$paymentPreferenceId.equals(other$paymentPreferenceId)) {
                return false;
            }
            String this$paymentPreferenceName = this.getPaymentPreferenceName();
            String other$paymentPreferenceName = other.getPaymentPreferenceName();
            return !(this$paymentPreferenceName == null ? other$paymentPreferenceName != null : !this$paymentPreferenceName.equals(other$paymentPreferenceName));
        }

        protected boolean canEqual(Object other) {
            return other instanceof Preferences;
        }

        public int hashCode() {
            int PRIME = 59;
            int result = 1;
            String $paymentPreferenceId = this.getPaymentPreferenceId();
            result = result * 59 + ($paymentPreferenceId == null ? 43 : $paymentPreferenceId.hashCode());
            String $paymentPreferenceName = this.getPaymentPreferenceName();
            result = result * 59 + ($paymentPreferenceName == null ? 43 : $paymentPreferenceName.hashCode());
            return result;
        }

        public String toString() {
            return "PaymentPreference.Preferences(paymentPreferenceId=" + this.getPaymentPreferenceId() + ", paymentPreferenceName=" + this.getPaymentPreferenceName() + ")";
        }
    }
}

