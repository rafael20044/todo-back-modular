package com.rafael.todo.module.auth.service.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record AuthTokensDtoService(
    String accessToken,
    String refreshToken,
    LocalDateTime expiresAt,
    UUID id
) {
}

