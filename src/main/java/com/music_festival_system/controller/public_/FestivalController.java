package com.music_festival_system.controller.public_;

import com.music_festival_system.service.FestivalService;
import com.music_festival_system.service.FestivalRegistrationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/festivals")
@RequiredArgsConstructor
public class FestivalController {

    private final FestivalService festivalService;
    private final FestivalRegistrationService registrationService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("festivals", festivalService.findAll());
        return "public/festivals";
    }

    @GetMapping("/{id}")
    public String details(@PathVariable Long id, Model model) {
        model.addAttribute("festival", festivalService.findById(id));
        return "public/festival-details";
    }
}
