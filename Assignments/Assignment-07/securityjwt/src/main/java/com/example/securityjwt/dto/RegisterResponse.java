
package com.example.securityjwt.dto;

public class RegisterResponse {

    private String message;
    private String username;
    private String role;

    public RegisterResponse(String message, String username, String role) {
        this.message = message;
        this.username = username;
        this.role = role;
    }

    public String getMessage() {
        return message;
    }

    public String getUsername() {
        return username;
    }

    public String getRole() {
        return role;
    }
}
