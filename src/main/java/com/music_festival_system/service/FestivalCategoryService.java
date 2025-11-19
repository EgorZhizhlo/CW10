package com.music_festival_system.service;

import com.music_festival_system.model.entity.FestivalCategory;

import java.util.List;

public interface FestivalCategoryService {

    List<FestivalCategory> findAll();

    FestivalCategory findById(Long id);

    FestivalCategory save(FestivalCategory category);

    void delete(Long id);
}
