package com.music_festival_system.controller.user;

import com.music_festival_system.model.entity.FestivalRegistration;
import com.music_festival_system.security.CustomUserDetails;
import com.music_festival_system.service.FestivalRegistrationService;
import com.music_festival_system.service.FestivalService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/user/festivals")
@RequiredArgsConstructor
public class UserFestivalController {

    private final FestivalRegistrationService registrationService;
    private final FestivalService festivalService;

    @GetMapping
    public String myFestivals(@AuthenticationPrincipal CustomUserDetails userDetails,
                              Model model) {

        Long userId = userDetails.getUser().getId();
        model.addAttribute("registrations", registrationService.findByUser(userId));
        return "user/my-festivals";
    }

    @PostMapping("/{festivalId}/register")
    public String register(@PathVariable Long festivalId,
                           @AuthenticationPrincipal CustomUserDetails userDetails) {

        registrationService.registerUser(userDetails.getUser().getId(), festivalId);
        return "redirect:/festivals/" + festivalId + "?registered=true";
    }

    @PostMapping("/{festivalId}/cancel")
    public String cancel(@PathVariable Long festivalId,
                         @AuthenticationPrincipal CustomUserDetails userDetails) {

        registrationService.cancelRegistration(userDetails.getUser().getId(), festivalId);
        return "redirect:/user/festivals?cancelled=true";
    }
}
