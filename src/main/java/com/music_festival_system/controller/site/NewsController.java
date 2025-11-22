package com.music_festival_system.controller.site;

import com.music_festival_system.model.News;
import com.music_festival_system.service.NewsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/news")
public class NewsController {

    private final NewsService newsService;

    @GetMapping
    public String list(Model model) {
        List<News> list = newsService.findAll();
        model.addAttribute("newsList", list);
        return "site/news_list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        News n = newsService.findById(id).orElseThrow(() -> new RuntimeException("News not found"));
        model.addAttribute("news", n);
        return "site/news_detail";
    }
}
