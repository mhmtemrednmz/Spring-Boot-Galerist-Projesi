package com.emrednmz.service;

import com.emrednmz.dto.AccountRequest;
import com.emrednmz.dto.AccountResponse;

public interface IAccountService {
    AccountResponse saveAccount(AccountRequest request);
}
