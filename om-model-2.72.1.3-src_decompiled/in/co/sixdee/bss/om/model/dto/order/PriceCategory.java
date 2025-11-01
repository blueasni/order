/*
 * Decompiled with CFR 0.152.
 */
package in.co.sixdee.bss.om.model.dto.order;

import java.io.Serializable;

public class PriceCategory {
    private String id;
    private String name;
    private BillingChargeType billingChargeType;
    private BillingChargeCategory billingChargeCategory;

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public BillingChargeType getBillingChargeType() {
        return this.billingChargeType;
    }

    public BillingChargeCategory getBillingChargeCategory() {
        return this.billingChargeCategory;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBillingChargeType(BillingChargeType billingChargeType) {
        this.billingChargeType = billingChargeType;
    }

    public void setBillingChargeCategory(BillingChargeCategory billingChargeCategory) {
        this.billingChargeCategory = billingChargeCategory;
    }

    public class BillingChargeType
    implements Serializable {
        private static final long serialVersionUID = -8544452441101714121L;
        private String id;
        private String name;

        public String getId() {
            return this.id;
        }

        public String getName() {
            return this.name;
        }

        public void setId(String id) {
            this.id = id;
        }

        public void setName(String name) {
            this.name = name;
        }
    }

    public class BillingChargeCategory
    implements Serializable {
        private static final long serialVersionUID = -4414782822864801838L;
        private String id;
        private String name;

        public String getId() {
            return this.id;
        }

        public String getName() {
            return this.name;
        }

        public void setId(String id) {
            this.id = id;
        }

        public void setName(String name) {
            this.name = name;
        }
    }
}

