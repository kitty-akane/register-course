package com.example.demo.mapper;

import com.example.demo.endpoint.rest.controller.health.dto.CreateUserRequest;
import com.example.demo.model.User;
import com.example.demo.repository.model.JUser;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

  public JUser toEntity(UUID id, CreateUserRequest request) {
    return JUser.builder()
        .id(id)
        .firstName(request.firstName())
        .lastName(request.lastName())
        .email(request.email())
        .build();
  }

  public List<User> toModel(List<JUser> jUsers) {
    return jUsers.stream().map(this::toModel).toList();
  }

  public User toModel(JUser jUser) {
    return User.builder()
        .id(jUser.getId())
        .firstName(jUser.getFirstName())
        .lastName(jUser.getLastName())
        .email(jUser.getEmail())
        .build();
  }

  public List<JUser> toEntity(List<User> users) {
    return users.stream().map(this::toEntity).toList();
  }

  public JUser toEntity(User user) {
    return JUser.builder()
        .id(user.id())
        .lastName(user.lastName())
        .firstName(user.firstName())
        .email(user.email())
        .build();
  }
}
