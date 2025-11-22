package com.music_festival_system.controller.admin;

import com.music_festival_system.service.NewsService;
import com.music_festival_system.service.UserService;
import com.music_festival_system.service.FestivalService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final UserService userService;
    private final NewsService newsService;
    private final FestivalService festivalService;

    @GetMapping
    public String dashboard(Model model) {
        model.addAttribute("usersCount", userService.countAll());
        model.addAttribute("newsCount", newsService.findAll().size());
        model.addAttribute("festivalsCount", festivalService.countAll());
        return "admin/dashboard";
    }
}
