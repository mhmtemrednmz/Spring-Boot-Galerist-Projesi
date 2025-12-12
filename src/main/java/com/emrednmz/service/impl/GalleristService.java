package com.emrednmz.service.impl;

import com.emrednmz.dto.AddressResponse;
import com.emrednmz.dto.GalleristRequest;
import com.emrednmz.dto.GalleristResponse;
import com.emrednmz.exception.BaseException;
import com.emrednmz.exception.ErrorMessage;
import com.emrednmz.exception.MessageType;
import com.emrednmz.model.Address;
import com.emrednmz.model.Gallerist;
import com.emrednmz.repository.AddressRepository;
import com.emrednmz.repository.GalleristRepository;
import com.emrednmz.service.IGalleristService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Optional;

@Service
public class GalleristService implements IGalleristService {
    @Autowired
    private GalleristRepository galleristRepository;
    @Autowired
    private AddressRepository addressRepository;

    private Gallerist createGallerist(GalleristRequest request){
        Gallerist gallerist = new Gallerist();
        BeanUtils.copyProperties(request, gallerist);

        Optional<Address> optAddress = addressRepository.findById(request.getAddressId());
        if(optAddress.isEmpty()){
            throw new BaseException(new ErrorMessage(MessageType.NOT_FOUND_GALLERIST, request.getAddressId().toString()));
        }
        gallerist.setAddress(optAddress.get());
        gallerist.setCreateTime(new Date());

        return gallerist;
    }

    @Override
    public GalleristResponse saveGallerist(GalleristRequest request) {
        Gallerist savedGallerist = galleristRepository.save(createGallerist(request));
        GalleristResponse response = new GalleristResponse();
        BeanUtils.copyProperties(savedGallerist, response);

        AddressResponse addressResponse = new AddressResponse();
        BeanUtils.copyProperties(savedGallerist.getAddress(), addressResponse);

        response.setAddress(addressResponse);

        return response;
    }
}
