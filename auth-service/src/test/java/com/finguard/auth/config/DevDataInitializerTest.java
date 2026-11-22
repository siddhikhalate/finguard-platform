package com.finguard.auth.config;

import com.finguard.auth.entity.User;
import com.finguard.auth.repository.UserRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles({"test", "dev"})
class DevDataInitializerTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    @DisplayName("Should provision dev users with fixed UUIDs matching transaction-service accounts")
    void shouldProvisionDevUsersWithFixedUUIDs() {
        Optional<User> devUserOpt = userRepository.findByUsername("dev_user");
        assertTrue(devUserOpt.isPresent(), "dev_user should be provisioned");
        assertEquals(DevDataInitializer.DEV_USER_ID, devUserOpt.get().getId(),
                "dev_user UUID must match transaction-service V2 migration account user_id");

        Optional<User> devAdminOpt = userRepository.findByUsername("dev_admin");
        assertTrue(devAdminOpt.isPresent(), "dev_admin should be provisioned");
        assertEquals(DevDataInitializer.DEV_ADMIN_ID, devAdminOpt.get().getId());

        Optional<User> devAnalystOpt = userRepository.findByUsername("dev_analyst");
        assertTrue(devAnalystOpt.isPresent(), "dev_analyst should be provisioned");
        assertEquals(DevDataInitializer.DEV_ANALYST_ID, devAnalystOpt.get().getId());
    }
}
