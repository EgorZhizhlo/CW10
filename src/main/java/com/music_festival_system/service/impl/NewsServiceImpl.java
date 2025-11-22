package com.music_festival_system.service.impl;

import com.music_festival_system.model.News;
import com.music_festival_system.repository.NewsRepository;
import com.music_festival_system.service.NewsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class NewsServiceImpl implements NewsService {

    private final NewsRepository newsRepository;

    @Override
    public List<News> findAll() {
        return newsRepository.findAll();
    }

    @Override
    public Optional<News> findById(Long id) {
        return newsRepository.findById(id);
    }

    @Override
    public News create(News news) {
        return newsRepository.save(news);
    }

    @Override
    public News update(Long id, News news) {
        News existing = newsRepository.findById(id).orElseThrow(() -> new RuntimeException("News not found"));
        if (news.getTitle() != null) existing.setTitle(news.getTitle());
        if (news.getDescription() != null) existing.setDescription(news.getDescription());
        if (news.getPublicImageUrl() != null) existing.setPublicImageUrl(news.getPublicImageUrl());
        return newsRepository.save(existing);
    }

    @Override
    public void deleteById(Long id) {
        newsRepository.deleteById(id);
    }
}
