package com.example.taskManager.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Authentication request")
public record AuthRequestDTO(

        @Schema(
                description = "User email address",
                example = "john.doe@example.com",
                format = "email"
        )
        @Email
        @NotBlank
        String email,

        @Schema(
                description = "User password",
                example = "SecurePass123",
                minLength = 6
        )
        @NotBlank
        @Size(min = 6)
        String password
) {
}
