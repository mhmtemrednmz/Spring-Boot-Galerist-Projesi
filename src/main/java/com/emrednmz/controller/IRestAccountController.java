package com.emrednmz.controller;

import com.emrednmz.dto.AccountRequest;
import com.emrednmz.dto.AccountResponse;

public interface IRestAccountController {
    RootEntity<AccountResponse> saveAccount(AccountRequest request);
}
