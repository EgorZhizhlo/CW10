package com.music_festival_system.controller.admin;

import com.music_festival_system.model.dto.FestivalDto;
import com.music_festival_system.model.entity.Festival;
import com.music_festival_system.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/festivals")
@RequiredArgsConstructor
public class AdminFestivalController {

    private final FestivalService festivalService;
    private final LocationService locationService;
    private final FestivalCategoryService categoryService;
    private final UserService userService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("festivals", festivalService.findAll());
        return "admin/festivals-list";
    }

    @GetMapping("/create")
    public String createPage(Model model) {
        model.addAttribute("festival", new FestivalDto());
        model.addAttribute("locations", locationService.findAll());
        model.addAttribute("categories", categoryService.findAll());
        model.addAttribute("managers", userService.findAll());
        return "admin/festivals-edit";
    }

    @PostMapping("/create")
    public String create(@ModelAttribute FestivalDto dto,
                         @RequestParam(required = false) Long managerId) {

        Festival festival = Festival.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .startDate(dto.getStartDate())
                .endDate(dto.getEndDate())
                .maxParticipants(dto.getMaxParticipants())
                .location(locationService.findById(dto.getLocationId()))
                .category(categoryService.findById(dto.getCategoryId()))
                .status(dto.getStatus())
                .build();

        if (managerId != null) {
            festival.getManagers().add(userService.findById(managerId));
        }

        festivalService.save(festival);

        return "redirect:/admin/festivals?created=true";
    }

    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Long id, Model model) {

        Festival f = festivalService.findById(id);

        FestivalDto dto = FestivalDto.builder()
                .id(f.getId())
                .name(f.getName())
                .description(f.getDescription())
                .startDate(f.getStartDate())
                .endDate(f.getEndDate())
                .maxParticipants(f.getMaxParticipants())
                .locationId(f.getLocation().getId())
                .categoryId(f.getCategory().getId())
                .status(f.getStatus())
                .build();

        model.addAttribute("festival", dto);
        model.addAttribute("locations", locationService.findAll());
        model.addAttribute("categories", categoryService.findAll());
        model.addAttribute("managers", userService.findAll());
        model.addAttribute("assignedManagers", f.getManagers());

        return "admin/festivals-edit";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Long id,
                       @ModelAttribute FestivalDto dto,
                       @RequestParam(required = false) Long managerId) {

        Festival f = festivalService.findById(id);

        f.setName(dto.getName());
        f.setDescription(dto.getDescription());
        f.setStartDate(dto.getStartDate());
        f.setEndDate(dto.getEndDate());
        f.setMaxParticipants(dto.getMaxParticipants());
        f.setLocation(locationService.findById(dto.getLocationId()));
        f.setCategory(categoryService.findById(dto.getCategoryId()));
        f.setStatus(dto.getStatus());

        f.getManagers().clear();
        if (managerId != null) {
            f.getManagers().add(userService.findById(managerId));
        }

        festivalService.save(f);
        return "redirect:/admin/festivals?updated=true";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        festivalService.delete(id);
        return "redirect:/admin/festivals?deleted=true";
    }
}
