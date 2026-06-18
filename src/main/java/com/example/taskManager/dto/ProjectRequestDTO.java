package com.example.taskManager.dto;

import com.example.taskManager.entity.enums.ProjectStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ProjectRequestDTO(

        @NotBlank
        @Size(min = 2, max = 100)
        String name,

        @NotNull
        ProjectStatus status
) {
}
