package com.music_festival_system.repository;

import com.music_festival_system.model.Role;
import com.music_festival_system.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
    boolean existsByRole(Role role);
    long countByRole(Role role);
}
