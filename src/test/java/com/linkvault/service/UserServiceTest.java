package com.linkvault.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.extension.ExtendWith;

import com.linkvault.dto.SignUpRequest;
import com.linkvault.dto.UserResponse;
import com.linkvault.entity.User;
import com.linkvault.repository.UserRepository;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository repository;

    @InjectMocks
    private UserService service;

    @Test
    void shouldCreateUser() {

        SignUpRequest request = new SignUpRequest();
        request.setUsername("Manish");
        request.setEmail("manish@gmail.com");
        request.setPassword("123456");

        User user =
                new User(
                        "Manish",
                        "manish@gmail.com",
                        "123456"
                );

        when(repository.save(any(User.class)))
                .thenReturn(user);

        UserResponse response =
                service.createUser(request);

        assertEquals(
                "manish@gmail.com",
                response.getEmail());
    }
}