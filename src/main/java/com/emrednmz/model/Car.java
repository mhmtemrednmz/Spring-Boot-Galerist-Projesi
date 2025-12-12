package com.emrednmz.model;

import com.emrednmz.enums.CarStatusType;
import com.emrednmz.enums.CurrencyType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Car extends BaseEntity{
    @Column
    private String plaka;
    @Column
    private String brand;
    @Column
    private String model;
    @Column
    private int productionYear;
    @Column
    private BigDecimal price;
    @Column
    @Enumerated(EnumType.STRING)
    private CurrencyType currencyType;
    @Column
    private BigDecimal damagePrice;
    @Column
    @Enumerated(EnumType.STRING)
    private CarStatusType carStatusType;

    public String getPlaka() {
        return plaka;
    }

    public void setPlaka(String plaka) {
        this.plaka = plaka;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getProductionYear() {
        return productionYear;
    }

    public void setProductionYear(int productionYear) {
        this.productionYear = productionYear;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public CurrencyType getCurrencyType() {
        return currencyType;
    }

    public void setCurrencyType(CurrencyType currencyType) {
        this.currencyType = currencyType;
    }

    public BigDecimal getDamagePrice() {
        return damagePrice;
    }

    public void setDamagePrice(BigDecimal damagePrice) {
        this.damagePrice = damagePrice;
    }

    public CarStatusType getCarStatusType() {
        return carStatusType;
    }

    public void setCarStatusType(CarStatusType carStatusType) {
        this.carStatusType = carStatusType;
    }
}
