package br.com.FelipeBarboz.todolist.dto.Task;

import java.time.LocalDateTime;
import java.util.UUID;

public record TaskResponseDTO(
        UUID id,
        String title,
        String description,
        boolean isDone,
        LocalDateTime created_at
) {
}