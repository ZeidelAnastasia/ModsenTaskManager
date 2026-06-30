package com.example.taskManager.service.event;

import com.example.taskManager.entity.Task;

public record TaskCreatedEvent(
        Task task
) {
}
