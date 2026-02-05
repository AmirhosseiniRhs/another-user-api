package com.example.anotheruserapi.service;

import com.example.anotheruserapi.domain.User;
import com.example.anotheruserapi.dto.CreateUserRequest;
import com.example.anotheruserapi.dto.UpdateUserRequest;
import com.example.anotheruserapi.dto.UserResponse;
import com.example.anotheruserapi.mapper.UserMapper;
import com.example.anotheruserapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.NoSuchElementException;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserResponse createUser(CreateUserRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }

        User user = userMapper.toEntity(request);
        user.setRoles(Set.of("USER"));
        user.setCreatedAt(Instant.now());

        return userMapper.toResponse(userRepository.save(user));
    }

    public UserResponse getById(String id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("User not found"));
        return userMapper.toResponse(user);
    }

    public Page<UserResponse> getUsers(int page, int size) {
        Pageable pageable =
                PageRequest.of(page, size, Sort.by("createdAt").descending());
        return userRepository.findAll(pageable)
                .map(userMapper::toResponse);
    }

    public UserResponse updateUser(String id, UpdateUserRequest request) {

            User user = userRepository.findById(id)
                    .orElseThrow(() -> new NoSuchElementException("User not found"));

            userMapper.updateUser(request, user);
            user.setUpdatedAt(Instant.now());

            return userMapper.toResponse(userRepository.save(user));
        }
    public void deleteUser(String id) {

        if (!userRepository.existsById(id)) {
            throw new NoSuchElementException("User not found");
        }

        userRepository.deleteById(id);
    }



}

