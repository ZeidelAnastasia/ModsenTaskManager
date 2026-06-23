package com.example.taskManager.controller;

import com.example.taskManager.dto.TaskFilterDTO;
import com.example.taskManager.dto.TaskRequestDTO;
import com.example.taskManager.dto.TaskResponseDTO;
import com.example.taskManager.entity.enums.TaskPriority;
import com.example.taskManager.entity.enums.TaskStatus;
import com.example.taskManager.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @PostMapping("/project/{projectId}")
    public TaskResponseDTO create(
            @PathVariable String projectId,
            @RequestBody @Valid TaskRequestDTO dto
    ) {

        return taskService.create(projectId, dto);
    }

    @PutMapping("/{taskId}")
    public TaskResponseDTO update(
            @PathVariable String taskId,
            @RequestBody @Valid TaskRequestDTO dto
    ) {

        return taskService.update(taskId, dto);
    }

    @DeleteMapping("/{taskId}")
    public void delete(
            @PathVariable String taskId
    ) {

        taskService.delete(taskId);
    }

    @GetMapping("/{taskId}")
    public TaskResponseDTO getById(
            @PathVariable String taskId
    ) {

        return taskService.getById(taskId);
    }

    @PatchMapping("/{taskId}/status")
    public TaskResponseDTO changeStatus(
            @PathVariable String taskId,
            @RequestParam TaskStatus status
    ) {

        return taskService.changeStatus(taskId, status);
    }

    @GetMapping
    public Page<TaskResponseDTO> getTasks(

            @RequestParam(required = false)
            String projectId,

            @RequestParam(required = false)
            TaskStatus status,

            @RequestParam(required = false)
            LocalDate dueDateFrom,

            @RequestParam(required = false)
            LocalDate dueDateTo,

            @RequestParam(required = false)
            String title,

            @RequestParam(required = false)
            List<String> tagsName,

            @RequestParam(required = false)
            TaskPriority priority,

            @RequestParam(defaultValue = "createdAt")
            String sortBy,

            @RequestParam(defaultValue = "DESC")
            String direction,

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "10")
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

    @GetMapping("/{taskId}/weight")
    public Integer calculateWeight(
            @PathVariable String taskId
    ) {

        return taskService.calculateWeight(taskId);
    }
}
