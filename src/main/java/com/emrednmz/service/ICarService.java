package com.emrednmz.service;

import com.emrednmz.dto.CarRequest;
import com.emrednmz.dto.CarResponse;

public interface ICarService {
    CarResponse saveCar(CarRequest request);
}
