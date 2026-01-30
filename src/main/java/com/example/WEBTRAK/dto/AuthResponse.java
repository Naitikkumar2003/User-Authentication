package com.example.WEBTRAK.dto;

import java.util.List;

public class AuthResponse {

    private String email;
    private List<String> roles;

    public AuthResponse(String email, List<String> roles) {
        this.email = email;
        this.roles = roles;
    }

    public String getEmail() {
        return email;
    }

    public List<String> getRoles() {
        return roles;
    }
}
