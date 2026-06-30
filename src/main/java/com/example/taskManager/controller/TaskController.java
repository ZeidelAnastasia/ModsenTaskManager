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
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class TaskController implements TaskApi {

    private final TaskService taskService;

    @Override
    public ResponseEntity<TaskResponseDTO> create(
            String projectId,
            TaskRequestDTO dto
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(taskService.create(projectId, dto));
    }

    @Override
    public ResponseEntity<TaskResponseDTO> update(
            String taskId,
            TaskRequestDTO dto
    ) {
        return ResponseEntity.ok(taskService.update(taskId, dto));
    }

    @Override
    public ResponseEntity<Void> delete(String taskId) {

        taskService.delete(taskId);

        return ResponseEntity.noContent().build();
    }

    @Override
    public ResponseEntity<TaskResponseDTO> getById(String taskId) {
        return ResponseEntity.ok(taskService.getById(taskId));
    }

    @Override
    public ResponseEntity<TaskResponseDTO> changeStatus(
            String taskId,
            TaskStatus status
    ) {
        return ResponseEntity.ok(
                taskService.changeStatus(taskId, status)
        );
    }

    @Override
    public ResponseEntity<Page<TaskResponseDTO>> getTasks(
            @ModelAttribute TaskFilterDTO filter
    ) {
        return ResponseEntity.ok(taskService.getTasks(filter));
    }

    @Override
    public ResponseEntity<Integer> calculateWeight(String taskId) {
        return ResponseEntity.ok(taskService.calculateWeight(taskId));
    }
}