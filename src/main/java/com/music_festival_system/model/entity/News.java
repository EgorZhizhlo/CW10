package com.music_festival_system.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "news")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class News {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(length = 5000)
    private String content;

    private LocalDateTime publishedAt;

    @Column(nullable = false)
    private boolean isPublished;

    @ManyToOne
    @JoinColumn(name = "author_id")
    private User author;
}
