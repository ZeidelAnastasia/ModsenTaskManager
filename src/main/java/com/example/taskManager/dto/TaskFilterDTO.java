package com.example.taskManager.dto;

import com.example.taskManager.entity.enums.TaskPriority;
import com.example.taskManager.entity.enums.TaskStatus;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;
import java.util.List;

@Schema(description = "Filter parameters for task search")
public record TaskFilterDTO(

        @Schema(
                description = "ID of the project this task belongs to",
                example = "684bc123a7b4c8d2f8f2e5a1"
        )
        String projectId,

        @Schema(
                description = "Current task status",
                allowableValues = {"TO_DO", "IN_PROGRESS", "DONE"}
        )
        TaskStatus status,

        @Schema(
                description = "Filter by due date from (inclusive)",
                example = "2026-01-01",
                format = "date"
        )
        LocalDate dueDateFrom,

        @Schema(
                description = "Filter by due date to (inclusive)",
                example = "2026-03-31",
                format = "date"
        )
        LocalDate dueDateTo,

        @Schema(
                description = "Filter by title (partial match, case-insensitive)",
                example = "authentication"
        )
        String title,

        @Schema(
                description = "Filter by tag names (list of tags)",
                example = "backend",
                type = "array"
        )
        List<String> tagsName,

        @Schema(
                description = "Task priority level",
                allowableValues = {"LOW", "MEDIUM", "HIGH"}
        )
        TaskPriority priority,

        @Schema(
                description = "Field to sort by",
                example = "createdAt",
                allowableValues = {"createdAt", "dueDate", "title", "priority", "status"},
                defaultValue = "createdAt"
        )
        String sortBy,

        @Schema(
                description = "Sort direction",
                example = "DESC",
                allowableValues = {"ASC", "DESC"},
                defaultValue = "DESC"
        )
        String direction,

        @Schema(
                description = "Page number (0-based)",
                example = "0",
                minimum = "0",
                defaultValue = "0"
        )
        int page,

        @Schema(
                description = "Number of items per page",
                example = "10",
                minimum = "1",
                maximum = "100",
                defaultValue = "10"
        )
        int size
) {
}
