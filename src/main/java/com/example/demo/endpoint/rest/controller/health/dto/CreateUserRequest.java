package com.example.demo.endpoint.rest.controller.health.dto;

import lombok.Builder;

@Builder
public record CreateUserRequest(String firstName, String lastName, String email) {}
