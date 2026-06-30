package com.example.taskManager.service.event;

import com.example.taskManager.entity.enums.TaskStatus;

public record TaskStatusChangedEvent(
        String taskId,
        TaskStatus status,
        String userId
) {
}
