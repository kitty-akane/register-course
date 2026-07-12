package com.example.demo.endpoint.rest.controller.health;

import com.example.demo.endpoint.rest.controller.health.dto.CreateCourseRequest;
import com.example.demo.model.Course;
import com.example.demo.service.CourseService;
import java.util.List;
import java.util.UUID;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class CourseController {
  private final CourseService courseService;

  @PostMapping("/courses")
  public Course create(@RequestBody CreateCourseRequest request) {
    return courseService.create(request);
  }

  @GetMapping("/courses")
  public List<Course> courses() {
    return courseService.courses();
  }

  @GetMapping("/courses/{id}")
  public Course getById(@PathVariable UUID id) {
    return courseService.getById(id);
  }
}
