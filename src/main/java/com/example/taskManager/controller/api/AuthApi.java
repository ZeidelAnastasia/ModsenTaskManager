package com.example.taskManager.controller.api;

import com.example.taskManager.common.annotation.CommonErrorResponses;
import com.example.taskManager.common.annotation.SuccessResponse;
import com.example.taskManager.common.annotation.UnauthorizedResponse;
import com.example.taskManager.dto.AuthRequestDTO;
import com.example.taskManager.dto.AuthResponseDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Tag(
        name = "Authentication",
        description = "Endpoints for user authentication"
)
@CommonErrorResponses
@RequestMapping("/auth")
public interface AuthApi {

    @Operation(
            summary = "Register a new user",
            description = "Registers a new user with the provided credentials.")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "409",
                    description = "Conflict - username or email already exists",
                    content = @Content
            )
    })
    @SuccessResponse
    @PostMapping("/register")
    ResponseEntity<AuthResponseDTO> register(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "User registration credentials",
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = AuthRequestDTO.class)
                    )
            )
            @org.springframework.web.bind.annotation.RequestBody
            @Valid
            AuthRequestDTO dto
    );

    @Operation(
            summary = "Login user",
            description = "Authenticates a user with username/email and password.")
    @SuccessResponse
    @UnauthorizedResponse
    @PostMapping("/login")
    ResponseEntity<AuthResponseDTO> login(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "User login credentials",
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = AuthRequestDTO.class)
                    )
            )
            @org.springframework.web.bind.annotation.RequestBody
            @Valid
            AuthRequestDTO dto
    );
}