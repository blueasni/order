/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 */
package in.co.sixdee.bss.om.model.dto.order;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;

public class LocationInfo
implements Serializable {
    private static final long serialVersionUID = -333243850982514939L;
    private String location1;
    private String cellId;
    private String imsi;
    private String lat;
    private String lon;
    private String cgi;
    @JsonProperty(value="cgi_hex")
    private String cgiHex;
    private String enodebid;

    public String toString() {
        return "LocationInfo(location1=" + this.getLocation1() + ", cellId=" + this.getCellId() + ", imsi=" + this.getImsi() + ", lat=" + this.getLat() + ", lon=" + this.getLon() + ", cgi=" + this.getCgi() + ", cgiHex=" + this.getCgiHex() + ", enodebid=" + this.getEnodebid() + ")";
    }

    public String getLocation1() {
        return this.location1;
    }

    public String getCellId() {
        return this.cellId;
    }

    public String getImsi() {
        return this.imsi;
    }

    public String getLat() {
        return this.lat;
    }

    public String getLon() {
        return this.lon;
    }

    public String getCgi() {
        return this.cgi;
    }

    public String getCgiHex() {
        return this.cgiHex;
    }

    public String getEnodebid() {
        return this.enodebid;
    }

    public void setLocation1(String location1) {
        this.location1 = location1;
    }

    public void setCellId(String cellId) {
        this.cellId = cellId;
    }

    public void setImsi(String imsi) {
        this.imsi = imsi;
    }

    public void setLat(String lat) {
        this.lat = lat;
    }

    public void setLon(String lon) {
        this.lon = lon;
    }

    public void setCgi(String cgi) {
        this.cgi = cgi;
    }

    @JsonProperty(value="cgi_hex")
    public void setCgiHex(String cgiHex) {
        this.cgiHex = cgiHex;
    }

    public void setEnodebid(String enodebid) {
        this.enodebid = enodebid;
    }
}

