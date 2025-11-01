/*
 * Decompiled with CFR 0.152.
 */
package in.co.sixdee.bss.om.model.dto.sm;

import in.co.sixdee.bss.om.model.dto.sm.Offer;
import java.io.Serializable;
import java.util.List;

public class SMViewSubscriptionResponse
implements Serializable {
    private static final long serialVersionUID = 5099972779293952453L;
    private ResponseParam responseParam;

    public ResponseParam getResponseParam() {
        return this.responseParam;
    }

    public void setResponseParam(ResponseParam responseParam) {
        this.responseParam = responseParam;
    }

    public static class ResponseParam
    implements Serializable {
        private static final long serialVersionUID = -3478537630988156322L;
        private List<Offer> offers;

        public List<Offer> getOffers() {
            return this.offers;
        }

        public void setOffers(List<Offer> offers) {
            this.offers = offers;
        }
    }
}

