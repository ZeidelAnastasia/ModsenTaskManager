package com.example.taskManager.service;

import com.example.taskManager.dto.TaskFilterDTO;
import com.example.taskManager.dto.TaskRequestDTO;
import com.example.taskManager.dto.TaskResponseDTO;
import com.example.taskManager.entity.Project;
import com.example.taskManager.entity.Tag;
import com.example.taskManager.entity.Task;
import com.example.taskManager.entity.enums.TaskStatus;
import com.example.taskManager.service.event.TaskCreatedEvent;
import com.example.taskManager.service.event.TaskDeletedEvent;
import com.example.taskManager.service.event.TaskStatusChangedEvent;
import com.example.taskManager.common.exception.AccessDeniedException;
import com.example.taskManager.common.exception.ResourceNotFoundException;
import com.example.taskManager.mapper.TaskMapper;
import com.example.taskManager.query.TaskQueryBuilder;
import com.example.taskManager.repository.ProjectRepository;
import com.example.taskManager.repository.TagRepository;
import com.example.taskManager.repository.TaskRepository;
import com.example.taskManager.common.security.SecurityUtils;
import com.example.taskManager.service.taskWeight.TaskWeightCalculator;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Service;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final ProjectRepository projectRepository;
    private final TagRepository tagRepository;
    private final TaskMapper taskMapper;
    private final PermissionService permissionService;
    private final MongoTemplate mongoTemplate;
    private final TaskWeightCalculator taskWeightCalculator;
    private final ApplicationEventPublisher eventPublisher;
    private final SecurityUtils securityUtils;

    @Transactional
    public TaskResponseDTO create(String projectId, TaskRequestDTO dto) {

        Project project = getProject(projectId);

        permissionService.validateOwner(project);

        Task task = taskMapper.toEntity(dto);

        task.setProjectId(projectId);
        task.setCreatedAt(LocalDateTime.now());

        taskRepository.save(task);

        eventPublisher.publishEvent(new TaskCreatedEvent(task));

        return taskMapper.toDto(task);
    }

    @Transactional
    public TaskResponseDTO update(String taskId, TaskRequestDTO dto) {

        Task task = getTask(taskId);

        Project project = getProject(task.getProjectId());

        permissionService.validateOwner(project);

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

    @Transactional
    public void delete(String taskId) {

        Task task = getTask(taskId);

        Project project = getProject(task.getProjectId());

        permissionService.validateOwner(project);

        eventPublisher.publishEvent(new TaskDeletedEvent(
                taskId,
                task.getTitle()
        ));

        taskRepository.delete(task);
    }

    @Transactional(readOnly = true)
    public TaskResponseDTO getById(String taskId) {

        return taskMapper.toDto(getTask(taskId));
    }

    @Transactional
    public TaskResponseDTO changeStatus(String taskId, TaskStatus status) {

        Task task = getTask(taskId);

        if (!permissionService.isOwner(task) && !permissionService.isAssignee(task))
            throw new AccessDeniedException("You cannot change task status");

        task.setStatus(status);

        taskRepository.save(task);

        eventPublisher.publishEvent(new TaskStatusChangedEvent(
                taskId,
                status,
                securityUtils.getCurrentUserId().toString()
        ));

        return taskMapper.toDto(task);
    }

    @Transactional(readOnly = true)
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


}
