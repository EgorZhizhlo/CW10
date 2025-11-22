package com.music_festival_system.controller.admin;

import com.music_festival_system.model.Festival;
import com.music_festival_system.model.Role;
import com.music_festival_system.model.User;
import com.music_festival_system.service.FestivalService;
import com.music_festival_system.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import java.util.List;

@Controller
@RequestMapping("/admin/festivals")
@RequiredArgsConstructor
public class AdminFestivalController {

    private final FestivalService festivalService;
    private final UserService userService;

    @GetMapping
    public String list(Model model) {
        List<Festival> list = festivalService.findAll();
        model.addAttribute("festivalsList", list);
        return "admin/festivals_list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("festivalForm", new Festival());
        java.util.List<User> managers = userService.findAll().stream().filter(u -> u.getRole() == Role.MANAGER).toList();
        model.addAttribute("managers", managers);
        return "admin/festival_form";
    }

    @PostMapping("/create")
    public String create(@ModelAttribute("festivalForm") Festival festivalForm,
                         @RequestParam(required = false) String startDateTime,
                         @RequestParam(required = false) String endDateTime) {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm");
        if (startDateTime != null && !startDateTime.isBlank()) {
            try { festivalForm.setStartDateTime(LocalDateTime.parse(startDateTime, fmt)); } catch (Exception ignored) {}
        }
        if (endDateTime != null && !endDateTime.isBlank()) {
            try { festivalForm.setEndDateTime(LocalDateTime.parse(endDateTime, fmt)); } catch (Exception ignored) {}
        }
        festivalService.create(festivalForm);
        return "redirect:/admin/festivals";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Festival f = festivalService.findById(id).orElseThrow(() -> new RuntimeException("Festival not found"));
        model.addAttribute("festivalForm", f);
        java.util.List<User> managers = userService.findAll().stream().filter(u -> u.getRole() == Role.MANAGER).toList();
        model.addAttribute("managers", managers);
        return "admin/festival_form";
    }

    @PostMapping("/edit/{id}")
    public String update(@PathVariable Long id,
                         @ModelAttribute("festivalForm") Festival festivalForm,
                         @RequestParam(required = false) String startDateTime,
                         @RequestParam(required = false) String endDateTime) {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm");
        if (startDateTime != null && !startDateTime.isBlank()) {
            try { festivalForm.setStartDateTime(LocalDateTime.parse(startDateTime, fmt)); } catch (Exception ignored) {}
        }
        if (endDateTime != null && !endDateTime.isBlank()) {
            try { festivalForm.setEndDateTime(LocalDateTime.parse(endDateTime, fmt)); } catch (Exception ignored) {}
        }
        festivalService.update(id, festivalForm);
        return "redirect:/admin/festivals";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        festivalService.deleteById(id);
        return "redirect:/admin/festivals";
    }
}
