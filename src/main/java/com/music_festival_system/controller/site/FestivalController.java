package com.music_festival_system.controller.site;

import com.music_festival_system.model.Festival;
import com.music_festival_system.service.FestivalService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/festivals")
@RequiredArgsConstructor
public class FestivalController {

    private final FestivalService festivalService;
    private final com.music_festival_system.service.UserService userService;

    @GetMapping
    public String list(Model model) {
        List<Festival> list = festivalService.findAll();
        model.addAttribute("festivalsList", list);
        return "site/festivals_list";
    }
    
    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        java.util.Optional<Festival> opt = festivalService.findById(id);
        if (opt.isEmpty()) return "redirect:/festivals";
        Festival f = opt.get();
        model.addAttribute("festival", f);

        java.util.Optional<com.music_festival_system.model.User> optUser = userService.getCurrentUser();
        boolean isRegistered = false;
        if (optUser.isPresent()) {
            com.music_festival_system.model.User u = optUser.get();
            isRegistered = f.getParticipants() != null && f.getParticipants().stream().anyMatch(p -> p.getId().equals(u.getId()));
        }
        model.addAttribute("isRegistered", isRegistered);
        return "site/festival_detail";
    }
    
    @GetMapping("/{id}/signup")
    public String signup(@PathVariable Long id) {
        java.util.Optional<com.music_festival_system.model.User> opt = userService.getCurrentUser();
        if (opt.isEmpty()) return "redirect:/login";
        com.music_festival_system.model.User u = opt.get();
        festivalService.addParticipant(id, u.getId());
        return "redirect:/user/records";
    }
    
    @GetMapping("/user/records")
    public String myRecords(Model model) {
        java.util.Optional<com.music_festival_system.model.User> opt = userService.getCurrentUser();
        if (opt.isEmpty()) return "redirect:/login";
        com.music_festival_system.model.User u = opt.get();
        java.util.List<Festival> list = festivalService.findByParticipantId(u.getId());
        model.addAttribute("myFestivals", list);
        return "site/user_records";
    }

    @PostMapping("/{id}/cancel")
    public String cancel(@PathVariable Long id) {
        java.util.Optional<com.music_festival_system.model.User> opt = userService.getCurrentUser();
        if (opt.isEmpty()) return "redirect:/login";
        com.music_festival_system.model.User u = opt.get();
        festivalService.removeParticipant(id, u.getId());
        return "redirect:/user/records";
    }
}
