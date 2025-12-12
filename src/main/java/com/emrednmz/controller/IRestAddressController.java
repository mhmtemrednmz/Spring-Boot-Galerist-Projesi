package com.emrednmz.controller;

import com.emrednmz.dto.AddressRequest;
import com.emrednmz.dto.AddressResponse;

public interface IRestAddressController {
    RootEntity<AddressResponse> saveAddress(AddressRequest request);
}
