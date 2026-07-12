package com.example.demo.service;

import com.example.demo.endpoint.rest.controller.health.dto.CreateCourseRequest;
import com.example.demo.exception.NotFoundException;
import com.example.demo.mapper.CourseMapper;
import com.example.demo.model.Course;
import com.example.demo.repository.CourseRepository;
import java.util.List;
import java.util.UUID;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CourseService {
  private final CourseMapper courseMapper;
  private final CourseRepository courseRepository;

  public Course create(CreateCourseRequest request) {
    var entity = courseMapper.toEntity(UUID.randomUUID(), request);
    return courseMapper.toModel(courseRepository.save(entity));
  }

  public List<Course> courses() {
    return courseMapper.toModelWithRegister(courseRepository.findAll());
  }

  public Course getById(UUID id) {
    return courseMapper.toModel(
        courseRepository
            .findById(id)
            .orElseThrow(() -> new NotFoundException("Course with id " + id + " not found")));
  }
}
