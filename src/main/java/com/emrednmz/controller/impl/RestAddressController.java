package com.emrednmz.controller.impl;

import com.emrednmz.controller.IRestAddressController;
import com.emrednmz.controller.RestBaseController;
import com.emrednmz.controller.RootEntity;
import com.emrednmz.dto.AddressRequest;
import com.emrednmz.dto.AddressResponse;
import com.emrednmz.service.IAddressService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("rest/api/address")
public class RestAddressController extends RestBaseController implements IRestAddressController {
    @Autowired
    private IAddressService addressService;
    @PostMapping("/save")
    @Override
    public RootEntity<AddressResponse> saveAddress(@Valid @RequestBody AddressRequest request) {
        return ok(addressService.saveAddress(request));
    }
}
