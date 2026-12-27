package com.firstdemo.foodapp.dto;

public class LoginResponseDTO {

    private String token;
    private String message;
    private Long userId;
    private String role;

    public LoginResponseDTO(String token, String message, Long userId, String role) {
        this.token = token;
        this.message = message;
        this.userId = userId;
        this.role = role;
    }

    public String getToken() {
        return token;
    }

    public String getMessage() {
        return message;
    }

    public Long getUserId() {
        return userId;
    }

    public String getRole() {
        return role;
    }
}