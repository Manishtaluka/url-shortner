package com.linkvault.dto;

public class LoginResponse {

    private Long id;
    private String username;
    private String email;
    private String password;
    private String message;

    public LoginResponse(
            Long id,
            String username,
            String email,
            String password,
            String message) {

        this.id = id;
        this.username = username;
        this.email = email;
        this.password = password;
        this.message = message;
    }

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getMessage() {
        return message;
    }
}