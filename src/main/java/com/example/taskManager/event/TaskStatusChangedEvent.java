package com.example.taskManager.event;

import com.example.taskManager.entity.enums.TaskStatus;

public record TaskStatusChangedEvent(
        String taskId,
        TaskStatus status,
        String userId
) {
}
