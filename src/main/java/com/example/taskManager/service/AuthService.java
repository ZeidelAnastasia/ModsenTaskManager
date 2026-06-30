package com.example.taskManager.service;

import com.example.taskManager.dto.AuthRequestDTO;
import com.example.taskManager.dto.AuthResponseDTO;
import com.example.taskManager.entity.User;
import com.example.taskManager.common.exception.InvalidCredentialsException;
import com.example.taskManager.common.exception.UserAlreadyExistsException;
import com.example.taskManager.repository.UserRepository;
import com.example.taskManager.common.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Transactional
    public AuthResponseDTO register(AuthRequestDTO dto) {

        if(userRepository.existsByEmail(dto.email()))
            throw new UserAlreadyExistsException("Email already exists");

        User user = User.builder()
                .email(dto.email())
                .passwordHash(passwordEncoder.encode(dto.password()))
                .createdAt(LocalDateTime.now())
                .build();

        userRepository.save(user);

        String token = jwtService.generateToken(user.getId());;

        return new AuthResponseDTO(token);
    }

    @Transactional
    public AuthResponseDTO login(AuthRequestDTO dto) {

        User user = userRepository.findByEmail(dto.email())
                .orElseThrow(() -> new InvalidCredentialsException("Invalid email"));

        boolean matches = passwordEncoder.matches(
                dto.password(),
                user.getPasswordHash()
        );

        if(!matches) throw new InvalidCredentialsException("Invalid password");

        String token = jwtService.generateToken(user.getId());

        return new AuthResponseDTO(token);
    }
}
