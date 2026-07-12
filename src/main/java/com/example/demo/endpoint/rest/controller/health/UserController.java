package com.example.demo.endpoint.rest.controller.health;

import com.example.demo.endpoint.rest.controller.health.dto.CreateUserRequest;
import com.example.demo.model.User;
import com.example.demo.service.UserService;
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
public class UserController {
  private final UserService userService;

  @PostMapping("/users")
  public User create(@RequestBody CreateUserRequest request) {
    return userService.create(request);
  }

  @GetMapping("/users")
  public List<User> users() {
    return userService.users();
  }

  @GetMapping("/users/{id}")
  public User getById(@PathVariable UUID id) {
    return userService.getById(id);
  }
}
