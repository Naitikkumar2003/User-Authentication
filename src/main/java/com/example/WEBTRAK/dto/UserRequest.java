package com.example.WEBTRAK.dto;

import lombok.Data;

@Data
public class UserRequest {
    private String name;
    private String email;
    private String password;
    private String employeeId;
    private String role; // ROLE_HR, ROLE_EMPLOYEE, etc.
}
