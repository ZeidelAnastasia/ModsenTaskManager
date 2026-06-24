package com.example.taskManager.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Tag response")
public record TagResponseDTO(

        @Schema(
                description = "Unique tag identifier",
                example = "684bc123a7b4c8d2f8f2e5a1"
        )
        String id,

        @Schema(
                description = "tag name",
                example = "backend"
        )
        String name
) {
}
