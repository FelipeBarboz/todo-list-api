package br.com.FelipeBarboz.todolist.dto.User;

public record UserRequestDTO(
        String name,
        String passwordHash,
        String email
) {}
