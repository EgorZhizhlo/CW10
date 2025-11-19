package com.music_festival_system.service;

import com.music_festival_system.model.entity.Location;

import java.util.List;

public interface LocationService {

    List<Location> findAll();

    Location findById(Long id);

    Location save(Location location);

    void delete(Long id);
}
