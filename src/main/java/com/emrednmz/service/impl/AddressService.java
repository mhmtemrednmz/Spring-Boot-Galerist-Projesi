package com.emrednmz.service.impl;

import com.emrednmz.dto.AddressRequest;
import com.emrednmz.dto.AddressResponse;
import com.emrednmz.model.Address;
import com.emrednmz.repository.AddressRepository;
import com.emrednmz.service.IAddressService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class AddressService implements IAddressService {
    @Autowired
    private AddressRepository addressRepository;

    private Address createAddress(AddressRequest request){
        Address address = new Address();
        BeanUtils.copyProperties(request, address);
        address.setCreateTime(new Date());
        return address;
    }

    @Override
    public AddressResponse saveAddress(AddressRequest request) {
        AddressResponse response = new AddressResponse();
        Address savedAddress = addressRepository.save(createAddress(request));
        BeanUtils.copyProperties(savedAddress,response);

        return response;
    }
}
