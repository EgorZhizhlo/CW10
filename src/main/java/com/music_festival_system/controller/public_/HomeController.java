package com.music_festival_system.controller.public_;

import com.music_festival_system.service.FestivalService;
import com.music_festival_system.service.NewsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class HomeController {

    private final FestivalService festivalService;
    private final NewsService newsService;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("festivals", festivalService.findPublicFestivals());
        model.addAttribute("news", newsService.findPublished());
        return "index";
    }
}
