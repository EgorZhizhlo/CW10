package com.music_festival_system.model.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LocationDto {

    private Long id;
    private String name;
    private String city;
    private String country;
    private String address;

    private String description;
}
