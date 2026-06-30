package com.example.taskManager.service;

import com.example.taskManager.dto.ProjectRequestDTO;
import com.example.taskManager.dto.ProjectResponseDTO;
import com.example.taskManager.entity.Project;
import com.example.taskManager.entity.User;
import com.example.taskManager.entity.enums.ProjectStatus;
import com.example.taskManager.common.exception.AccessDeniedException;
import com.example.taskManager.common.exception.ResourceNotFoundException;
import com.example.taskManager.mapper.ProjectMapper;
import com.example.taskManager.query.ProjectQueryBuilder;
import com.example.taskManager.repository.ProjectRepository;
import com.example.taskManager.repository.TaskRepository;
import com.example.taskManager.repository.UserRepository;
import com.example.taskManager.common.security.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Service;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final TaskRepository taskRepository;
    private final ProjectMapper projectMapper;
    private final SecurityUtils securityUtils;
    private final MongoTemplate mongoTemplate;
    private final UserRepository userRepository;

    @Transactional
    public ProjectResponseDTO create(ProjectRequestDTO dto) {

        Project project = projectMapper.toEntity(dto);

        UUID userId = securityUtils.getCurrentUserId();

        User owner = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        project.setOwner(owner);
        project.setCreatedAt(LocalDateTime.now());

        projectRepository.save(project);

        return projectMapper.toDto(project);
    }

    @Transactional(readOnly = true)
    public ProjectResponseDTO getById(String id) {

        Project project = findProject(id);

        return projectMapper.toDto(project);
    }

    @Transactional
    public ProjectResponseDTO update(String id, ProjectRequestDTO dto) {

        Project project = findProject(id);

        validateOwner(project);

        project.setName(dto.name());
        project.setStatus(dto.status());

        projectRepository.save(project);

        return projectMapper.toDto(project);
    }

    @Transactional
    public void delete(String id) {

        Project project = findProject(id);

        validateOwner(project);

        taskRepository.deleteByProjectId(id);

        projectRepository.delete(project);
    }

    public Page<ProjectResponseDTO> getProject(
            String name,
            ProjectStatus status,
            int page,
            int size,
            String sortBy,
            String direction
    ) {

        Query filterQuery = ProjectQueryBuilder.buildProjectFilterQuery(name, status);
        long total = mongoTemplate.count(filterQuery, Project.class);

        Query query = ProjectQueryBuilder.buildProjectQueryWithPagination(
                name, status, sortBy, direction, page, size
        );

        List<Project> projects = mongoTemplate.find(query, Project.class);

        List<ProjectResponseDTO> content = projects.stream()
                .map(projectMapper::toDto)
                .toList();

        return new PageImpl<>(
                content,
                PageRequest.of(page, size),
                total
        );
    }

    @Transactional(readOnly = true)
    private Project findProject(String id) {

        return projectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found"));
    }

    private void validateOwner(Project project) {

        if (!project.getOwner()
                .getId()
                .equals(securityUtils.getCurrentUserId())) {

            throw new AccessDeniedException("You are not owner of this project");
        }
    }
}
