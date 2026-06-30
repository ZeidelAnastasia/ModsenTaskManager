package com.example.taskManager.controller;

import com.example.taskManager.controller.api.AuthApi;
import com.example.taskManager.dto.AuthRequestDTO;
import com.example.taskManager.dto.AuthResponseDTO;
import com.example.taskManager.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class AuthController implements AuthApi {

    private final AuthService authService;

    @Override
    public ResponseEntity<AuthResponseDTO> register(AuthRequestDTO dto) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(authService.register(dto));
    }

    @Override
    public ResponseEntity<AuthResponseDTO> login(AuthRequestDTO dto) {

        return ResponseEntity.ok(
                authService.login(dto)
        );
    }
}