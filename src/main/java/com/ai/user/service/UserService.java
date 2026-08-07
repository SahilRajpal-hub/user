package com.ai.user.service;

import com.ai.user.dto.*;
import com.ai.user.entity.User;
import com.ai.user.repository.UserRepository;
import com.ai.user.kafka.UserEventProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repository;
    private final UserEventProducer producer;
    @Value("${app.kafka.topics.user-created}")
    private String userCreatedTopic;

    public UserResponse createUser(CreateUserRequest request) {

        User user = User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .createdAt(LocalDateTime.now())
                .build();

        user = repository.save(user);

        producer.publish(
                UserCreatedEvent.builder()
                        .userId(user.getId())
                        .firstName(user.getFirstName())
                        .lastName(user.getLastName())
                        .email(user.getEmail())
                        .build()
                ,
                userCreatedTopic
        );

        return UserResponse.builder()
                .id(user.getId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .build();
    }
}