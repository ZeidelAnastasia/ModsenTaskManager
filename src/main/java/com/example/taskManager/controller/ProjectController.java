package com.example.taskManager.controller;

import com.example.taskManager.controller.api.ProjectApi;
import com.example.taskManager.dto.ProjectRequestDTO;
import com.example.taskManager.dto.ProjectResponseDTO;
import com.example.taskManager.entity.enums.ProjectStatus;
import com.example.taskManager.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class ProjectController implements ProjectApi {

    private final ProjectService projectService;

    @Override
    public ResponseEntity<ProjectResponseDTO> create(ProjectRequestDTO dto) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(projectService.create(dto));
    }

    @Override
    public ResponseEntity<ProjectResponseDTO> update(
            String id,
            ProjectRequestDTO dto
    ) {

        return ResponseEntity.ok(
                projectService.update(id, dto)
        );
    }

    @Override
    public ResponseEntity<Void> delete(String id) {

        projectService.delete(id);

        return ResponseEntity.noContent().build();
    }

    @Override
    public ResponseEntity<ProjectResponseDTO> getById(String id) {

        return ResponseEntity.ok(
                projectService.getById(id)
        );
    }

    @Override
    public ResponseEntity<Page<ProjectResponseDTO>> getProjects(
            String name,
            ProjectStatus status,
            int page,
            int size,
            String sortBy,
            String direction
    ) {

        return ResponseEntity.ok(
                projectService.getProject(
                        name,
                        status,
                        page,
                        size,
                        sortBy,
                        direction
                )
        );
    }
}