package com.emrednmz.controller.impl;

import com.emrednmz.controller.IRestCustomerController;
import com.emrednmz.controller.RestBaseController;
import com.emrednmz.controller.RootEntity;
import com.emrednmz.dto.CustomerRequest;
import com.emrednmz.dto.CustomerResponse;
import com.emrednmz.service.ICustomerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("rest/api/customer")
public class RestCustomerController extends RestBaseController implements IRestCustomerController {
    @Autowired
    private ICustomerService customerService;
    @PostMapping("/save")
    @Override
    public RootEntity<CustomerResponse> saveCustomer(@Valid @RequestBody CustomerRequest request) {
        return ok(customerService.saveCustomer(request));
    }
}
