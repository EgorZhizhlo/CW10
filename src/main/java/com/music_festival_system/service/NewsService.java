package com.music_festival_system.service;

import com.music_festival_system.model.entity.News;

import java.util.List;

public interface NewsService {

    List<News> findAll();

    List<News> findPublished();

    News findById(Long id);

    News save(News news);

    void delete(Long id);
}
