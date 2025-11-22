package com.music_festival_system.service.impl;

import com.music_festival_system.model.Festival;
import com.music_festival_system.repository.FestivalRepository;
import com.music_festival_system.repository.UserRepository;
import com.music_festival_system.service.FestivalService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class FestivalServiceImpl implements FestivalService {

    private final FestivalRepository festivalRepository;
    private final UserRepository userRepository;

    @Override
    public List<Festival> findAll() {
        return festivalRepository.findAll();
    }

    @Override
    public Optional<Festival> findById(Long id) {
        return festivalRepository.findById(id);
    }

    @Override
    public Festival create(Festival festival) {
        if (festival.getManager() != null && festival.getManager().getId() != null) {
            Long mid = festival.getManager().getId();
            java.util.Optional<com.music_festival_system.model.User> mgr = userRepository.findById(mid);
            if (mgr.isPresent()) {
                festival.setManager(mgr.get());
            } else {
                festival.setManager(null);
            }
        } else {
            festival.setManager(null);
        }
        return festivalRepository.save(festival);
    }

    @Override
    public Festival update(Long id, Festival festival) {
        Festival f = festivalRepository.findById(id).orElseThrow(() -> new RuntimeException("Festival not found"));
        f.setTitle(festival.getTitle());
        f.setDescription(festival.getDescription());
        f.setPublicImageUrl(festival.getPublicImageUrl());
        f.setStartDateTime(festival.getStartDateTime());
        f.setEndDateTime(festival.getEndDateTime());
        if (festival.getManager() != null && festival.getManager().getId() != null) {
            userRepository.findById(festival.getManager().getId()).ifPresent(f::setManager);
        } else {
            f.setManager(null);
        }
        return festivalRepository.save(f);
    }

    @Override
    public void deleteById(Long id) {
        festivalRepository.deleteById(id);
    }

    @Override
    public long countAll() {
        return festivalRepository.count();
    }

    @Override
    public java.util.List<Festival> findByManagerId(Long managerId) {
        return festivalRepository.findByManagerId(managerId);
    }

    @Override
    public void addParticipant(Long festivalId, Long userId) {
        Festival f = festivalRepository.findById(festivalId).orElseThrow(() -> new RuntimeException("Festival not found"));
        com.music_festival_system.model.User u = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        f.getParticipants().add(u);
        u.getRegisteredFestivals().add(f);
        festivalRepository.save(f);
        userRepository.save(u);
    }

    @Override
    public void removeParticipant(Long festivalId, Long userId) {
        Festival f = festivalRepository.findById(festivalId).orElseThrow(() -> new RuntimeException("Festival not found"));
        com.music_festival_system.model.User u = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        f.getParticipants().remove(u);
        u.getRegisteredFestivals().remove(f);
        festivalRepository.save(f);
        userRepository.save(u);
    }

    @Override
    public java.util.List<Festival> findByParticipantId(Long userId) {
        java.util.Optional<com.music_festival_system.model.User> opt = userRepository.findById(userId);
        if (opt.isEmpty()) return java.util.Collections.emptyList();
        return new java.util.ArrayList<>(opt.get().getRegisteredFestivals());
    }
}
