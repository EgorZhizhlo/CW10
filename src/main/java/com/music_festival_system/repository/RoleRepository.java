package com.music_festival_system.repository;

import com.music_festival_system.model.entity.Role;
import com.music_festival_system.model.enums.RoleName;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {

    Optional<Role> findByName(RoleName name);
}
