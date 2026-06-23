package com.example.taskManager.service;

import com.example.taskManager.dto.TaskFilterDTO;
import com.example.taskManager.dto.TaskRequestDTO;
import com.example.taskManager.dto.TaskResponseDTO;
import com.example.taskManager.entity.Project;
import com.example.taskManager.entity.Tag;
import com.example.taskManager.entity.Task;
import com.example.taskManager.entity.enums.TaskStatus;
import com.example.taskManager.exception.AccessDeniedException;
import com.example.taskManager.exception.ResourceNotFoundException;
import com.example.taskManager.mapper.TaskMapper;
import com.example.taskManager.query.TaskQueryBuilder;
import com.example.taskManager.repository.ProjectRepository;
import com.example.taskManager.repository.TagRepository;
import com.example.taskManager.repository.TaskRepository;
import com.example.taskManager.security.SecurityUtils;
import com.example.taskManager.taskWeight.TaskWeightCalculator;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Service;
import org.springframework.data.mongodb.core.query.Query;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final ProjectRepository projectRepository;
    private final TagRepository tagRepository;
    private final TaskMapper taskMapper;

    private final MongoTemplate mongoTemplate;

    private final SecurityUtils securityUtils;

    private final TaskWeightCalculator taskWeightCalculator;

    public TaskResponseDTO create(String projectId, TaskRequestDTO dto) {

        Project project = getProject(projectId);

        validateOwner(project);

        Task task = taskMapper.toEntity(dto);

        task.setProjectId(projectId);
        task.setCreatedAt(LocalDateTime.now());

        taskRepository.save(task);
        return taskMapper.toDto(task);
    }

    public TaskResponseDTO update(String taskId, TaskRequestDTO dto) {

        Task task = getTask(taskId);

        Project project = getProject(task.getProjectId());

        validateOwner(project);

        task.setTitle(dto.title());
        task.setDescription(dto.description());
        task.setStatus(dto.status());
        task.setDueDate(dto.dueDate());
        task.setTags(dto.tags());
        task.setPriority(dto.priority());
        task.setAssignee(dto.assignee());

        taskRepository.save(task);
        return taskMapper.toDto(task);
    }

    public void delete(String taskId) {

        Task task = getTask(taskId);

        Project project = getProject(task.getProjectId());

        validateOwner(project);

        taskRepository.delete(task);
    }

    public TaskResponseDTO getById(String taskId) {

        return taskMapper.toDto(getTask(taskId));
    }

    public TaskResponseDTO changeStatus(String taskId, TaskStatus status) {

        Task task = getTask(taskId);

        UUID currentUser = securityUtils.getCurrentUserId();

        boolean isOwner = getProject(task.getProjectId())
                .getOwner()
                .getId()
                .equals(currentUser);

        boolean isAssignee = task.getAssignee() != null &&
                task.getAssignee().getId().equals(currentUser);

        if (!isOwner && !isAssignee)
            throw new AccessDeniedException("You cannot change task status");

        task.setStatus(status);

        taskRepository.save(task);
        return taskMapper.toDto(task);
    }

    public Page<TaskResponseDTO> getTasks(TaskFilterDTO filter) {

        List<Tag> tags = tagRepository.findByNameIn(filter.tagsName());

        Query query = TaskQueryBuilder.build(filter, tags);

        Sort sort = TaskQueryBuilder.buildSort(
                filter.sortBy(),
                filter.direction()
        );

        query.with(sort);

        long total = mongoTemplate.count(query, Task.class);

        query.with(PageRequest.of(
                filter.page(),
                filter.size()
        ));

        List<TaskResponseDTO> content = mongoTemplate.find(query, Task.class)
                .stream()
                .map(taskMapper::toDto)
                .toList();

        return new PageImpl<>(
                content,
                PageRequest.of(filter.page(), filter.size()),
                total
        );
    }

    public int calculateWeight(
            String taskId
    ) {

        Task task = getTask(taskId);

        return taskWeightCalculator
                .calculate(task);
    }

    private Task getTask(
            String taskId
    ) {

        return taskRepository.findById(taskId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Task not found"
                        ));
    }

    private Project getProject(
            String projectId
    ) {

        return projectRepository.findById(projectId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Project not found"
                        ));
    }

    private void validateOwner(
            Project project
    ) {

        if (!project.getOwner()
                .getId()
                .equals(
                        securityUtils.getCurrentUserId()
                )) {

            throw new AccessDeniedException(
                    "You are not owner of this project"
            );
        }
    }
}
