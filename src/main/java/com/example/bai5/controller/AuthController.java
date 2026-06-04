package com.example.bai5.controller;

import com.example.bai5.model.dto.request.LoginRequest;
import com.example.bai5.model.dto.request.RegisterRequest;
import com.example.bai5.model.dto.response.ApiDataResponse;
import com.example.bai5.model.entity.User;
import com.example.bai5.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<ApiDataResponse<User>> register(@RequestBody RegisterRequest request) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Register Successfully",
                authService.register(request),
                HttpStatus.CREATED
        ), HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<ApiDataResponse<String>> login(@RequestBody LoginRequest loginRequest) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Login Successfully",
                authService.login(loginRequest),
                HttpStatus.OK
        ), HttpStatus.OK);
    }
}
