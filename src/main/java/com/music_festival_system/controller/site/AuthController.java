package com.music_festival_system.controller.site;

import com.music_festival_system.model.Role;
import com.music_festival_system.model.User;
import com.music_festival_system.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    @GetMapping("/login")
    public String loginPage(@RequestParam(required = false) String error, Model model) {
        model.addAttribute("error", error != null);
        return "site/auth/login";
    }

    @GetMapping("/registration")
    public String registrationForm(Model model) {
        model.addAttribute("userForm", new User());
        return "site/auth/registration";
    }

    @PostMapping("/registration")
    public String register(@ModelAttribute("userForm") User userForm) {
        userForm.setPassword(passwordEncoder.encode(userForm.getPassword()));
        userForm.setRole(Role.USER);
        userService.createUser(userForm);
        return "redirect:/login";
    }
}
