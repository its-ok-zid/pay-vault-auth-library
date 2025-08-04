package com.payvault.common.auth.dto;

public class LoginResponse {
    public String accessToken;
    public String tokenType = "Bearer";
    public String role;

    public LoginResponse(String token, String role) {
        this.accessToken = token;
        this.role = role;
    }
}
