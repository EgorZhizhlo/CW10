package com.music_festival_system.repository;

import com.music_festival_system.model.entity.FestivalCategory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FestivalCategoryRepository extends JpaRepository<FestivalCategory, Long> {
}
