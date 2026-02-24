package com.project.fitness.service;

import org.springframework.stereotype.Service;

import com.project.fitness.dto.RegisterRequest;
import com.project.fitness.dto.UserResponse;
import com.project.fitness.model.User;
import com.project.fitness.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    private UserResponse mapToUserResponse(User user) {
        UserResponse userResponse = new UserResponse();
        userResponse.setId(user.getId());
        userResponse.setEmail(user.getEmail());
        userResponse.setFirstName(user.getFirstName());
        userResponse.setLastName(user.getLastName());
        return userResponse;
    }

    public UserResponse register(RegisterRequest registerRequest) {
    User user = User.builder()
            .email(registerRequest.getEmail())
            .password(registerRequest.getPassword())
            .firstName(registerRequest.getFirstName())
            .lastName(registerRequest.getLastName())
            .build();

    return mapToUserResponse(userRepository.save(user));
    }

}
