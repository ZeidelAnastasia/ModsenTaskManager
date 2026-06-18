package com.example.taskManager.dto;

import com.example.taskManager.entity.User;
import com.example.taskManager.entity.enums.ProjectStatus;

import java.time.LocalDateTime;

public record ProjectResponseDTO(
        String id,
        String name,
        User ownerId,
        ProjectStatus status,
        LocalDateTime createdAt
) {
}
