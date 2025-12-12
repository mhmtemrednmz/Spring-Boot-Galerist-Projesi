package com.emrednmz.dto;

public class SaledCarResponse {
    private CustomerResponse customer;
    private GalleristResponse gallerist;
    private CarResponse car;

    public CustomerResponse getCustomer() {
        return customer;
    }

    public void setCustomer(CustomerResponse customer) {
        this.customer = customer;
    }

    public GalleristResponse getGallerist() {
        return gallerist;
    }

    public void setGallerist(GalleristResponse gallerist) {
        this.gallerist = gallerist;
    }

    public CarResponse getCar() {
        return car;
    }

    public void setCar(CarResponse car) {
        this.car = car;
    }
}
