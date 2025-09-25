package com.pizza.pizzaback.infrastructure.security;

import org.springframework.stereotype.Component;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Base64;

@Component
public class JwtUtil {
    // Generador mínimo de token (NO es un JWT real). Útil para pruebas sin dependencias.
    public String generateToken(String subject) {
        String raw = subject + ":" + Instant.now().toEpochMilli();
        return Base64.getUrlEncoder().withoutPadding()
                .encodeToString(raw.getBytes(StandardCharsets.UTF_8));
    }
}
