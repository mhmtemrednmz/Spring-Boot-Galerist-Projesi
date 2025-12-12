package com.emrednmz.dto;

import com.emrednmz.model.Car;
import com.emrednmz.model.Gallerist;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
public class GalleristCarResponse {
    private GalleristResponse gallerist;

    private CarResponse car;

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
