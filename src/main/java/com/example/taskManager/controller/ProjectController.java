package com.example.taskManager.controller;

import com.example.taskManager.dto.ProjectRequestDTO;
import com.example.taskManager.dto.ProjectResponseDTO;
import com.example.taskManager.entity.enums.ProjectStatus;
import com.example.taskManager.service.ProjectService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/projects")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService projectService;

    @PostMapping
    public ProjectResponseDTO create(
            @RequestBody
            @Valid
            ProjectRequestDTO dto
    ) {
        return projectService.create(dto);
    }

    @PutMapping("/{id}")
    public ProjectResponseDTO update(
            @PathVariable String id,
            @RequestBody @Valid ProjectRequestDTO dto
    ) {

        return projectService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(
            @PathVariable String id
    ) {

        projectService.delete(id);
    }

    @GetMapping("/{id}")
    public ProjectResponseDTO getById(
            @PathVariable String id
    ) {

        return projectService.getById(id);
    }

    @GetMapping
    public Page<ProjectResponseDTO> getProjects(

            @RequestParam(required = false)
            String name,

            @RequestParam(required = false)
            ProjectStatus status,

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "10")
            int size,

            @RequestParam(defaultValue = "createdAt")
            String sortBy,

            @RequestParam(defaultValue = "DESC")
            String direction
    ) {

        return projectService.getProject(
                name,
                status,
                page,
                size,
                sortBy,
                direction
        );
    }
}
