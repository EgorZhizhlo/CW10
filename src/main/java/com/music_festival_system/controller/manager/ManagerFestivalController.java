package com.music_festival_system.controller.manager;

import com.music_festival_system.model.Festival;
import com.music_festival_system.service.FestivalService;
import com.music_festival_system.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/manager/festivals")
@RequiredArgsConstructor
public class ManagerFestivalController {

    private final FestivalService festivalService;
    private final UserService userService;

    @GetMapping
    public String myFestivals(Model model) {
        java.util.Optional<com.music_festival_system.model.User> opt = userService.getCurrentUser();
        if (opt.isEmpty()) return "redirect:/login";
        com.music_festival_system.model.User u = opt.get();
        List<Festival> list = festivalService.findByManagerId(u.getId());
        model.addAttribute("festivalsList", list);
        return "manager/festivals_list";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        java.util.Optional<com.music_festival_system.model.User> opt = userService.getCurrentUser();
        if (opt.isEmpty()) return "redirect:/login";
        com.music_festival_system.model.User u = opt.get();
        java.util.Optional<Festival> optF = festivalService.findById(id);
        if (optF.isEmpty()) return "redirect:/manager/festivals";
        Festival f = optF.get();
        if (f.getManager() == null || !f.getManager().getId().equals(u.getId())) {
            return "redirect:/manager/festivals";
        }
        model.addAttribute("festival", f);
        return "manager/festival_form";
    }

    @PostMapping("/edit/{id}")
    public String saveEdit(@PathVariable Long id,
                           @ModelAttribute Festival festival,
                           @RequestParam(required = false) String startDateTime,
                           @RequestParam(required = false) String endDateTime) {
        java.util.Optional<com.music_festival_system.model.User> opt = userService.getCurrentUser();
        if (opt.isEmpty()) return "redirect:/login";
        com.music_festival_system.model.User u = opt.get();
        java.util.Optional<Festival> optF = festivalService.findById(id);
        if (optF.isEmpty()) return "redirect:/manager/festivals";
        Festival existing = optF.get();
        if (existing.getManager() == null || !existing.getManager().getId().equals(u.getId())) {
            return "redirect:/manager/festivals";
        }
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm");
        if (startDateTime != null && !startDateTime.isBlank()) {
            try {
                festival.setStartDateTime(LocalDateTime.parse(startDateTime, fmt));
            } catch (Exception ignored) {
            }
        }
        if (endDateTime != null && !endDateTime.isBlank()) {
            try {
                festival.setEndDateTime(LocalDateTime.parse(endDateTime, fmt));
            } catch (Exception ignored) {
            }
        }
        festival.setManager(u);
        festivalService.update(id, festival);
        return "redirect:/manager/festivals";
    }

    @GetMapping("/{id}/participants")
    public String participants(@PathVariable Long id, Model model) {
        java.util.Optional<com.music_festival_system.model.User> opt = userService.getCurrentUser();
        if (opt.isEmpty()) return "redirect:/login";
        com.music_festival_system.model.User u = opt.get();
        java.util.Optional<Festival> optF = festivalService.findById(id);
        if (optF.isEmpty()) return "redirect:/manager/festivals";
        Festival f = optF.get();
        if (f.getManager() == null || !f.getManager().getId().equals(u.getId())) {
            return "redirect:/manager/festivals";
        }
        model.addAttribute("festival", f);
        model.addAttribute("participants", f.getParticipants());
        return "manager/participants_list";
    }

    @PostMapping("/{id}/participants/{userId}/remove")
    public String removeParticipant(@PathVariable Long id, @PathVariable Long userId) {
        java.util.Optional<com.music_festival_system.model.User> opt = userService.getCurrentUser();
        if (opt.isEmpty()) return "redirect:/login";
        com.music_festival_system.model.User u = opt.get();
        java.util.Optional<Festival> optF = festivalService.findById(id);
        if (optF.isEmpty()) return "redirect:/manager/festivals";
        Festival f = optF.get();
        if (f.getManager() == null || !f.getManager().getId().equals(u.getId())) {
            return "redirect:/manager/festivals";
        }
        festivalService.removeParticipant(id, userId);
        return "redirect:/manager/festivals/" + id + "/participants";
    }

}
