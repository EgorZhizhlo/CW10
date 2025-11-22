package com.music_festival_system.controller.site;

import com.music_festival_system.model.Festival;
import com.music_festival_system.service.FestivalService;
import com.music_festival_system.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserRecordsController {

    private final FestivalService festivalService;
    private final UserService userService;

    @GetMapping("/records")
    public String myRecords(Model model) {
        java.util.Optional<com.music_festival_system.model.User> opt = userService.getCurrentUser();
        if (opt.isEmpty()) return "redirect:/login";
        com.music_festival_system.model.User u = opt.get();
        List<Festival> list = festivalService.findByParticipantId(u.getId());
        model.addAttribute("myFestivals", list);
        return "site/user_records";
    }
}
