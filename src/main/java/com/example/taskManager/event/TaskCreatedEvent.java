package com.example.taskManager.event;

import com.example.taskManager.entity.Task;

public record TaskCreatedEvent(
        Task task
) {
}
