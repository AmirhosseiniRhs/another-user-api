package com.example.anotheruserapi.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.Set;

@Getter
@Setter
public class UserResponse {

    private String id;
    private String email;
    private String name;
    private Set<String> roles;
    private Instant createdAt;
}
