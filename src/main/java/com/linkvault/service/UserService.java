package com.linkvault.service;

import org.springframework.stereotype.Service;

import com.linkvault.dto.LoginRequest;
import com.linkvault.dto.LoginResponse;
import com.linkvault.dto.SignUpRequest;
import com.linkvault.dto.UserResponse;
import com.linkvault.entity.User;
import com.linkvault.repository.UserRepository;



@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public UserResponse createUser(SignUpRequest request) {

        User user = new User(
                request.getUsername(),
                request.getEmail(),
                request.getPassword()
        );

        User saved = repository.save(user);

        return new UserResponse(
                saved.getId(),
                saved.getUsername(),
                saved.getEmail()
        );
    }
    public LoginResponse login(LoginRequest request) {

    User user = repository.findByEmail(request.getEmail())
            .orElseThrow(() ->
                    new RuntimeException("User not found"));

    if (!user.getPassword().equals(request.getPassword())) {
        throw new RuntimeException("Invalid password");
    }

    return new LoginResponse(
            user.getId(),
            user.getUsername(),
            user.getEmail(),
            user.getPassword(),
            "Login Successful"
    );
    }
}