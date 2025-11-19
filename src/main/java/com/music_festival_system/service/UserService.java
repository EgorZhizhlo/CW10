package com.music_festival_system.service;

import com.music_festival_system.model.dto.UserDto;
import com.music_festival_system.model.entity.User;

import java.util.List;

public interface UserService {

    User findByUsername(String username);

    User findById(Long id);

    List<User> findAll();

    User save(User user);

    void delete(Long id);

    UserDto toDto(User user);
}
