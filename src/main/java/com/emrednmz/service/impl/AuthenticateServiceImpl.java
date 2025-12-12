package com.emrednmz.service.impl;

import com.emrednmz.dto.AuthRequest;
import com.emrednmz.dto.AuthResponse;
import com.emrednmz.dto.DtoUser;
import com.emrednmz.dto.RefreshTokenRequest;
import com.emrednmz.exception.BaseException;
import com.emrednmz.exception.ErrorMessage;
import com.emrednmz.exception.MessageType;
import com.emrednmz.jwt.JwtService;
import com.emrednmz.model.RefreshToken;
import com.emrednmz.model.User;
import com.emrednmz.repository.RefreshTokenRepository;
import com.emrednmz.repository.UserRepository;
import com.emrednmz.service.IAutheticateService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Optional;
import java.util.UUID;

@Service
public class AuthenticateServiceImpl implements IAutheticateService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationProvider authenticationProvider;
    @Autowired
    private JwtService jwtService;
    @Autowired
    private RefreshTokenRepository refreshTokenRepository;

    private User createUser(AuthRequest input){
        User user = new User();
        user.setCreateTime(new Date());
        user.setUsername(input.getUsername());
        user.setPassword(passwordEncoder.encode(input.getPassword()));
        return user;

    }

    private RefreshToken createRefreshToken(User user){
        RefreshToken refreshToken = new RefreshToken();
        refreshToken.setCreateTime(new Date());
        refreshToken.setUser(user);
        refreshToken.setExpiredDate(new Date(System.currentTimeMillis() + 1000*60*60*4));
        refreshToken.setRefreshToken(UUID.randomUUID().toString());
        return refreshToken;
    }

    private boolean isValidRefreshToken(Date expireDate){
        return new Date().before(expireDate);
    }

    @Override
    public DtoUser register(AuthRequest request) {
        User savedUser = userRepository.save(createUser(request));
        DtoUser dtoUser = new DtoUser();
        BeanUtils.copyProperties(savedUser, dtoUser);
        return dtoUser;
    }

    @Override
    public AuthResponse authenticate(AuthRequest request) {
        try {
            UsernamePasswordAuthenticationToken authenticationToken =
                    new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword());
            authenticationProvider.authenticate(authenticationToken);
            Optional<User> optUser = userRepository.findByUsername(request.getUsername());
            String accessToken = jwtService.generateToken(optUser.get());
            RefreshToken refreshToken = refreshTokenRepository.save(createRefreshToken(optUser.get()));

            AuthResponse authResponse = new AuthResponse();
            authResponse.setAccessToken(accessToken);
            authResponse.setRefreshToken(refreshToken.getRefreshToken());
            return authResponse;
        } catch (Exception e){
            throw new BaseException(new ErrorMessage(MessageType.USERNAME_OR_PASSWORD_INVALİD, e.getMessage()));
        }
    }


    @Override
    public AuthResponse refreshToken(RefreshTokenRequest request) {
        Optional<RefreshToken> optRefreshToken = refreshTokenRepository.findByRefreshToken(request.getRefreshToken());

        if (optRefreshToken.isEmpty()){
            throw new BaseException(new ErrorMessage(MessageType.NOT_FOUND_REFRESHTOKEN,request.getRefreshToken()));
        }

        if (!isValidRefreshToken(optRefreshToken.get().getExpiredDate())){
            throw new BaseException(new ErrorMessage(MessageType.EXPIRED_REFRESHTOKEN, request.getRefreshToken()));
        }

        User user = optRefreshToken.get().getUser();
        String acccessToken = jwtService.generateToken(user);
        RefreshToken savedRefreshToken = refreshTokenRepository.save(createRefreshToken(user));

        return new  AuthResponse(acccessToken, savedRefreshToken.getRefreshToken());
    }
}
