package com.music_festival_system.controller.admin;

import com.music_festival_system.model.entity.FestivalCategory;
import com.music_festival_system.service.FestivalCategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/categories")
@RequiredArgsConstructor
public class AdminCategoryController {

    private final FestivalCategoryService categoryService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("categories", categoryService.findAll());
        return "admin/categories-list";
    }

    @GetMapping("/create")
    public String createPage(Model model) {
        model.addAttribute("category", new FestivalCategory());
        return "admin/categories-edit";
    }

    @PostMapping("/create")
    public String create(@ModelAttribute FestivalCategory category) {
        categoryService.save(category);
        return "redirect:/admin/categories?created=true";
    }

    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Long id, Model model) {
        model.addAttribute("category", categoryService.findById(id));
        return "admin/categories-edit";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Long id,
                       @ModelAttribute FestivalCategory form) {

        FestivalCategory category = categoryService.findById(id);
        category.setName(form.getName());
        category.setDescription(form.getDescription());

        categoryService.save(category);

        return "redirect:/admin/categories?updated=true";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        categoryService.delete(id);
        return "redirect:/admin/categories?deleted=true";
    }
}
