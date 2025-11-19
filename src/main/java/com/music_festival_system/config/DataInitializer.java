package com.music_festival_system.config;

import com.music_festival_system.model.entity.Role;
import com.music_festival_system.model.entity.User;
import com.music_festival_system.model.enums.RoleName;
import com.music_festival_system.repository.RoleRepository;
import com.music_festival_system.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

@Configuration
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {

        // 1. Проверяем наличие роли ADMIN
        Role adminRole = roleRepository.findByName(RoleName.ROLE_ADMIN)
                .orElseGet(() -> {
                    Role r = new Role();
                    r.setName(RoleName.ROLE_ADMIN);
                    return roleRepository.save(r);
                });

        // 2. Проверяем — есть ли пользователь с этой ролью
        boolean adminExists = userRepository.existsByRolesContaining(adminRole);

        if (!adminExists) {

            User admin = User.builder()
                    .username("admin")
                    .email("admin@festhub.com")
                    .password(passwordEncoder.encode("admin_admin"))
                    .firstName("Super")
                    .lastName("Admin")
                    .enabled(true)
                    .roles(Set.of(adminRole))
                    .build();

            userRepository.save(admin);

            System.out.println("\n================= ADMIN CREATED =================");
            System.out.println("Email: admin@festhub.com");
            System.out.println("Username: admin");
            System.out.println("Password: admin_admin");
            System.out.println("=================================================\n");
        }
    }
}
