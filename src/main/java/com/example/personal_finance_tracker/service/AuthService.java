package com.example.personal_finance_tracker.service;

import com.example.personal_finance_tracker.dto.request.LoginRequest;
import com.example.personal_finance_tracker.dto.request.RegisterRequest;
import com.example.personal_finance_tracker.dto.response.AuthResponse;
import com.example.personal_finance_tracker.entity.User;
import com.example.personal_finance_tracker.exception.ConflictException;
import com.example.personal_finance_tracker.exception.NotFoundException;
import com.example.personal_finance_tracker.repository.UserRepository;
import com.example.personal_finance_tracker.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthResponse register(RegisterRequest request) {
        // 1. Проверяем что username и email свободны
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new ConflictException("Username already taken");
        }
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new ConflictException("Email already registered");
        }

        // 2. Создаём юзера с хэшированным паролем
        User user = User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .build();

        userRepository.save(user);

        // 3. Генерируем токен
        String token = jwtService.generateToken(user.getUsername());

        return AuthResponse.builder()
                .accessToken(token)
                .username(user.getUsername())
                .email(user.getEmail())
                .build();
    }

    public AuthResponse login(LoginRequest request) {
        // 1. Проверяем username и password
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        // 2. Загружаем юзера
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new NotFoundException("User not found"));

        // 3. Генерируем токен
        String token = jwtService.generateToken(user.getUsername());

        return AuthResponse.builder()
                .accessToken(token)
                .username(user.getUsername())
                .email(user.getEmail())
                .build();
    }
}