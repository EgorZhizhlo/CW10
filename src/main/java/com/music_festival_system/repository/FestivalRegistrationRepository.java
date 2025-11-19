package com.music_festival_system.repository;

import com.music_festival_system.model.entity.FestivalRegistration;
import com.music_festival_system.model.enums.RegistrationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface FestivalRegistrationRepository extends JpaRepository<FestivalRegistration, Long> {

    List<FestivalRegistration> findByUser_Id(Long userId);

    List<FestivalRegistration> findByFestival_Id(Long festivalId);

    Optional<FestivalRegistration> findByUser_IdAndFestival_Id(Long userId, Long festivalId);

    boolean existsByUser_IdAndFestival_Id(Long userId, Long festivalId);

    List<FestivalRegistration> findByFestival_IdAndStatus(Long festivalId, RegistrationStatus status);
}
