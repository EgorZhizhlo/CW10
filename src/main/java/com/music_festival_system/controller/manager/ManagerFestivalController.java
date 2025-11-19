package com.music_festival_system.controller.manager;

import com.music_festival_system.model.dto.FestivalDto;
import com.music_festival_system.model.entity.Festival;
import com.music_festival_system.security.CustomUserDetails;
import com.music_festival_system.service.FestivalCategoryService;
import com.music_festival_system.service.FestivalService;
import com.music_festival_system.service.LocationService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/manager/festivals")
@RequiredArgsConstructor
public class ManagerFestivalController {

    private final FestivalService festivalService;
    private final LocationService locationService;
    private final FestivalCategoryService categoryService;

    @GetMapping
    public String list(@AuthenticationPrincipal CustomUserDetails userDetails,
                       Model model) {

        Long managerId = userDetails.getUser().getId();
        model.addAttribute("festivals", festivalService.findByManager(managerId));
        return "manager/festivals";
    }

    @GetMapping("/create")
    public String createPage(Model model) {
        model.addAttribute("festival", new FestivalDto());
        model.addAttribute("locations", locationService.findAll());
        model.addAttribute("categories", categoryService.findAll());
        return "manager/festival-edit";
    }

    @PostMapping("/create")
    public String create(@ModelAttribute("festival") FestivalDto dto,
                         @AuthenticationPrincipal CustomUserDetails userDetails) {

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

        // Automatically assign manager to the festival
        festival.getManagers().add(userDetails.getUser());

        festivalService.save(festival);

        return "redirect:/manager/festivals?created=true";
    }

    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Long id,
                           @AuthenticationPrincipal CustomUserDetails userDetails,
                           Model model) {

        Festival festival = festivalService.findById(id);

        // Check access
        if (!festival.getManagers().contains(userDetails.getUser())) {
            return "redirect:/manager/festivals?forbidden=true";
        }

        FestivalDto dto = FestivalDto.builder()
                .id(festival.getId())
                .name(festival.getName())
                .description(festival.getDescription())
                .startDate(festival.getStartDate())
                .endDate(festival.getEndDate())
                .maxParticipants(festival.getMaxParticipants())
                .locationId(festival.getLocation().getId())
                .categoryId(festival.getCategory().getId())
                .status(festival.getStatus())
                .build();

        model.addAttribute("festival", dto);
        model.addAttribute("locations", locationService.findAll());
        model.addAttribute("categories", categoryService.findAll());

        return "manager/festival-edit";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Long id,
                       @ModelAttribute("festival") FestivalDto dto,
                       @AuthenticationPrincipal CustomUserDetails userDetails) {

        Festival festival = festivalService.findById(id);

        if (!festival.getManagers().contains(userDetails.getUser())) {
            return "redirect:/manager/festivals?forbidden=true";
        }

        festival.setName(dto.getName());
        festival.setDescription(dto.getDescription());
        festival.setStartDate(dto.getStartDate());
        festival.setEndDate(dto.getEndDate());
        festival.setMaxParticipants(dto.getMaxParticipants());
        festival.setLocation(locationService.findById(dto.getLocationId()));
        festival.setCategory(categoryService.findById(dto.getCategoryId()));
        festival.setStatus(dto.getStatus());

        festivalService.save(festival);

        return "redirect:/manager/festivals?updated=true";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id,
                         @AuthenticationPrincipal CustomUserDetails userDetails) {

        Festival festival = festivalService.findById(id);

        if (!festival.getManagers().contains(userDetails.getUser())) {
            return "redirect:/manager/festivals?forbidden=true";
        }

        festivalService.delete(id);

        return "redirect:/manager/festivals?deleted=true";
    }
}
