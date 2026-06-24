package com.example.taskManager.controller;

import com.example.taskManager.controller.api.TaskApi;
import com.example.taskManager.dto.TaskFilterDTO;
import com.example.taskManager.dto.TaskRequestDTO;
import com.example.taskManager.dto.TaskResponseDTO;
import com.example.taskManager.entity.enums.TaskPriority;
import com.example.taskManager.entity.enums.TaskStatus;
import com.example.taskManager.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class TaskController implements TaskApi {

    private final TaskService taskService;

    @Override
    public TaskResponseDTO create(String projectId, TaskRequestDTO dto) {
        return taskService.create(projectId, dto);
    }

    @Override
    public TaskResponseDTO update(String taskId, TaskRequestDTO dto) {
        return taskService.update(taskId, dto);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Override
    public void delete(String taskId) {
        taskService.delete(taskId);
    }

    @Override
    public TaskResponseDTO getById(String taskId) {
        return taskService.getById(taskId);
    }

    @Override
    public TaskResponseDTO changeStatus(String taskId, TaskStatus status) {
        return taskService.changeStatus(taskId, status);
    }

    @Override
    public Page<TaskResponseDTO> getTasks(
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
        TaskFilterDTO filter = new TaskFilterDTO(
                projectId,
                status,
                dueDateFrom,
                dueDateTo,
                title,
                tagsName,
                priority,
                sortBy,
                direction,
                page,
                size
        );
        return taskService.getTasks(filter);
    }

    @Override
    public Integer calculateWeight(String taskId) {
        return taskService.calculateWeight(taskId);
    }
}