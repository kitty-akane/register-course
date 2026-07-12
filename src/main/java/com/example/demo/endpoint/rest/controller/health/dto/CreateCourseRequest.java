package com.example.demo.endpoint.rest.controller.health.dto;

import java.time.Instant;
import lombok.Builder;

@Builder
public record CreateCourseRequest(String title, Instant startDate, Instant endDate) {}
