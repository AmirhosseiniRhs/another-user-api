package com.example.anotheruserapi.auth;

public record RegisterRequest(
        String email,
        String password
) {}
