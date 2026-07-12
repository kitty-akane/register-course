package com.example.demo.service;

import com.example.demo.endpoint.rest.controller.health.dto.CreateUserRequest;
import com.example.demo.exception.NotFoundException;
import com.example.demo.mapper.UserMapper;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import java.util.List;
import java.util.UUID;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserService {
  private final UserMapper userMapper;
  private final UserRepository userRepository;

  public User create(CreateUserRequest request) {
    var entity = userMapper.toEntity(UUID.randomUUID(), request);
    return userMapper.toModel(userRepository.save(entity));
  }

  public List<User> users() {
    return userMapper.toModel(userRepository.findAll());
  }

  public User getById(UUID id) {
    return userMapper.toModel(
        userRepository
            .findById(id)
            .orElseThrow(() -> new NotFoundException("User with id " + id + " not found")));
  }
}
