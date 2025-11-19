package com.music_festival_system.service.impl;

import com.music_festival_system.model.entity.FestivalCategory;
import com.music_festival_system.repository.FestivalCategoryRepository;
import com.music_festival_system.service.FestivalCategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FestivalCategoryServiceImpl implements FestivalCategoryService {

    private final FestivalCategoryRepository categoryRepository;

    @Override
    public List<FestivalCategory> findAll() {
        return categoryRepository.findAll();
    }

    @Override
    public FestivalCategory findById(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found id=" + id));
    }

    @Override
    public FestivalCategory save(FestivalCategory category) {
        return categoryRepository.save(category);
    }

    @Override
    public void delete(Long id) {
        categoryRepository.deleteById(id);
    }
}
