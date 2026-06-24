package com.example.taskManager.event;

public record TaskDeletedEvent(
        String taskId,
        String taskTitle
) {
}
