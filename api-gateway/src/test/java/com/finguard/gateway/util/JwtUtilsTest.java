package com.finguard.gateway.util;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

class JwtUtilsTest {

    @Test
    @DisplayName("Should throw IllegalArgumentException during startup if secret is missing, shorter than 32 bytes, or starts with replace_with")
    void shouldFailStartupIfSecretTooShortOrMissing() {
        assertThrows(IllegalArgumentException.class, () -> new JwtUtils(null));
        assertThrows(IllegalArgumentException.class, () -> new JwtUtils(""));
        assertThrows(IllegalArgumentException.class, () -> new JwtUtils("short-secret-under-32-bytes"));
        assertThrows(IllegalArgumentException.class, () -> new JwtUtils("replace_with_your_generated_cryptographically_secure_256_bit_secret_base64"));
    }
}
