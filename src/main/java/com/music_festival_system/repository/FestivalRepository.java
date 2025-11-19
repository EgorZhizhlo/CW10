package com.music_festival_system.repository;

import com.music_festival_system.model.entity.Festival;
import com.music_festival_system.model.enums.FestivalStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FestivalRepository extends JpaRepository<Festival, Long> {

    List<Festival> findByStatus(FestivalStatus status);

    List<Festival> findByManagers_Id(Long managerId);
}
