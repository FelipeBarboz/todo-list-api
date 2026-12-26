package br.com.FelipeBarboz.todolist.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Table(name = "users")
@Entity
public class User {
    @Id
    @Column(name = "id", nullable = false, unique = true)
    private UUID id;

    @Column(name = "name", nullable = false, length = 254)
    private String name;

    @Column(name = "password_hash", nullable = false, length = 100)
    private String passwordHash;

    @Column(name = "email", nullable = false, length = 254)
    private String email;

    public User(UUID id, String name, String passwordHash, String email) {
        this.id = id;
        this.name = name;
        this.passwordHash = passwordHash;
        this.email = email;
    }

    public void changeName(String newName){
        if (newName == null || newName.isBlank()){
            throw new RuntimeException("The name cannot be empty");
        }
        this.name = newName;
    }

    public void changePassword(String newPassword){
        if (newPassword == null || newPassword.isBlank()){
            throw new RuntimeException("The password cannot be empty");
        }
        this.passwordHash = newPassword;
    }
    public void changeEmail(String newEmail){
        if (newEmail == null || newEmail.isBlank()){
            throw new RuntimeException("The email cannot be empty");
        }

        if (!newEmail.contains("@")) {
            throw new RuntimeException("Invalid email");
        }

        this.email = newEmail;
    }
}
