package com.music_festival_system.controller.manager;

import com.music_festival_system.model.entity.Festival;
import com.music_festival_system.security.CustomUserDetails;
import com.music_festival_system.service.FestivalRegistrationService;
import com.music_festival_system.service.FestivalService;
import com.music_festival_system.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/manager/festivals/{festivalId}/participants")
@RequiredArgsConstructor
public class ManagerParticipantsController {

    private final FestivalService festivalService;
    private final FestivalRegistrationService registrationService;
    private final UserService userService;

    @GetMapping
    public String list(@PathVariable Long festivalId,
                       @AuthenticationPrincipal CustomUserDetails userDetails,
                       Model model) {

        Festival festival = festivalService.findById(festivalId);

        if (!festival.getManagers().contains(userDetails.getUser())) {
            return "redirect:/manager/festivals?forbidden=true";
        }

        model.addAttribute("festival", festival);
        model.addAttribute("participants", registrationService.findByFestival(festivalId));

        return "manager/participants";
    }

    @PostMapping("/remove/{userId}")
    public String removeParticipant(
            @PathVariable Long festivalId,
            @PathVariable Long userId,
            @AuthenticationPrincipal CustomUserDetails userDetails) {

        Festival festival = festivalService.findById(festivalId);

        if (!festival.getManagers().contains(userDetails.getUser())) {
            return "redirect:/manager/festivals?forbidden=true";
        }

        registrationService.cancelRegistration(userId, festivalId);

        return "redirect:/manager/festivals/" + festivalId + "/participants?removed=true";
    }
}
