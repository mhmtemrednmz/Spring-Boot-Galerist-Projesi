package com.emrednmz.service;

import com.emrednmz.dto.AddressRequest;
import com.emrednmz.dto.AddressResponse;

public interface IAddressService {
    AddressResponse saveAddress(AddressRequest request);

}
