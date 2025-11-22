package com.music_festival_system.service;

import com.music_festival_system.model.User;

import java.util.Optional;
import java.util.List;

public interface UserService {
    Optional<User> findByUsername(String username);
    User createUser(User user);
    List<User> findAll();
    Optional<User> findById(Long id);
    User updateUser(Long id, User user);
    void deleteById(Long id);
    long countAll();
    long countByRole(String roleName);
    Optional<User> getCurrentUser();
}
