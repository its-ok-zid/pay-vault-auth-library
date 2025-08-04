package com.payvault.common.auth.dto;

public class JwtValidationResponse {
    private boolean valid;
    private String username;
    private String role;

    public JwtValidationResponse() {
    }

    public JwtValidationResponse(boolean valid, String username, String role) {
        this.valid = valid;
        this.username = username;
        this.role = role;
    }

    public boolean isValid() {
        return valid;
    }

    public String getUsername() {
        return username;
    }

    public String getRole() {
        return role;
    }
}
