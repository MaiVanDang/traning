package com.practice.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class UserDto {
    private String username;



    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;

    public UserDto(String username, String email) {
        this.username = username;
        this.email = email;
    }

    public UserDto() {

    }
}
