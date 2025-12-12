package com.emrednmz.dto;

import jakarta.validation.constraints.NotEmpty;

public class RefreshTokenRequest {
    @NotEmpty
    private String refreshToken;

    public String getRefreshToken() {
        return refreshToken;
    }

    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }
}
