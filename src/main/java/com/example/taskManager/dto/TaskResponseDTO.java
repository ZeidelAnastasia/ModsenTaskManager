package com.example.taskManager.dto;

import com.example.taskManager.entity.Tag;
import com.example.taskManager.entity.User;
import com.example.taskManager.entity.enums.TaskPriority;
import com.example.taskManager.entity.enums.TaskStatus;

import java.time.LocalDateTime;
import java.util.List;

public record TaskResponseDTO(
        String id,
        String projectId,
        String title,
        String description,
        TaskStatus status,
        LocalDateTime dueDate,
        LocalDateTime createdAt,
        List<Tag> tags,
        TaskPriority priority,
        User assigneeId
) {
}
