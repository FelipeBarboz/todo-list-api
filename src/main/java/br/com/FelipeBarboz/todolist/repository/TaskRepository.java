package br.com.FelipeBarboz.todolist.repository;

import br.com.FelipeBarboz.todolist.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface TaskRepository extends JpaRepository<Task, UUID> {
    Task save(Task task);
    Optional<Task> findById(UUID id);
    void deleteById(UUID id);
}
