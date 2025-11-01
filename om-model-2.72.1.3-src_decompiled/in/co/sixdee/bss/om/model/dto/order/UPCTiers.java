/*
 * Decompiled with CFR 0.152.
 */
package in.co.sixdee.bss.om.model.dto.order;

import java.io.Serializable;

public class UPCTiers
implements Serializable {
    private static final long serialVersionUID = 1L;
    private String id;
    private String name;
    private String startRange;
    private String endRange;
    private String price;
    private String factor;
    private PriceFrequency frequency;

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getStartRange() {
        return this.startRange;
    }

    public String getEndRange() {
        return this.endRange;
    }

    public String getPrice() {
        return this.price;
    }

    public String getFactor() {
        return this.factor;
    }

    public PriceFrequency getFrequency() {
        return this.frequency;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setStartRange(String startRange) {
        this.startRange = startRange;
    }

    public void setEndRange(String endRange) {
        this.endRange = endRange;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public void setFactor(String factor) {
        this.factor = factor;
    }

    public void setFrequency(PriceFrequency frequency) {
        this.frequency = frequency;
    }

    public class PriceFrequency
    implements Serializable {
        private static final long serialVersionUID = 1L;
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

