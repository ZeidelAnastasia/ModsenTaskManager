package com.example.taskManager.controller.api;

import com.example.taskManager.common.annotation.CommonErrorResponses;
import com.example.taskManager.common.annotation.SuccessResponse;
import com.example.taskManager.common.annotation.UnauthorizedResponse;
import com.example.taskManager.dto.ProjectRequestDTO;
import com.example.taskManager.dto.ProjectResponseDTO;
import com.example.taskManager.entity.enums.ProjectStatus;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(
        name = "Projects",
        description = "Endpoints for managing projects"
)
@SecurityRequirement(name = "Bearer Authentication")
@UnauthorizedResponse
@CommonErrorResponses
@RequestMapping("/projects")
public interface ProjectApi {

    @Operation(
            summary = "Create a new project",
            description = "Creates a new project with the provided data. Returns the created project."
    )
    @SuccessResponse
    @PostMapping
    ResponseEntity<ProjectResponseDTO> create(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Project data to create",
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ProjectRequestDTO.class)
                    )
            )
            @org.springframework.web.bind.annotation.RequestBody
            @Valid
            ProjectRequestDTO dto
    );

    @Operation(
            summary = "Update an existing project",
            description = "Updates a project by its ID with the provided data. Returns the updated project."
    )
    @SuccessResponse
    @PutMapping("/{id}")
    ResponseEntity<ProjectResponseDTO> update(
            @Parameter(
                    description = "Project ID to update",
                    example = "684bc123a7b4c8d2f8f2e5a1",
                    required = true
            )
            @PathVariable String id,

            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Updated project data",
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ProjectRequestDTO.class)
                    )
            )
            @org.springframework.web.bind.annotation.RequestBody
            @Valid
            ProjectRequestDTO dto
    );

    @Operation(
            summary = "Delete a project",
            description = "Deletes a project by its ID. This operation cannot be undone."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "204",
                    description = "Project deleted successfully",
                    content = @Content
            )
    })
    @DeleteMapping("/{id}")
    ResponseEntity<Void> delete(
            @Parameter(
                    description = "Project ID to delete",
                    example = "684bc123a7b4c8d2f8f2e5a1",
                    required = true
            )
            @PathVariable String id
    );

    @Operation(
            summary = "Get project by ID",
            description = "Retrieves detailed information about a specific project by its ID."
    )
    @SuccessResponse
    @GetMapping("/{id}")
    ResponseEntity<ProjectResponseDTO> getById(
            @Parameter(
                    description = "Project ID to retrieve",
                    example = "684bc123a7b4c8d2f8f2e5a1",
                    required = true
            )
            @PathVariable String id
    );

    @Operation(
            summary = "Get paginated list of projects",
            description = "Retrieves a paginated list of projects with optional filtering by name and status."
    )
    @SuccessResponse
    @GetMapping
    ResponseEntity<Page<ProjectResponseDTO>> getProjects(
            @Parameter(
                    description = "Filter projects by name (partial match)",
                    example = "Task"
            )
            @RequestParam(required = false)
            String name,

            @Parameter(
                    description = "Filter projects by status",
                    schema = @Schema(allowableValues = {"ACTIVE", "COMPLETED"})
            )
            @RequestParam(required = false)
            ProjectStatus status,

            @Parameter(
                    description = "Page number (0-based)",
                    example = "0"
            )
            @RequestParam(defaultValue = "0")
            int page,

            @Parameter(
                    description = "Number of items per page",
                    example = "10",
                    schema = @Schema(
                            minimum = "1",
                            maximum = "100"
                    )
            )
            @RequestParam(defaultValue = "10")
            int size,

            @Parameter(
                    description = "Field to sort by",
                    example = "createdAt"
            )
            @RequestParam(defaultValue = "createdAt")
            String sortBy,

            @Parameter(
                    description = "Sort direction",
                    example = "DESC",
                    schema = @Schema(
                            allowableValues = {"ASC", "DESC"}
                    )
            )
            @RequestParam(defaultValue = "DESC")
            String direction
    );
}
