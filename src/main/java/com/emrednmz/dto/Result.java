package com.emrednmz.dto;

import java.util.List;

public class Result {
    private String base;
    private String lastupdate;
    private List<Data> data;

    // Getter ve Setter metotları
    public String getBase() {
        return base;
    }

    public void setBase(String base) {
        this.base = base;
    }

    public String getLastupdate() {
        return lastupdate;
    }

    public void setLastupdate(String lastupdate) {
        this.lastupdate = lastupdate;
    }

    public List<Data> getData() {
        return data;
    }

    public void setData(List<Data> data) {
        this.data = data;
    }
}
