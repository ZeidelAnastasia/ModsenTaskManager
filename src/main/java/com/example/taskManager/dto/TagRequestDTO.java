package com.example.taskManager.dto;

import org.hibernate.validator.constraints.NotBlank;

public record TagRequestDTO(

        @NotBlank
        String name
) {
}
