package com.example.taskManager.dto;

import com.example.taskManager.entity.Tag;
import com.example.taskManager.entity.User;
import com.example.taskManager.entity.enums.TaskPriority;
import com.example.taskManager.entity.enums.TaskStatus;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public record TaskRequestDTO(

        @NotBlank
        String title,

        String description,

        @NotNull
        TaskStatus status,

        @NotNull
        @Future
        LocalDate dueDate,

        List<Tag> tags,

        @NotNull
        TaskPriority priority,

        User assignee
) {
}
