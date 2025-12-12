package com.emrednmz.service.impl;

import com.emrednmz.dto.*;
import com.emrednmz.exception.BaseException;
import com.emrednmz.exception.ErrorMessage;
import com.emrednmz.exception.MessageType;
import com.emrednmz.model.Address;
import com.emrednmz.model.Car;
import com.emrednmz.model.Gallerist;
import com.emrednmz.model.GalleristCar;
import com.emrednmz.repository.AddressRepository;
import com.emrednmz.repository.CarRepository;
import com.emrednmz.repository.GalleristCarRepository;
import com.emrednmz.repository.GalleristRepository;
import com.emrednmz.service.IGalleristCarService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Optional;

@Service
public class GalleristCarService implements IGalleristCarService {
    @Autowired
    private GalleristCarRepository galleristCarRepository;
    @Autowired
    private GalleristRepository galleristRepository;
    @Autowired
    private CarRepository carRepository;
   @Autowired
   private AddressRepository addressRepository;

    private GalleristCar createGalleristCar(GalleristCarRequest request){
        Optional<Gallerist> optGallerist = galleristRepository.findById(request.getGalleristId());
        if (optGallerist.isEmpty()){
            throw new BaseException(new ErrorMessage(MessageType.NOT_FOUND_GALLERIST, request.getGalleristId().toString()));
        }

        Optional<Car> optCar = carRepository.findById(request.getCarId());
        if (optCar.isEmpty()){
            throw new BaseException(new ErrorMessage(MessageType.NOT_FOUND_CAR, request.getCarId().toString()));
        }

        GalleristCar galleristCar = new GalleristCar();
        galleristCar.setGallerist(optGallerist.get());
        galleristCar.setCar(optCar.get());
        galleristCar.setCreateTime(new Date());
        return galleristCar;
    }


    @Override
    public GalleristCarResponse saveGalleristCar(GalleristCarRequest request) {

        GalleristCar savedGalleristCar = galleristCarRepository.save(createGalleristCar(request));

        Optional<Gallerist> optGallerist = galleristRepository.findById(savedGalleristCar.getGallerist().getId());
        GalleristResponse galleristResponse = new GalleristResponse();
        BeanUtils.copyProperties(optGallerist.get(), galleristResponse);

        Optional<Address> optAddress = addressRepository.findById(savedGalleristCar.getGallerist().getAddress().getId());
        AddressResponse addressResponse = new AddressResponse();
        BeanUtils.copyProperties(optAddress.get(),addressResponse);

        galleristResponse.setAddress(addressResponse);

        Optional<Car> optCar = carRepository.findById(savedGalleristCar.getCar().getId());
        CarResponse carResponse = new CarResponse();
        BeanUtils.copyProperties(optCar.get(), carResponse);

        GalleristCarResponse response = new GalleristCarResponse();
        response.setCar(carResponse);
        response.setGallerist(galleristResponse);

        return response;
    }
}
