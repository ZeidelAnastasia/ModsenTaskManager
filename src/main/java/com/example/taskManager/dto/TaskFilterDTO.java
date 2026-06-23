package com.example.taskManager.dto;

import com.example.taskManager.entity.enums.TaskPriority;
import com.example.taskManager.entity.enums.TaskStatus;

import java.time.LocalDate;
import java.util.List;

public record TaskFilterDTO(
        String projectId,
        TaskStatus status,
        LocalDate dueDateFrom,
        LocalDate dueDateTo,
        String title,
        List<String> tagsName,
        TaskPriority priority,
        String sortBy,
        String direction,
        int page,
        int size
) {
}
