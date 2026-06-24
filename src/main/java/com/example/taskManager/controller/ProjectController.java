package com.example.taskManager.controller;

import com.example.taskManager.controller.api.ProjectApi;
import com.example.taskManager.dto.ProjectRequestDTO;
import com.example.taskManager.dto.ProjectResponseDTO;
import com.example.taskManager.entity.enums.ProjectStatus;
import com.example.taskManager.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class ProjectController implements ProjectApi {

    private final ProjectService projectService;

    @Override
    public ProjectResponseDTO create(ProjectRequestDTO dto) {
        return projectService.create(dto);
    }

    @Override
    public ProjectResponseDTO update(String id, ProjectRequestDTO dto) {
        return projectService.update(id, dto);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Override
    public void delete(String id) {
        projectService.delete(id);
    }

    @Override
    public ProjectResponseDTO getById(String id) {
        return projectService.getById(id);
    }

    @Override
    public Page<ProjectResponseDTO> getProjects(
            String name,
            ProjectStatus status,
            int page,
            int size,
            String sortBy,
            String direction
    ) {
        return projectService.getProject(name, status, page, size, sortBy, direction);
    }
}