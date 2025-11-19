package com.music_festival_system.service.impl;

import com.music_festival_system.model.entity.Festival;
import com.music_festival_system.model.enums.FestivalStatus;
import com.music_festival_system.repository.FestivalRepository;
import com.music_festival_system.service.FestivalService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FestivalServiceImpl implements FestivalService {

    private final FestivalRepository festivalRepository;

    @Override
    public Festival findById(Long id) {
        return festivalRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Festival not found id=" + id));
    }

    @Override
    public List<Festival> findAll() {
        return festivalRepository.findAll();
    }

    @Override
    public List<Festival> findPublicFestivals() {
        return festivalRepository.findByStatus(FestivalStatus.OPEN);
    }

    @Override
    public List<Festival> findByManager(Long managerId) {
        return festivalRepository.findByManagers_Id(managerId);
    }

    @Override
    public Festival save(Festival festival) {
        return festivalRepository.save(festival);
    }

    @Override
    public void delete(Long id) {
        festivalRepository.deleteById(id);
    }
}
