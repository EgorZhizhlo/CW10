package com.music_festival_system.config;

import com.music_festival_system.model.Role;
import com.music_festival_system.model.User;
import com.music_festival_system.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {

        if (!userRepository.existsByRole(Role.ADMIN)) {
            User admin = User.builder()
                    .username("admin")
                    .password(passwordEncoder.encode("admin_admin"))
                    .role(Role.ADMIN)
                    .fio("Администратор")
                    .build();
            userRepository.save(admin);
            System.out.println("ADMIN CREATED admin / admin_admin");
        }

        if (!userRepository.existsByRole(Role.MANAGER)) {
            User manager = User.builder()
                    .username("manager")
                    .password(passwordEncoder.encode("manager_pass"))
                    .role(Role.MANAGER)
                    .fio("Менеджер")
                    .build();
            userRepository.save(manager);
            System.out.println("MANAGER CREATED manager / manager_pass");
        }

        if (userRepository.findByUsername("user").isEmpty()) {
            User user = User.builder()
                    .username("user")
                    .password(passwordEncoder.encode("user_pass"))
                    .role(Role.USER)
                    .fio("Обычный пользователь")
                    .build();
            userRepository.save(user);
            System.out.println("USER CREATED user / user_pass");
        }
    }
}
