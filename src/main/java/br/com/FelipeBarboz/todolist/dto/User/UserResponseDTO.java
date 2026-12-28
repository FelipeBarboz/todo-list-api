package br.com.FelipeBarboz.todolist.dto.User;

import java.time.LocalDateTime;
import java.util.UUID;

public record UserResponseDTO(
        UUID id,
        String name,
        String email,
        LocalDateTime created_at
) {}
