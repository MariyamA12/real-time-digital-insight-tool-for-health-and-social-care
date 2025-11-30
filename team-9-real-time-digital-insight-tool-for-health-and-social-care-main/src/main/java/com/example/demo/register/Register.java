package com.example.demo.register;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class Register {
    @NotEmpty(message = "User type is required")
    private String userType;

    @NotEmpty(message = "Email is required")
    @Email(message = "Invalid email format")
    private String userEmail;

    @NotEmpty(message = "Password is required")
    @Size(min = 6, max = 50, message = "Password must be between 6 and 50 characters")
    private String userPassword;

    public Register() {
        this.userType = "";
        this.userEmail = "";
        this.userPassword = "";
    }
}
