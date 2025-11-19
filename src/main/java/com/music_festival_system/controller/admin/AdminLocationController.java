package com.music_festival_system.controller.admin;

import com.music_festival_system.model.entity.Location;
import com.music_festival_system.service.LocationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/locations")
@RequiredArgsConstructor
public class AdminLocationController {

    private final LocationService locationService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("locations", locationService.findAll());
        return "admin/locations-list";
    }

    @GetMapping("/create")
    public String createPage(Model model) {
        model.addAttribute("location", new Location());
        return "admin/locations-edit";
    }

    @PostMapping("/create")
    public String create(@ModelAttribute Location location) {
        locationService.save(location);
        return "redirect:/admin/locations?created=true";
    }

    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Long id, Model model) {
        model.addAttribute("location", locationService.findById(id));
        return "admin/locations-edit";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Long id,
                       @ModelAttribute Location form) {

        Location location = locationService.findById(id);

        location.setName(form.getName());
        location.setCity(form.getCity());
        location.setCountry(form.getCountry());
        location.setAddress(form.getAddress());
        location.setDescription(form.getDescription());

        locationService.save(location);

        return "redirect:/admin/locations?updated=true";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        locationService.delete(id);
        return "redirect:/admin/locations?deleted=true";
    }
}
