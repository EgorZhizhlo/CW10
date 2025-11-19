package com.music_festival_system.controller.admin;

import com.music_festival_system.model.entity.Role;
import com.music_festival_system.model.entity.User;
import com.music_festival_system.model.enums.RoleName;
import com.music_festival_system.repository.RoleRepository;
import com.music_festival_system.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@Controller
@RequestMapping("/admin/users")
@RequiredArgsConstructor
public class AdminUserController {

    private final UserService userService;
    private final RoleRepository roleRepository;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("users", userService.findAll());
        return "admin/users-list";
    }

    @GetMapping("/create")
    public String createPage(Model model) {
        model.addAttribute("user", new User());
        model.addAttribute("roles", roleRepository.findAll());
        return "admin/users-create";
    }

    @PostMapping("/create")
    public String create(@ModelAttribute User user,
                         @RequestParam Set<Long> roleIds) {

        Set<Role> roles = Set.copyOf(roleRepository.findAllById(roleIds));
        user.setRoles(roles);

        userService.save(user);
        return "redirect:/admin/users?created=true";
    }

    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Long id, Model model) {

        User user = userService.findById(id);
        model.addAttribute("user", user);
        model.addAttribute("roles", roleRepository.findAll());
        return "admin/users-edit";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Long id,
                       @ModelAttribute User userForm,
                       @RequestParam Set<Long> roleIds) {

        User user = userService.findById(id);

        user.setUsername(userForm.getUsername());
        user.setEmail(userForm.getEmail());
        user.setEnabled(userForm.isEnabled());
        user.setFirstName(userForm.getFirstName());
        user.setLastName(userForm.getLastName());

        user.setRoles(Set.copyOf(roleRepository.findAllById(roleIds)));

        userService.save(user);

        return "redirect:/admin/users?updated=true";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        userService.delete(id);
        return "redirect:/admin/users?deleted=true";
    }
}
