package com.ai.user.controller;

import com.ai.user.dto.CreateUserRequest;
import com.ai.user.dto.UserResponse;
import com.ai.user.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService service;

    @PostMapping
    public UserResponse createUser(
            @Valid @RequestBody CreateUserRequest request) {

        return service.createUser(request);
    }

}