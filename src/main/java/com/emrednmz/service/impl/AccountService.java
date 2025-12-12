package com.emrednmz.service.impl;

import com.emrednmz.dto.AccountRequest;
import com.emrednmz.dto.AccountResponse;
import com.emrednmz.model.Account;
import com.emrednmz.repository.AccountRepository;
import com.emrednmz.service.IAccountService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class AccountService implements IAccountService {
    @Autowired
    private AccountRepository accountRepository;

    private Account createAccount(AccountRequest request){
        Account account = new Account();
        BeanUtils.copyProperties(request,account);
        account.setCreateTime(new Date());
        return account;
    }


    @Override
    public AccountResponse saveAccount(AccountRequest request) {
        AccountResponse response = new AccountResponse();
        Account savedAccount = accountRepository.save(createAccount(request));
        BeanUtils.copyProperties(savedAccount,response);
        return response;
    }
}
