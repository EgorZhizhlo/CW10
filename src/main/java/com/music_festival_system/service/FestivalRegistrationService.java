package com.music_festival_system.service;

import com.music_festival_system.model.entity.FestivalRegistration;

import java.util.List;

public interface FestivalRegistrationService {

    FestivalRegistration registerUser(Long userId, Long festivalId);

    void cancelRegistration(Long userId, Long festivalId);

    List<FestivalRegistration> findByUser(Long userId);

    List<FestivalRegistration> findByFestival(Long festivalId);
}
