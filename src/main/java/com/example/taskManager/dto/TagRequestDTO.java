package com.example.taskManager.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import org.hibernate.validator.constraints.NotBlank;

@Schema(description = "Tag request")
public record TagRequestDTO(

        @Schema(
                description = "tag name",
                example = "backend"
        )
        @NotBlank
        String name
) {
}
