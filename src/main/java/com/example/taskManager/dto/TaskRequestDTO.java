package com.example.taskManager.dto;

import com.example.taskManager.entity.Tag;
import com.example.taskManager.entity.User;
import com.example.taskManager.entity.enums.TaskPriority;
import com.example.taskManager.entity.enums.TaskStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "Task request")
public record TaskRequestDTO(

        @Schema(
                description = "Task title",
                example = "Create class"
        )
        @NotBlank
        String title,

        @Schema(
                description = "Detailed task description",
                example = "Add JWT authentication to the Spring Boot application with role-based access control"
        )
        String description,

        @Schema(
                description = "Current task status",
                allowableValues = {"TO_DO", "IN_PROGRESS", "DONE"}
        )
        @NotNull
        TaskStatus status,

        @Schema(
                description = "Task due date (must be in the future)",
                example = "2026-03-31",
                format = "date"
        )
        @NotNull
        @Future
        LocalDate dueDate,

        @Schema(
                description = "List of tags associated with the task",
                implementation = Tag.class
        )
        List<Tag> tags,

        @Schema(
                description = "Task priority level",
                allowableValues = {"LOW", "MEDIUM", "HIGH"}
        )
        @NotNull
        TaskPriority priority,

        @Schema(
                description = "User assigned to the task",
                implementation = User.class
        )
        User assignee
) {
}
