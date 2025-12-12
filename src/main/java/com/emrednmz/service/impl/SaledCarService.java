package com.emrednmz.service.impl;

import com.emrednmz.dto.*;
import com.emrednmz.enums.CarStatusType;
import com.emrednmz.enums.CurrencyType;
import com.emrednmz.exception.BaseException;
import com.emrednmz.exception.ErrorMessage;
import com.emrednmz.exception.MessageType;
import com.emrednmz.model.*;
import com.emrednmz.repository.*;
import com.emrednmz.service.ICurrencyService;
import com.emrednmz.service.ISaledCarService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class SaledCarService implements ISaledCarService {
    @Autowired
    private SaledCarRepository saledCarRepository;
    @Autowired
    private CarRepository carRepository;
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private AddressRepository addressRepository;
    @Autowired
    private GalleristRepository galleristRepository;

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private ICurrencyService currencyService;

    private boolean checkAmount(SaledCarRequest request){
        Optional<Customer> optCustomer = customerRepository.findById(request.getCustomerId());
        if(optCustomer.isEmpty()){
            throw new BaseException(new ErrorMessage(MessageType.NOT_FOUND_CUSTOMER,request.getCustomerId().toString()));
        }

        Optional<Car> optCar = carRepository.findById(request.getCarId());
        if (optCar.isEmpty()){
            throw new BaseException(new ErrorMessage(MessageType.NOT_FOUND_CAR,request.getCarId().toString()));
        }

        String carCurrencyType = String.valueOf(optCar.get().getCurrencyType());
        String customerCurrencyType = String.valueOf(optCustomer.get().getAccount().getCurrencyType());

        BigDecimal carPrice =  optCar.get().getPrice();
        BigDecimal customerAmount = optCustomer.get().getAccount().getAmount();

        CurrencyResponse currency = currencyService.getCurrency("TRY", "USD");
        List<Data> data = currency.getResult().getData();
        BigDecimal rate = new BigDecimal(data.get(0).getRate());


        if(carCurrencyType.equals(customerCurrencyType)){
            if(customerAmount.compareTo(carPrice) >= 0){
                return true;
            }
            return false;
        } else if (carCurrencyType.equals("TL")&& customerCurrencyType.equals("USD")) {
            BigDecimal customerTlAmount = customerAmount.multiply(rate);
            if (customerTlAmount.compareTo(carPrice) >= 0){
                return true;
            }
            return false;

        }else {
            BigDecimal carTlamount = carPrice.multiply(rate);
            if (carTlamount.compareTo(customerAmount) >= 0){
                return true;
            }
            return false;
        }
    }

    private boolean checkCar(SaledCarRequest request) {
        Optional<Car> optCar = carRepository.findById(request.getCarId());

        if (optCar.isEmpty()) {
            throw new BaseException(new ErrorMessage(MessageType.NOT_FOUND_CAR, request.getCarId().toString()));
        }

        return optCar.get().getCarStatusType() == CarStatusType.SALEBLE;
    }


    private SaledCar createSaledCar(SaledCarRequest request){
        SaledCar saledCar = new SaledCar();
        BeanUtils.copyProperties(request,saledCar);
        saledCar.setCreateTime(new Date());
        return saledCar;
    }

    private CustomerResponse createCustomer(Long customerId){
        Optional<Customer> optCustomer = customerRepository.findById(customerId);
        if(optCustomer.isEmpty()){
            throw new BaseException(new ErrorMessage(MessageType.NOT_FOUND_CUSTOMER,customerId.toString()));
        }
        CustomerResponse response = new CustomerResponse();
        BeanUtils.copyProperties(optCustomer.get(), response);

        Optional<Address> optAddress = addressRepository.findById(optCustomer.get().getAddress().getId());
        AddressResponse addressResponse = new AddressResponse();
        BeanUtils.copyProperties(optAddress.get(), addressResponse);

        Optional<Account> optAccount = accountRepository.findById(optCustomer.get().getAccount().getId());
        AccountResponse accountResponse = new AccountResponse();
        BeanUtils.copyProperties(optAccount.get(), accountResponse);

        response.setAddress(addressResponse);
        response.setAccount(accountResponse);
        return response;

    }

    private GalleristResponse createGallerist(Long galleristId){
        Optional<Gallerist> optGallerist = galleristRepository.findById(galleristId);
        if (optGallerist.isEmpty()){
            throw new BaseException(new ErrorMessage(MessageType.NOT_FOUND_GALLERIST, galleristId.toString()));
        }
        GalleristResponse response = new GalleristResponse();
        BeanUtils.copyProperties(optGallerist.get(),response);

        Optional<Address> optAddress = addressRepository.findById(optGallerist.get().getAddress().getId());
        AddressResponse addressResponse = new AddressResponse();
        BeanUtils.copyProperties(optAddress.get(), addressResponse);

        response.setAddress(addressResponse);

        return response;

    }

    private CarResponse createCar(Long carId){
        Optional<Car> optCar = carRepository.findById(carId);
        if (optCar.isEmpty()){
            throw new BaseException(new ErrorMessage(MessageType.NOT_FOUND_CAR,carId.toString()));
        }

        CarResponse response = new CarResponse();
        BeanUtils.copyProperties(optCar.get(), response);

        optCar.get().setCarStatusType(CarStatusType.SALED);

        carRepository.save(optCar.get());
        return response;
    }


    @Override
    public SaledCarResponse buyCar(SaledCarRequest request) {
        if (checkAmount(request) && checkCar(request)){
            SaledCar savedSaledCar = saledCarRepository.save(createSaledCar(request));


            SaledCarResponse response = new SaledCarResponse();
            BeanUtils.copyProperties(savedSaledCar, response);

            response.setCustomer(createCustomer(request.getCustomerId()));
            response.setGallerist(createGallerist(request.getGalleristId()));
            response.setCar(createCar(request.getCarId()));


            return response;

        }

        throw new BaseException(new ErrorMessage(MessageType.GENERAL_EXCEPTION,"Genel"));
    }
}
