package com.emrednmz.service.impl;

import com.emrednmz.dto.CarRequest;
import com.emrednmz.dto.CarResponse;
import com.emrednmz.model.Car;
import com.emrednmz.repository.CarRepository;
import com.emrednmz.service.ICarService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class CarService implements ICarService {
    @Autowired
    private CarRepository carRepository;

    private Car createCar(CarRequest request){
        Car car = new Car();
        BeanUtils.copyProperties(request,car);
        car.setCreateTime(new Date());
        return car;
    }
    @Override
    public CarResponse saveCar(CarRequest request) {
        Car savedCar = carRepository.save(createCar(request));
        CarResponse response = new CarResponse();
        BeanUtils.copyProperties(savedCar, response);
        return response;
    }
}
