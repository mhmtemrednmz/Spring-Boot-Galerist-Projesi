package com.emrednmz.service;

import com.emrednmz.dto.CustomerRequest;
import com.emrednmz.dto.CustomerResponse;

public interface ICustomerService {
    CustomerResponse saveCustomer(CustomerRequest request);
}
