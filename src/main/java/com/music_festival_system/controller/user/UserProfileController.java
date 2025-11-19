package com.music_festival_system.controller.user;

import com.music_festival_system.model.entity.User;
import com.music_festival_system.security.CustomUserDetails;
import com.music_festival_system.service.UserService;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserProfileController {

    private final UserService userService;

    @GetMapping("/profile")
    public String profile(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {
        User user = userDetails.getUser();
        model.addAttribute("user", user);
        return "user/profile";
    }

    @PostMapping("/profile")
    public String updateProfile(@AuthenticationPrincipal CustomUserDetails userDetails,
                                @ModelAttribute("userForm") UserProfileForm form) {

        User user = userDetails.getUser();

        user.setFirstName(form.getFirstName());
        user.setLastName(form.getLastName());

        userService.save(user);

        return "redirect:/user/profile?updated=true";
    }

    @Data
    public static class UserProfileForm {
        @NotBlank
        private String firstName;
        @NotBlank
        private String lastName;
    }
}
