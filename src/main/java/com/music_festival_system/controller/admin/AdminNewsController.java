package com.music_festival_system.controller.admin;

import com.music_festival_system.model.News;
import com.music_festival_system.service.NewsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin/news")
@RequiredArgsConstructor
public class AdminNewsController {

    private final NewsService newsService;

    @GetMapping
    public String list(Model model) {
        List<News> list = newsService.findAll();
        model.addAttribute("newsList", list);
        return "admin/news_list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("newsForm", new News());
        return "admin/news_form";
    }

    @PostMapping("/create")
    public String create(@ModelAttribute("newsForm") News newsForm) {
        newsService.create(newsForm);
        return "redirect:/admin/news";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        News n = newsService.findById(id).orElseThrow(() -> new RuntimeException("News not found"));
        model.addAttribute("newsForm", n);
        return "admin/news_form";
    }

    @PostMapping("/edit/{id}")
    public String update(@PathVariable Long id, @ModelAttribute("newsForm") News newsForm) {
        newsService.update(id, newsForm);
        return "redirect:/admin/news";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        newsService.deleteById(id);
        return "redirect:/admin/news";
    }
}
