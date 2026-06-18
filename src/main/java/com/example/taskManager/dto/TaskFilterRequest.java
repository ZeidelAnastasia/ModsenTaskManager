package com.example.taskManager.dto;

import com.example.taskManager.entity.enums.TaskPriority;
import com.example.taskManager.entity.enums.TaskStatus;

import java.time.LocalDateTime;
import java.util.List;

public record TaskFilterRequest(
        TaskStatus status,
        String projectId,
        LocalDateTime dueDateFrom,
        LocalDateTime dueDateTo,
        String title,
        List<String> tags,
        TaskPriority priority
) {
}
