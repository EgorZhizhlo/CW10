package com.music_festival_system.model.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDto {

    private Long id;
    private String username;
    private String email;

    private String firstName;
    private String lastName;

    private boolean enabled;
}
