package org.example.jwtauthapi.configs;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.jwtauthapi.dao.entities.User;
import org.example.jwtauthapi.dao.entities.Role;
import org.example.jwtauthapi.dao.repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataSeeder implements CommandLineRunner {
    private final UserRepository UserRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        seedAdminUser();
    }

    private void seedAdminUser() {
        if (!UserRepository.existsByEmail("admin@domain.com")) {
            log.info("🌱 Seeding admin user...");

            User admin = User.builder()
                    .email("admin@domain.com")
                    .password(passwordEncoder.encode("admin_secret_2026"))
                    .fullName("Admin Admin")
                    .phone("+212675886410")
                    .role(Role.SUPER_ADMIN)
                    .isActive(true)
                    .build();
            UserRepository.save(admin);
            log.info("✅ Admin user seeded successfully.");
        }
    }
}
