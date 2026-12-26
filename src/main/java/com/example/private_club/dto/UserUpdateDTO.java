package com.example.private_club.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UserUpdateDTO(
        @NotBlank String firstName,
        @NotBlank String lastName,
        @Email String email) {
}
