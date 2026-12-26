package com.example.private_club.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record QrCodeDTO(UUID id,
                        UUID userId,
                        LocalDateTime createdAt,
                        boolean isUsed,
                        LocalDateTime usedAt) {
}
