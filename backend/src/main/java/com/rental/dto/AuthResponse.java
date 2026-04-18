package com.rental.dto;

public class AuthResponse {
    private String token, email, role, fullName;
    private Long userId;
    public AuthResponse(String token, String email, String role, String fullName, Long userId) {
        this.token = token; this.email = email; this.role = role;
        this.fullName = fullName; this.userId = userId;
    }
    public String getToken() { return token; }
    public String getEmail() { return email; }
    public String getRole() { return role; }
    public String getFullName() { return fullName; }
    public Long getUserId() { return userId; }
}
