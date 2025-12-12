package com.emrednmz.controller;

import com.emrednmz.dto.CustomerRequest;
import com.emrednmz.dto.CustomerResponse;

public interface IRestCustomerController {
    RootEntity<CustomerResponse> saveCustomer(CustomerRequest request);
}
