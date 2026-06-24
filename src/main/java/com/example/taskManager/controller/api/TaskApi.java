package com.example.taskManager.controller.api;

import com.example.taskManager.annotation.CommonErrorResponses;
import com.example.taskManager.annotation.SuccessResponse;
import com.example.taskManager.annotation.UnauthorizedResponse;
import com.example.taskManager.dto.TaskRequestDTO;
import com.example.taskManager.dto.TaskResponseDTO;
import com.example.taskManager.entity.enums.TaskPriority;
import com.example.taskManager.entity.enums.TaskStatus;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Tag(
        name = "Tasks",
        description = "Endpoints for managing tasks"
)
@SecurityRequirement(name = "Bearer Authentication")
@CommonErrorResponses
@UnauthorizedResponse
@RequestMapping("/tasks")
public interface TaskApi {

    @Operation(
            summary = "Create a new task",
            description = "Creates a new task under the specified project. Returns the created task."
    )
    @SuccessResponse
    @PostMapping("/project/{projectId}")
    TaskResponseDTO create(
            @Parameter(
                    description = "Project ID to associate the task with",
                    example = "684bc123a7b4c8d2f8f2e5a1",
                    required = true
            )
            @PathVariable String projectId,

            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Task data to create",
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = TaskRequestDTO.class)
                    )
            )
            @org.springframework.web.bind.annotation.RequestBody
            @Valid
            TaskRequestDTO dto
    );

    @Operation(
            summary = "Update an existing task",
            description = "Updates a task by its ID with the provided data. Returns the updated task."
    )
    @SuccessResponse
    @PutMapping("/{taskId}")
    TaskResponseDTO update(
            @Parameter(
                    description = "Task ID to update",
                    example = "684bc123a7b4c8d2f8f2e5a1",
                    required = true
            )
            @PathVariable String taskId,

            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Updated task data",
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = TaskRequestDTO.class)
                    )
            )
            @org.springframework.web.bind.annotation.RequestBody
            @Valid
            TaskRequestDTO dto
    );

    @Operation(
            summary = "Delete a task",
            description = "Deletes a task by its ID. This operation cannot be undone."
    )
    @ApiResponse(
            responseCode = "204",
            description = "Task deleted successfully",
            content = @Content
    )
    @DeleteMapping("/{taskId}")
    void delete(
            @Parameter(
                    description = "Task ID to delete",
                    example = "684bc123a7b4c8d2f8f2e5a1",
                    required = true
            )
            @PathVariable String taskId
    );

    @Operation(
            summary = "Get task by ID",
            description = "Retrieves detailed information about a specific task by its ID."
    )
    @SuccessResponse
    @GetMapping("/{taskId}")
    TaskResponseDTO getById(
            @Parameter(
                    description = "Task ID to retrieve",
                    example = "684bc123a7b4c8d2f8f2e5a1",
                    required = true
            )
            @PathVariable String taskId
    );

    @Operation(
            summary = "Change task status",
            description = "Updates the status of a specific task. Returns the updated task."
    )
    @SuccessResponse
    @PatchMapping("/{taskId}/status")
    TaskResponseDTO changeStatus(
            @Parameter(
                    description = "Task ID to update status for",
                    example = "684bc123a7b4c8d2f8f2e5a1",
                    required = true
            )
            @PathVariable String taskId,

            @Parameter(
                    description = "New task status",
                    required = true,
                    schema = @Schema(
                            allowableValues = {"TO_DO", "IN_PROGRESS", "DONE"}
                    )
            )
            @RequestParam TaskStatus status
    );

    @Operation(
            summary = "Get paginated list of tasks",
            description = "Retrieves a paginated list of tasks with multiple filter options.")
    @SuccessResponse
    @GetMapping
    Page<TaskResponseDTO> getTasks(
            @Parameter(
                    description = "Filter by project ID",
                    example = "684bc123a7b4c8d2f8f2e5a1"
            )
            @RequestParam(required = false)
            String projectId,

            @Parameter(
                    description = "Filter by task status",
                    schema = @Schema(
                            allowableValues = {"TO_DO", "IN_PROGRESS", "DONE"}
                    )
            )
            @RequestParam(required = false)
            TaskStatus status,

            @Parameter(
                    description = "Filter by due date from (inclusive)",
                    example = "2026-01-01",
                    schema = @Schema(format = "date")
            )
            @RequestParam(required = false)
            LocalDate dueDateFrom,

            @Parameter(
                    description = "Filter by due date to (inclusive)",
                    example = "2026-03-31",
                    schema = @Schema(format = "date")
            )
            @RequestParam(required = false)
            LocalDate dueDateTo,

            @Parameter(
                    description = "Filter by title (partial match, case-insensitive)",
                    example = "Implement authentication"
            )
            @RequestParam(required = false)
            String title,

            @Parameter(
                    description = "Filter by tags (list of tag names)",
                    example = "backend",
                    schema = @Schema(type = "array")
            )
            @RequestParam(required = false)
            List<String> tagsName,

            @Parameter(
                    description = "Filter by task priority",
                    schema = @Schema(
                            allowableValues = {"LOW", "MEDIUM", "HIGH"}
                    )
            )
            @RequestParam(required = false)
            TaskPriority priority,

            @Parameter(
                    description = "Field to sort by",
                    example = "createdAt",
                    schema = @Schema(
                            allowableValues = {"createdAt", "dueDate", "title", "priority", "status"}
                    )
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
            String direction,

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
            int size
    );

    @Operation(
            summary = "Calculate task weight",
            description = "Calculates the weight/importance score of a task based on multiple factors")
    @SuccessResponse
    @GetMapping("/{taskId}/weight")
    Integer calculateWeight(
            @Parameter(
                    description = "Task ID to calculate weight for",
                    example = "684bc123a7b4c8d2f8f2e5a1",
                    required = true
            )
            @PathVariable String taskId
    );
}