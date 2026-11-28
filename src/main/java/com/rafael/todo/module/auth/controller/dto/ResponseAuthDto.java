package com.rafael.todo.module.auth.controller.dto;

import java.util.UUID;

public record ResponseAuthDto(
        String accessToken,
        UUID id
) {
}

