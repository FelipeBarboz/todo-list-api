package br.com.FelipeBarboz.todolist.repository;

import br.com.FelipeBarboz.todolist.model.ToDoList;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ToDoListRepository extends JpaRepository<ToDoList, UUID> {
    Optional<ToDoList> findById(UUID id);
    ToDoList save(ToDoList toDoList);
    void deleteById(UUID id);
}
