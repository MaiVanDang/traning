package com.practice.dto;

public class UserDto {
    private String username;
    private String email;

    public UserDto(String username, String email) {
        this.username = username;
        this.email = email;
    }

    // getters
    public String getUsername() { return username; }
    public String getEmail() { return email; }
}
