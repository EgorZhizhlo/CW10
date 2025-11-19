package com.music_festival_system.service.impl;

import com.music_festival_system.model.entity.Festival;
import com.music_festival_system.model.entity.FestivalRegistration;
import com.music_festival_system.model.entity.User;
import com.music_festival_system.model.enums.RegistrationStatus;
import com.music_festival_system.repository.FestivalRegistrationRepository;
import com.music_festival_system.repository.FestivalRepository;
import com.music_festival_system.repository.UserRepository;
import com.music_festival_system.service.FestivalRegistrationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FestivalRegistrationServiceImpl implements FestivalRegistrationService {

    private final FestivalRepository festivalRepository;
    private final UserRepository userRepository;
    private final FestivalRegistrationRepository registrationRepository;

    @Override
    public FestivalRegistration registerUser(Long userId, Long festivalId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Festival festival = festivalRepository.findById(festivalId)
                .orElseThrow(() -> new RuntimeException("Festival not found"));

        if (registrationRepository.existsByUser_IdAndFestival_Id(userId, festivalId))
            throw new RuntimeException("User already registered for this festival");

        FestivalRegistration registration = FestivalRegistration.builder()
                .user(user)
                .festival(festival)
                .status(RegistrationStatus.REGISTERED)
                .registeredAt(LocalDateTime.now())
                .build();

        return registrationRepository.save(registration);
    }

    @Override
    public void cancelRegistration(Long userId, Long festivalId) {
        registrationRepository.findByUser_IdAndFestival_Id(userId, festivalId)
                .ifPresent(reg -> {
                    reg.setStatus(RegistrationStatus.CANCELLED);
                    reg.setCancelledAt(LocalDateTime.now());
                    registrationRepository.save(reg);
                });
    }

    @Override
    public List<FestivalRegistration> findByUser(Long userId) {
        return registrationRepository.findByUser_Id(userId);
    }

    @Override
    public List<FestivalRegistration> findByFestival(Long festivalId) {
        return registrationRepository.findByFestival_Id(festivalId);
    }
}
