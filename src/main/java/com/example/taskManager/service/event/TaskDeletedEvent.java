package com.example.taskManager.service.event;

public record TaskDeletedEvent(
        String taskId,
        String taskTitle
) {
}
