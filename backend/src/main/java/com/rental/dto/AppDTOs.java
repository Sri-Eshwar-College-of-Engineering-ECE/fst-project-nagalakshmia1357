package com.rental.dto;

import jakarta.validation.constraints.*;

class AuthDTOs {

    public static class LoginRequest {
        @NotBlank @Email private String email;
        @NotBlank private String password;
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }

    public static class RegisterRequest {
        @NotBlank private String fullName;
        @NotBlank @Email private String email;
        @NotBlank @Size(min = 6) private String password;
        private String phone;
        @NotBlank private String role;
        public String getFullName() { return fullName; }
        public void setFullName(String fullName) { this.fullName = fullName; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
        public String getPhone() { return phone; }
        public void setPhone(String phone) { this.phone = phone; }
        public String getRole() { return role; }
        public void setRole(String role) { this.role = role; }
    }

    public static class AuthResponse {
        private String token, email, role, fullName;
        public AuthResponse(String token, String email, String role, String fullName) {
            this.token = token; this.email = email; this.role = role; this.fullName = fullName;
        }
        public String getToken() { return token; }
        public String getEmail() { return email; }
        public String getRole() { return role; }
        public String getFullName() { return fullName; }
    }
}
