package com.example.taskManager.controller;

import com.example.taskManager.dto.AuthRequestDTO;
import com.example.taskManager.dto.AuthResponseDTO;
import com.example.taskManager.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public AuthResponseDTO register(@RequestBody @Valid AuthRequestDTO dto) {
        return authService.register(dto);
    }

    @PostMapping("/login")
    public AuthResponseDTO login(
            @RequestBody @Valid AuthRequestDTO dto
    ) {
        return authService.login(dto);
    }
}
