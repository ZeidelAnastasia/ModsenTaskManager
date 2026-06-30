package com.example.taskManager.controller.api;

import com.example.taskManager.common.annotation.CommonErrorResponses;
import com.example.taskManager.common.annotation.SuccessResponse;
import com.example.taskManager.common.annotation.UnauthorizedResponse;
import com.example.taskManager.dto.TaskFilterDTO;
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
import org.springframework.http.ResponseEntity;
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
    ResponseEntity<TaskResponseDTO> create(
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
    ResponseEntity<TaskResponseDTO> update(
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
    ResponseEntity<Void> delete(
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
    ResponseEntity<TaskResponseDTO> getById(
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
    ResponseEntity<TaskResponseDTO> changeStatus(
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
            description = "Retrieves a paginated list of tasks with multiple filter options."
    )
    @SuccessResponse
    @GetMapping
    ResponseEntity<Page<TaskResponseDTO>> getTasks(

            @Parameter(description = "Task filter parameters")
            @ModelAttribute
            TaskFilterDTO filter
    );

    @Operation(
            summary = "Calculate task weight",
            description = "Calculates the weight/importance score of a task based on multiple factors")
    @SuccessResponse
    @GetMapping("/{taskId}/weight")
    ResponseEntity<Integer> calculateWeight(
            @Parameter(
                    description = "Task ID to calculate weight for",
                    example = "684bc123a7b4c8d2f8f2e5a1",
                    required = true
            )
            @PathVariable String taskId
    );
}