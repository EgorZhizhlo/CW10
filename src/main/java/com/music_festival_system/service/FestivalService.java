package com.music_festival_system.service;

import com.music_festival_system.model.Festival;

import java.util.List;
import java.util.Optional;

public interface FestivalService {
    List<Festival> findAll();
    Optional<Festival> findById(Long id);
    Festival create(Festival festival);
    Festival update(Long id, Festival festival);
    void deleteById(Long id);
    long countAll();
    java.util.List<Festival> findByManagerId(Long managerId);
    void addParticipant(Long festivalId, Long userId);
    void removeParticipant(Long festivalId, Long userId);
    java.util.List<Festival> findByParticipantId(Long userId);
}
