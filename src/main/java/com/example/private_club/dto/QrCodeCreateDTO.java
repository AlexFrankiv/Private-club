package com.example.private_club.dto;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record QrCodeCreateDTO(@NotNull UUID userId) {
}
