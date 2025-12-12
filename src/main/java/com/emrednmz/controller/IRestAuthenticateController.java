package com.emrednmz.controller;

import com.emrednmz.dto.AuthRequest;
import com.emrednmz.dto.AuthResponse;
import com.emrednmz.dto.DtoUser;
import com.emrednmz.dto.RefreshTokenRequest;

public interface IRestAuthenticateController {
    RootEntity<DtoUser> register(AuthRequest request);
    RootEntity<AuthResponse> authenticate(AuthRequest request);
    RootEntity<AuthResponse> refreshToken(RefreshTokenRequest request);
}
