package com.music_festival_system.model.dto;

import com.music_festival_system.model.enums.RegistrationStatus;
import lombok.*;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FestivalRegistrationDto {

    private Long id;

    private Long userId;
    private Long festivalId;

    private RegistrationStatus status;

    private LocalDateTime registeredAt;
    private LocalDateTime cancelledAt;
}
