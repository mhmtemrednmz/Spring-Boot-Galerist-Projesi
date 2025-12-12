package com.emrednmz.controller;

import com.emrednmz.dto.CarRequest;
import com.emrednmz.dto.CarResponse;

public interface IRestCarController {
    RootEntity<CarResponse> saveCar(CarRequest request);
}
