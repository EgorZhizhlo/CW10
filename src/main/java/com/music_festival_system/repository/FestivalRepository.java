package com.music_festival_system.repository;

import com.music_festival_system.model.Festival;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FestivalRepository extends JpaRepository<Festival, Long> {
	java.util.List<Festival> findByManagerId(Long managerId);
}
