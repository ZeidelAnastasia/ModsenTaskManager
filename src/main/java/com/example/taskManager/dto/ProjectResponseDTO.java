package com.example.taskManager.dto;

import com.example.taskManager.entity.User;
import com.example.taskManager.entity.enums.ProjectStatus;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(description = "Project response")
public record ProjectResponseDTO(

        @Schema(
                description = "Project unique identifier",
                example = "684bc123a7b4c8d2f8f2e5a1"
        )
        String id,

        @Schema(
                description = "Project name",
                example = "Task Manager",
                minLength = 2,
                maxLength = 100
        )
        String name,

        @Schema(
                description = "Project owner information",
                implementation = User.class
        )
        User owner,

        @Schema(
                description = "Current project status",
                allowableValues = {"ACTIVE", "COMPLETED"}
        )
        ProjectStatus status,

        @Schema(
                description = "Project creation timestamp",
                example = "2026-01-01T10:30:00",
                format = "date-time"
        )
        LocalDateTime createdAt
) {
}
