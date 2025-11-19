package com.music_festival_system.service;

import com.music_festival_system.model.entity.Festival;

import java.util.List;

public interface FestivalService {

    Festival findById(Long id);

    List<Festival> findAll();

    List<Festival> findPublicFestivals();

    List<Festival> findByManager(Long managerId);

    Festival save(Festival festival);

    void delete(Long id);
}
