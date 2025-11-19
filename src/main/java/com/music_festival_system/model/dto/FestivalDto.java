package com.music_festival_system.model.dto;

import com.music_festival_system.model.enums.FestivalStatus;
import lombok.*;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FestivalDto {

    private Long id;

    private String name;
    private String description;

    private LocalDateTime startDate;
    private LocalDateTime endDate;

    private Integer maxParticipants;

    private Long locationId;
    private Long categoryId;

    private FestivalStatus status;
}
