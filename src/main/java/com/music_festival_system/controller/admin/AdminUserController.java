package com.music_festival_system.controller.admin;

import com.music_festival_system.model.Role;
import com.music_festival_system.model.User;
import com.music_festival_system.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin/users")
@RequiredArgsConstructor
public class AdminUserController {

    private final UserService userService;

    @GetMapping
    public String usersList(Model model) {
        List<User> users = userService.findAll();
        model.addAttribute("users", users);
        return "admin/users";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("userForm", new User());
        model.addAttribute("roles", Role.values());
        return "admin/user_form";
    }

    @PostMapping("/create")
    public String createUser(@ModelAttribute("userForm") User userForm) {
        userService.createUser(userForm);
        return "redirect:/admin/users";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        User user = userService.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        model.addAttribute("userForm", user);
        model.addAttribute("roles", Role.values());
        return "admin/user_form";
    }

    @PostMapping("/edit/{id}")
    public String updateUser(@PathVariable Long id, @ModelAttribute("userForm") User userForm) {
        userService.updateUser(id, userForm);
        return "redirect:/admin/users";
    }

    @PostMapping("/delete/{id}")
    public String deleteUser(@PathVariable Long id) {
        userService.deleteById(id);
        return "redirect:/admin/users";
    }
}
