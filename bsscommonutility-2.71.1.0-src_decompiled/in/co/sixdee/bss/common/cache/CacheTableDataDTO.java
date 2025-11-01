/*
 * Decompiled with CFR 0.152.
 */
package in.co.sixdee.bss.common.cache;

import java.io.Serializable;
import java.util.HashMap;

public class CacheTableDataDTO
implements Serializable {
    private static final long serialVersionUID = 1L;
    private HashMap<String, String> ngTableData;

    public HashMap<String, String> getNgTableData() {
        return this.ngTableData;
    }

    public void setNgTableData(HashMap<String, String> ngTableData) {
        this.ngTableData = ngTableData;
    }

    public String toString() {
        return "NGTableDataDTO [ngTableData=" + this.ngTableData + "]";
    }
}

