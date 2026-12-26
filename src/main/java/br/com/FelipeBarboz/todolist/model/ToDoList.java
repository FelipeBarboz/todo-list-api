package br.com.FelipeBarboz.todolist.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Entity
@Table(name = "todo_list")
public class ToDoList {
    @Id
    @Column(name = "id", nullable = false, unique = true)
    private UUID id;

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime created_at;

    public ToDoList(UUID id, String title, LocalDateTime created_at) {
        this.id = id;
        this.title = title;
        this.created_at = created_at;
    }

    public void changeTitle(String newTitle){
        if (newTitle == null || newTitle.isBlank()){
            throw new RuntimeException("The title cannot be empty");
        }
        this.title = newTitle;
    }
}