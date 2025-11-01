/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonAlias
 */
package in.co.sixdee.bss.om.model.dto.order;

import com.fasterxml.jackson.annotation.JsonAlias;
import java.io.Serializable;

public class Dataset
implements Serializable {
    private static final long serialVersionUID = 1L;
    @JsonAlias(value={"id"})
    private String name;
    private String value;

    public String getName() {
        return this.name;
    }

    public String getValue() {
        return this.value;
    }

    @JsonAlias(value={"id"})
    public void setName(String name) {
        this.name = name;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public String toString() {
        return "Dataset(name=" + this.getName() + ", value=" + this.getValue() + ")";
    }
}

