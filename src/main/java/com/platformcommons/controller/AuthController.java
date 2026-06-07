package com.platformcommons.controller;

import com.platformcommons.dto.AuthDTO;
import com.platformcommons.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(name = "Authentication", description = "Admin login and Student validation")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/admin/login")
    @Operation(summary = "Admin login with username and password")
    public ResponseEntity<AuthDTO.AuthResponse> adminLogin(@Valid @RequestBody AuthDTO.AdminLoginRequest request) {
        return ResponseEntity.ok(authService.adminLogin(request));
    }

    @PostMapping("/student/login")
    @Operation(summary = "Student login with studentCode and dateOfBirth")
    public ResponseEntity<AuthDTO.AuthResponse> studentLogin(@Valid @RequestBody AuthDTO.StudentLoginRequest request) {
        return ResponseEntity.ok(authService.studentLogin(request));
    }
}