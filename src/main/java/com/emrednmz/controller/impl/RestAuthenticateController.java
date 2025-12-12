package com.emrednmz.controller.impl;

import com.emrednmz.controller.IRestAuthenticateController;
import com.emrednmz.controller.RestBaseController;
import com.emrednmz.controller.RootEntity;
import com.emrednmz.dto.AuthRequest;
import com.emrednmz.dto.AuthResponse;
import com.emrednmz.dto.DtoUser;
import com.emrednmz.dto.RefreshTokenRequest;
import com.emrednmz.service.IAutheticateService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RestAuthenticateController extends RestBaseController implements IRestAuthenticateController {
    @Autowired
    private IAutheticateService autheticateService;

    @PostMapping("/register")
    @Override
    public RootEntity<DtoUser> register(@Valid @RequestBody AuthRequest request) {
        return ok(autheticateService.register(request));
    }

    @PostMapping("/authenticate")
    @Override
    public RootEntity<AuthResponse> authenticate(@RequestBody AuthRequest request) {
        return ok(autheticateService.authenticate(request));
    }

    @PostMapping("/refreshToken")
    @Override
    public RootEntity<AuthResponse> refreshToken(@Valid @RequestBody RefreshTokenRequest request) {
        return ok(autheticateService.refreshToken(request));
    }


}
