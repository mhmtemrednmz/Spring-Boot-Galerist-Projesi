package com.emrednmz.service.impl;

import com.emrednmz.dto.AccountResponse;
import com.emrednmz.dto.AddressResponse;
import com.emrednmz.dto.CustomerRequest;
import com.emrednmz.dto.CustomerResponse;
import com.emrednmz.exception.BaseException;
import com.emrednmz.exception.ErrorMessage;
import com.emrednmz.exception.MessageType;
import com.emrednmz.model.Account;
import com.emrednmz.model.Address;
import com.emrednmz.model.Customer;
import com.emrednmz.repository.AccountRepository;
import com.emrednmz.repository.AddressRepository;
import com.emrednmz.repository.CustomerRepository;
import com.emrednmz.service.ICustomerService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Optional;

@Service
public class CustomerService implements ICustomerService {
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private AddressRepository addressRepository;
    @Autowired
    private AccountRepository accountRepository;

    private Customer createCustomer(CustomerRequest request){
        Customer customer = new Customer();

        Optional<Address> optAddress = addressRepository.findById(request.getAddressId());
        if(optAddress.isEmpty()){
            throw new BaseException(new ErrorMessage(MessageType.NOT_FOUND_ADDRESS, request.getAddressId().toString()));
        }

        Optional<Account> optAccount = accountRepository.findById(request.getAccountId());
        if(optAccount.isEmpty()){
            throw new BaseException(new ErrorMessage(MessageType.NOT_FOUND_ACCOUNT, request.getAccountId().toString()));
        }

        BeanUtils.copyProperties(request, customer);
        customer.setCreateTime(new Date());
        customer.setAddress(optAddress.get());
        customer.setAccount(optAccount.get());
        return customer;
    }



    @Override
    public CustomerResponse saveCustomer(CustomerRequest request) {
        Customer savedCustomer = customerRepository.save(createCustomer(request));
        CustomerResponse response = new CustomerResponse();
        BeanUtils.copyProperties(savedCustomer, response);

        AccountResponse accountResponse = new AccountResponse();
        AddressResponse addressResponse = new AddressResponse();
        BeanUtils.copyProperties(savedCustomer.getAccount(), accountResponse);
        BeanUtils.copyProperties(savedCustomer.getAddress(), addressResponse);

        response.setAccount(accountResponse);
        response.setAddress(addressResponse);

        return response;
    }
}
