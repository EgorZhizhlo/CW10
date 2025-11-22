package com.music_festival_system.service;

import com.music_festival_system.model.News;

import java.util.List;
import java.util.Optional;

public interface NewsService {
    List<News> findAll();
    Optional<News> findById(Long id);
    News create(News news);
    News update(Long id, News news);
    void deleteById(Long id);
}
