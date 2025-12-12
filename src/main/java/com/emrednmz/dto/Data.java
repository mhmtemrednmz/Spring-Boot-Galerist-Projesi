package com.emrednmz.dto;

public class Data {
    private String code;
    private String name;
    private String rate;
    private String calculatedstr;
    private Double calculated;

    // Getter ve Setter metotları
    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRate() {
        return rate;
    }

    public void setRate(String rate) {
        this.rate = rate;
    }

    public String getCalculatedstr() {
        return calculatedstr;
    }

    public void setCalculatedstr(String calculatedstr) {
        this.calculatedstr = calculatedstr;
    }

    public Double getCalculated() {
        return calculated;
    }

    public void setCalculated(Double calculated) {
        this.calculated = calculated;
    }
}
