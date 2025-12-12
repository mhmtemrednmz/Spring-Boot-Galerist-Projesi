package com.emrednmz.controller.impl;

import com.emrednmz.controller.IRestAccountController;
import com.emrednmz.controller.RestBaseController;
import com.emrednmz.controller.RootEntity;
import com.emrednmz.dto.AccountRequest;
import com.emrednmz.dto.AccountResponse;
import com.emrednmz.exception.BaseException;
import com.emrednmz.service.IAccountService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("rest/api/account")
public class RestAccountController extends RestBaseController implements IRestAccountController {
    @Autowired
    private IAccountService accountService;
    @PostMapping("/save")
    @Override
    public RootEntity<AccountResponse> saveAccount(@Valid @RequestBody AccountRequest request) {
        return ok(accountService.saveAccount(request));
    }
}
