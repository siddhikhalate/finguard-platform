package com.finguard.auth.config;

import com.finguard.auth.entity.Role;
import com.finguard.auth.entity.User;
import com.finguard.auth.repository.RoleRepository;
import com.finguard.auth.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Set;
import java.util.UUID;

/**
 * Automatically seeds development accounts when running with SPRING_PROFILES_ACTIVE=dev.
 * Isolated from production environments to prevent shared default credentials in deployed environments.
 */
@Slf4j
@Component
@Profile("dev")
@RequiredArgsConstructor
public class DevDataInitializer implements CommandLineRunner {

    public static final UUID DEV_ADMIN_ID = UUID.fromString("a0000000-0000-0000-0000-000000000001");
    public static final UUID DEV_ANALYST_ID = UUID.fromString("a0000000-0000-0000-0000-000000000002");
    public static final UUID DEV_USER_ID = UUID.fromString("a0000000-0000-0000-0000-000000000003");

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        log.info("Active profile is 'dev': checking seed accounts...");

        Role adminRole = roleRepository.findByName("ROLE_ADMIN")
                .orElseGet(() -> roleRepository.save(Role.builder().name("ROLE_ADMIN").build()));
        Role analystRole = roleRepository.findByName("ROLE_ANALYST")
                .orElseGet(() -> roleRepository.save(Role.builder().name("ROLE_ANALYST").build()));
        Role userRole = roleRepository.findByName("ROLE_USER")
                .orElseGet(() -> roleRepository.save(Role.builder().name("ROLE_USER").build()));

        seedUserIfNotExists(DEV_ADMIN_ID, "dev_admin", "dev_admin@finguard.local", "DevAdmin@123", Set.of(adminRole));
        seedUserIfNotExists(DEV_ANALYST_ID, "dev_analyst", "dev_analyst@finguard.local", "DevAnalyst@123", Set.of(analystRole));
        seedUserIfNotExists(DEV_USER_ID, "dev_user", "dev_user@finguard.local", "DevUser@123", Set.of(userRole));
    }

    private void seedUserIfNotExists(UUID id, String username, String email, String rawPassword, Set<Role> roles) {
        if (!userRepository.existsByUsername(username) && !userRepository.existsById(id)) {
            User user = User.builder()
                    .id(id)
                    .username(username)
                    .email(email)
                    .passwordHash(passwordEncoder.encode(rawPassword))
                    .firstName("Dev")
                    .lastName("Account")
                    .isEnabled(true)
                    .failedLoginAttempts(0)
                    .roles(roles)
                    .build();
            userRepository.save(user);
            log.info("Provisioned dev account: username={}, id={}", username, id);
        }
    }
}
