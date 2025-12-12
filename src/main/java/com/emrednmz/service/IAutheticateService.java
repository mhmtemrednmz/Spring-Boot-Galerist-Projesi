package com.emrednmz.service;

import com.emrednmz.dto.AuthRequest;
import com.emrednmz.dto.AuthResponse;
import com.emrednmz.dto.DtoUser;
import com.emrednmz.dto.RefreshTokenRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public interface IAutheticateService {
    DtoUser register(AuthRequest request);
    AuthResponse authenticate(AuthRequest request);
    AuthResponse refreshToken(RefreshTokenRequest request);
}
