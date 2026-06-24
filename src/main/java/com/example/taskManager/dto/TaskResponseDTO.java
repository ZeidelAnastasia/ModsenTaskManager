package com.example.taskManager.dto;

import com.example.taskManager.entity.Tag;
import com.example.taskManager.entity.User;
import com.example.taskManager.entity.enums.TaskPriority;
import com.example.taskManager.entity.enums.TaskStatus;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "Task response")
public record TaskResponseDTO(

        @Schema(
                description = "Unique task identifier",
                example = "684bc123a7b4c8d2f8f2e5a1"
        )
        String id,

        @Schema(
                description = "ID of the project this task belongs to",
                example = "684bc123a7b4c8d2f8f2e5a1"
        )
        String projectId,

        @Schema(
                description = "Task title",
                example = "Create class"
        )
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
        TaskStatus status,

        @Schema(
                description = "Task due date",
                example = "2026-03-31",
                format = "date"
        )
        LocalDate dueDate,

        @Schema(
                description = "Task creation timestamp",
                example = "2026-01-01T10:30:00",
                format = "date-time"
        )
        LocalDateTime createdAt,

        @Schema(
                description = "List of tags associated with the task",
                implementation = Tag.class
        )
        List<Tag> tags,

        @Schema(
                description = "Task priority level",
                allowableValues = {"LOW", "MEDIUM", "HIGH"}
        )
        TaskPriority priority,

        @Schema(
                description = "User assigned to the task",
                implementation = User.class
        )
        User assignee
) {
}
