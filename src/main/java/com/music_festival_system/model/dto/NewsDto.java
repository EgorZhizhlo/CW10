package com.music_festival_system.model.dto;

import lombok.*;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NewsDto {

    private Long id;
    private String title;
    private String content;

    private boolean published;
    private LocalDateTime publishedAt;

    private Long authorId;
}
