package com.example.taskManager.controller;

import com.example.taskManager.controller.api.AuthApi;
import com.example.taskManager.dto.AuthRequestDTO;
import com.example.taskManager.dto.AuthResponseDTO;
import com.example.taskManager.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class AuthController implements AuthApi {

    private final AuthService authService;

    @Override
    public AuthResponseDTO register(AuthRequestDTO dto) {
        return authService.register(dto);
    }

    @Override
    public AuthResponseDTO login(AuthRequestDTO dto) {
        return authService.login(dto);
    }
}