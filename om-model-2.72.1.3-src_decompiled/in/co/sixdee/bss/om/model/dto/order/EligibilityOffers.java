/*
 * Decompiled with CFR 0.152.
 */
package in.co.sixdee.bss.om.model.dto.order;

import in.co.sixdee.bss.om.model.dto.order.ProductOffering;
import java.io.Serializable;
import java.util.List;

public class EligibilityOffers
implements Serializable {
    private static final long serialVersionUID = 1L;
    private List<ProductOffering> productOfferings;
    private PoStatus eligibilityType;

    public List<ProductOffering> getProductOfferings() {
        return this.productOfferings;
    }

    public PoStatus getEligibilityType() {
        return this.eligibilityType;
    }

    public void setProductOfferings(List<ProductOffering> productOfferings) {
        this.productOfferings = productOfferings;
    }

    public void setEligibilityType(PoStatus eligibilityType) {
        this.eligibilityType = eligibilityType;
    }

    public String toString() {
        return "EligibilityOffers(productOfferings=" + this.getProductOfferings() + ", eligibilityType=" + this.getEligibilityType() + ")";
    }

    public static class PoStatus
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

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof PoStatus)) {
                return false;
            }
            PoStatus other = (PoStatus)o;
            if (!other.canEqual(this)) {
                return false;
            }
            String this$id = this.getId();
            String other$id = other.getId();
            if (this$id == null ? other$id != null : !this$id.equals(other$id)) {
                return false;
            }
            String this$name = this.getName();
            String other$name = other.getName();
            return !(this$name == null ? other$name != null : !this$name.equals(other$name));
        }

        protected boolean canEqual(Object other) {
            return other instanceof PoStatus;
        }

        public int hashCode() {
            int PRIME = 59;
            int result = 1;
            String $id = this.getId();
            result = result * 59 + ($id == null ? 43 : $id.hashCode());
            String $name = this.getName();
            result = result * 59 + ($name == null ? 43 : $name.hashCode());
            return result;
        }

        public String toString() {
            return "EligibilityOffers.PoStatus(id=" + this.getId() + ", name=" + this.getName() + ")";
        }
    }
}

