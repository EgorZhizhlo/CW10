package com.music_festival_system.controller.admin;

import com.music_festival_system.model.entity.News;
import com.music_festival_system.security.CustomUserDetails;
import com.music_festival_system.service.NewsService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/news")
@RequiredArgsConstructor
public class AdminNewsController {

    private final NewsService newsService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("news", newsService.findAll());
        return "admin/news-list";
    }

    @GetMapping("/create")
    public String createPage(Model model) {
        model.addAttribute("news", new News());
        return "admin/news-edit";
    }

    @PostMapping("/create")
    public String create(@ModelAttribute News news,
                         @AuthenticationPrincipal CustomUserDetails user) {

        news.setAuthor(user.getUser());
        newsService.save(news);

        return "redirect:/admin/news?created=true";
    }

    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Long id, Model model) {
        model.addAttribute("news", newsService.findById(id));
        return "admin/news-edit";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Long id,
                       @ModelAttribute News form,
                       @AuthenticationPrincipal CustomUserDetails user) {

        News news = newsService.findById(id);

        news.setTitle(form.getTitle());
        news.setContent(form.getContent());
        news.setPublished(form.isPublished());
        news.setAuthor(user.getUser());

        newsService.save(news);

        return "redirect:/admin/news?updated=true";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        newsService.delete(id);
        return "redirect:/admin/news?deleted=true";
    }
}
