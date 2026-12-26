package br.com.FelipeBarboz.todolist.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Table(name = "task")
@Entity
public class Task {
    @Id
    @Column(name = "id", nullable = false, unique = true)
    private UUID id;

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "description")
    private String description;

    @Column(name = "is_done", nullable = false)
    private boolean isDone;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime created_at;

    public Task(UUID id, String title, String description, Boolean isDone, LocalDateTime created_at) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.isDone = isDone;
        this.created_at = created_at;
    }

    public void changeTitle(String newTitle){
        if (newTitle == null || newTitle.isBlank()){
            throw new RuntimeException("The title cannot be empty");
        }
        this.title = newTitle;
    }

    public void changeDescription(String newDescription){
        if (newDescription == null || newDescription.isBlank()){
            throw new RuntimeException("The description cannot be empty");
        }
        this.description = newDescription;
    }

    public void toggleState(){
        this.isDone = !this.isDone;
    }

}
