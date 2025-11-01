/*
 * Decompiled with CFR 0.152.
 */
package in.co.sixdee.bss.om.model.dto.sm;

import java.io.Serializable;

public class SMResponse
implements Serializable {
    private static final long serialVersionUID = 7690611548569389779L;
    private SMResultParam resultParam;

    public SMResultParam getResultParam() {
        return this.resultParam;
    }

    public void setResultParam(SMResultParam resultParam) {
        this.resultParam = resultParam;
    }

    public static class SMResultParam
    implements Serializable {
        private String subscriptionId;
        private String planId;

        public String getSubscriptionId() {
            return this.subscriptionId;
        }

        public String getPlanId() {
            return this.planId;
        }

        public void setSubscriptionId(String subscriptionId) {
            this.subscriptionId = subscriptionId;
        }

        public void setPlanId(String planId) {
            this.planId = planId;
        }
    }
}

