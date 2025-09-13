package com.example.auth.dto;

import jakarta.validation.constraints.*;

public record SignUpRequest(@NotBlank String name, @Email String email, @NotBlank String password, @NotBlank String role) {
}

