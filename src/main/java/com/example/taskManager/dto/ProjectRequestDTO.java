package com.example.taskManager.dto;

import com.example.taskManager.entity.enums.ProjectStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Schema(description = "Request for creating project")
public record ProjectRequestDTO(

        @Schema(
                description = "Project name",
                example = "Task Manager",
                minimum = "2",
                maximum = "100"
        )
        @NotBlank
        @Size(min = 2, max = 100)
        String name,

        @Schema(
                description = "Project status",
                allowableValues = {"ACTIVE", "COMPLETED"}
        )
        @NotNull
        ProjectStatus status
) {
}
