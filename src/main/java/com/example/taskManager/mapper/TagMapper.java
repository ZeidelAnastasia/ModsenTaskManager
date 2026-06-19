package com.example.taskManager.mapper;

import com.example.taskManager.dto.TagRequestDTO;
import com.example.taskManager.dto.TagResponseDTO;
import com.example.taskManager.entity.Tag;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TagMapper {

    TagResponseDTO toDto (Tag tag);

    @Mapping(target = "id", ignore = true)
    Tag toEntity (TagRequestDTO dto);
}
