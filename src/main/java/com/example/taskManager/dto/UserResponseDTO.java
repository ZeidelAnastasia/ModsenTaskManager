package com.example.taskManager.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;
import java.util.UUID;

@Schema(description = "User response")
public record UserResponseDTO(

        @Schema(
                description = "User unique identifier",
                example = "684bc123-4567-4890-9abc-def123456789",
                format = "uuid"
        )
        UUID id,

        @Schema(
                description = "User email address",
                example = "john.doe@example.com",
                format = "email"
        )
        String email,

        @Schema(
                description = "User account creation timestamp",
                example = "2026-01-01T10:30:00",
                format = "date-time"
        )
        LocalDateTime createdAt
) {
}
