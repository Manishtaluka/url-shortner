package com.linkvault.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.linkvault.dto.SignUpRequest;
import com.linkvault.dto.UserResponse;
import com.linkvault.service.UserService;

import com.linkvault.dto.LoginRequest;
import com.linkvault.dto.LoginResponse;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }
    @PostMapping("/signin")
public ResponseEntity<LoginResponse> signin(
        @RequestBody LoginRequest request) {

    LoginResponse response = userService.login(request);

    return ResponseEntity.ok(response);
}

    @PostMapping("/signup")
    public ResponseEntity<UserResponse> signup(
            @RequestBody SignUpRequest request) {

        UserResponse response = userService.createUser(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
}