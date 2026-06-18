package com.example.taskManager.mapper;

import com.example.taskManager.dto.UserResponseDTO;
import com.example.taskManager.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserResponseDTO toDto(User user);
}
