package com.example.taskManager.mapper;

import com.example.taskManager.dto.ProjectRequestDTO;
import com.example.taskManager.dto.ProjectResponseDTO;
import com.example.taskManager.entity.Project;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProjectMapper {

    ProjectResponseDTO toDto(Project project);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "ownerId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    Project toEntity(ProjectRequestDTO dto);
}
