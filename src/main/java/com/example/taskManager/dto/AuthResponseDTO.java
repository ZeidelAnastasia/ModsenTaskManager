package com.example.taskManager.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Authentication response with JWT token")
public record AuthResponseDTO(

        @Schema(
                description = "JWT access token for API authentication"
        )
        String token
) {
}
