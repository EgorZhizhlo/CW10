package com.music_festival_system.service;

import com.music_festival_system.model.dto.RegistrationRequest;
import com.music_festival_system.model.entity.User;

public interface AuthService {

    User register(RegistrationRequest request);
}
